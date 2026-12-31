package com.siorlb.merly.ai

import com.siorlb.merly.BuildConfig

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

data class MerlyReply(
    val text: String,
    val expression: String = "friendly",
    val gesture: String = "idle"
)

interface AiProvider {
    suspend fun reply(history: List<Pair<String, String>>): MerlyReply
}

/**
 * Calls the Merly backend gateway. The Groq API key belongs in the backend's
 * secret store, never in this Android app.
 */
class MerlyGatewayProvider(
    private val endpoint: String = BuildConfig.MERLY_GATEWAY_URL
) : AiProvider {
    override suspend fun reply(history: List<Pair<String, String>>): MerlyReply =
        withContext(Dispatchers.IO) {
            require(endpoint.startsWith("https://")) {
                "Merly's secure AI gateway has not been configured yet."
            }

            val body = JSONObject().apply {
                put("messages", JSONArray().also { array ->
                    history.forEach { (role, content) ->
                        array.put(JSONObject().put("role", role).put("content", content))
                    }
                })
            }

            val connection = (URL(endpoint).openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"
                connectTimeout = 15000
                readTimeout = 45000
                doOutput = true
                setRequestProperty("Content-Type", "application/json")
            }

            try {
                connection.outputStream.use { it.write(body.toString().toByteArray(Charsets.UTF_8)) }
                val status = connection.responseCode
                val stream = if (status in 200..299) connection.inputStream else connection.errorStream
                val response = stream.bufferedReader().use { it.readText() }
                if (status !in 200..299) {
                    throw IllegalStateException("AI service returned HTTP $status. Please try again.")
                }
                val json = JSONObject(response)
                MerlyReply(
                    text = json.optString("message").ifBlank { "I didn't get a reply. Try again? 💜" },
                    expression = json.optString("expression", "friendly"),
                    gesture = json.optString("gesture", "idle")
                )
            } finally {
                connection.disconnect()
            }
        }
}

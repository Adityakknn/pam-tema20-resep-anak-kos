package com.example.pam_tema20_resep_anak_kos.ai

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.header
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.delay
import kotlinx.serialization.json.Json

interface AsistenResep { suspend fun sarankan(isi: String): Result<SaranResep> }

class AsistenPalsu : AsistenResep {
    override suspend fun sarankan(isi: String): Result<SaranResep> = runCatching {
        delay(450)
        SaranResep("Nasi telur kecap", "Masak telur dan nasi dengan kecap.", "Telur, 2, butir, 0\nNasi sisa, 1, porsi, 0\nKecap, 1, sdm, 0", KategoriMasakan.Nasi, AlatMasak.RiceCooker, TingkatKesulitan.Mudah, 10, "Bahan sederhana dan cocok dibuat dengan rice cooker.")
    }
}

class AsistenGemini(private val apiKey: String, private val client: HttpClient = HttpClient { install(ContentNegotiation) { json() } }) : AsistenResep {
    override suspend fun sarankan(isi: String): Result<SaranResep> = runCatching {
        require(apiKey.isNotBlank()) { "Kunci Gemini belum diatur" }
        val respons: GeminiResponse = client.post("https://generativelanguage.googleapis.com/v1beta/models/${MODEL_GEMINI}:generateContent") {
            header("x-goog-api-key", apiKey)
            contentType(ContentType.Application.Json)
            setBody(GeminiRequest(listOf(Content(listOf(Part(susunPrompt(isi))), "user")), GenerationConfig(responseSchema = responseSchema)))
        }.body()
        val teks = respons.candidates.firstOrNull()?.content?.parts?.firstOrNull()?.text
            ?: error("Respons Gemini kosong")
        Json { ignoreUnknownKeys = true }.decodeFromString<SaranResep>(teks)
    }

    companion object { const val MODEL_GEMINI = "gemini-3.8-flash" }
}

package com.example.pam_tema20_resep_anak_kos.ai

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject

@Serializable data class GeminiRequest(val contents: List<Content>, val generationConfig: GenerationConfig)
@Serializable data class GenerationConfig(val responseMimeType: String = "application/json", val responseSchema: JsonObject)
@Serializable data class GeminiResponse(val candidates: List<Candidate> = emptyList())
@Serializable data class Candidate(val content: Content? = null)
@Serializable data class Content(val parts: List<Part>, val role: String? = null)
@Serializable data class Part(val text: String)

package com.example.pam_tema20_resep_anak_kos.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class ResepApi {
    private val client = HttpClient(CIO) {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true; isLenient = true })
        }
    }

    suspend fun ambilDaftar(): List<ResepDto> =
        client.get("${NetworkConfig.BASE_URL}recipes?limit=0").body<ResepListDto>().recipes

    suspend fun kirim(resep: ResepDto): ResepDto = client.post("${NetworkConfig.BASE_URL}recipes/add") {
        contentType(ContentType.Application.Json)
        setBody(resep)
    }.body()
}

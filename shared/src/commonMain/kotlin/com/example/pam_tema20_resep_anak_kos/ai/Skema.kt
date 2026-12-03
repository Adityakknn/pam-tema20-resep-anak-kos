package com.example.pam_tema20_resep_anak_kos.ai

import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

val responseSchema: JsonObject = buildJsonObject {
    put("type", "OBJECT")
    put("properties", buildJsonObject {
        put("namaResep", buildJsonObject { put("type", "STRING") })
        put("deskripsi", buildJsonObject { put("type", "STRING") })
        put("bahan", buildJsonObject { put("type", "STRING") })
        put("kategori", enumSchema(daftarKategori.map { it.label }))
        put("alat", enumSchema(daftarAlatMasak.map { it.label }))
        put("kesulitan", enumSchema(daftarKesulitan.map { it.label }))
        put("estimasiWaktuMenit", buildJsonObject { put("type", "INTEGER") })
        put("alasan", buildJsonObject { put("type", "STRING") })
    })
    put("required", JsonArray(listOf("namaResep", "deskripsi", "bahan", "kategori", "alat", "kesulitan").map(::JsonPrimitive)))
}

private fun enumSchema(values: List<String>) = buildJsonObject {
    put("type", "STRING")
    put("enum", JsonArray(values.map(::JsonPrimitive)))
}
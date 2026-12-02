package com.example.pam_tema20_resep_anak_kos.data

import com.example.pam_tema20_resep_anak_kos.model.Alat
import com.example.pam_tema20_resep_anak_kos.model.Bahan
import com.example.pam_tema20_resep_anak_kos.model.Resep
import com.example.pam_tema20_resep_anak_kos.model.StatusResep
import kotlinx.serialization.Serializable

@Serializable
data class ResepDto(
    val id: Int = 0,
    val name: String = "",
    val ingredients: List<String> = emptyList(),
    val instructions: List<String> = emptyList(),
    val prepTimeMinutes: Int = 0,
    val servings: Int = 1,
    val image: String? = null,
    val difficulty: String = "Easy"
) {
    fun toDomain(): Resep = Resep(
        id = id,
        nama = name,
        deskripsi = instructions.joinToString(" "),
        durasiMenit = prepTimeMinutes,
        porsi = servings,
        fotoUrl = image,
        status = StatusResep.BelumDicoba,
        daftarBahan = ingredients.mapIndexed { index, item ->
            Bahan(index + 1, item, 1.0, "buah", 0)
        },
        daftarAlat = emptyList()
    )
}

@Serializable
data class ResepListDto(val recipes: List<ResepDto> = emptyList())

private const val BASE64 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"

private fun ByteArray.toBase64(): String = buildString(((size + 2) / 3) * 4) {
    var index = 0
    while (index < size) {
        val a = this@toBase64[index].toInt() and 0xff
        val hasB = index + 1 < size
        val hasC = index + 2 < size
        val b = if (hasB) this@toBase64[index + 1].toInt() and 0xff else 0
        val c = if (hasC) this@toBase64[index + 2].toInt() and 0xff else 0
        append(BASE64[a shr 2])
        append(BASE64[((a and 3) shl 4) or (b shr 4)])
        append(if (hasB) BASE64[((b and 15) shl 2) or (c shr 6)] else '=')
        append(if (hasC) BASE64[c and 63] else '=')
        index += 3
    }
}

fun Resep.toDto(): ResepDto = ResepDto(
    id = id,
    name = nama,
    ingredients = daftarBahan.map { it.nama },
    instructions = listOf(deskripsi),
    prepTimeMinutes = durasiMenit,
    servings = porsi,
    image = fotoBytes?.let { "data:image/jpeg;base64,${it.toBase64()}" } ?: fotoUrl
)

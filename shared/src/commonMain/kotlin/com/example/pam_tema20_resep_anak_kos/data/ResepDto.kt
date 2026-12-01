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

fun Resep.toDto(): ResepDto = ResepDto(
    id = id,
    name = nama,
    ingredients = daftarBahan.map { it.nama },
    instructions = listOf(deskripsi),
    prepTimeMinutes = durasiMenit,
    servings = porsi,
    image = fotoUrl
)

package com.example.pam_tema20_resep_anak_kos.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.example.pam_tema20_resep_anak_kos.db.DatabaseProvider
import com.example.pam_tema20_resep_anak_kos.db.ResepEntity
import com.example.pam_tema20_resep_anak_kos.model.Alat
import com.example.pam_tema20_resep_anak_kos.model.Bahan
import com.example.pam_tema20_resep_anak_kos.model.Resep
import com.example.pam_tema20_resep_anak_kos.model.StatusResep
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json

// TODO: TAMBAHAN KOIN & TEST
interface RepositoryResep {
    fun pantauSemua(): Flow<List<Resep>>
    fun pantau(id: Int): Flow<Resep?>
    fun cari(id: Int): Resep?
    suspend fun inisialisasi()
    suspend fun segarkan(sumber: SumberDataResep = SumberResepJaringan())
    suspend fun tambah(resep: Resep)
    suspend fun perbarui(resep: Resep)
    fun idBerikutnya(): Int
    fun ambilDraf(): FormDraf?
    fun simpanDraf(draf: FormDraf)
    fun hapusDraf()
}

// TODO: TAMBAHAN KOIN & TEST
object ResepRepository : RepositoryResep {
    private val db get() = DatabaseProvider.database
    private val resepQueries get() = db.resepEntityQueries
    private val drafQueries get() = db.drafQueries
    private val json = Json

    override fun pantauSemua(): Flow<List<Resep>> = resepQueries.semua()
        .asFlow()
        .mapToList(Dispatchers.Default)
        .map { rows -> rows.map { it.toDomain() } }

    override fun pantau(id: Int): Flow<Resep?> = resepQueries.semua()
        .asFlow()
        .mapToList(Dispatchers.Default)
        .map { rows -> rows.firstOrNull { it.id.toInt() == id }?.toDomain() }

    override fun cari(id: Int): Resep? = resepQueries.byId(id.toLong()).executeAsOneOrNull()?.toDomain()

    override suspend fun inisialisasi() {
        if (resepQueries.jumlah().executeAsOne() == 0L) {
            db.transaction {
                dataContoh.forEach(::simpanLokal)
            }
        }
    }

    override suspend fun segarkan(sumber: SumberDataResep) {
        // Ambil seluruh data dahulu. Jika jaringan gagal, transaksi lokal tidak dimulai.
        val resepTerbaru = sumber.ambilDaftar()
        db.transaction {
            resepQueries.hapusSemua()
            resepTerbaru.forEach(::simpanLokal)
        }
    }

    override suspend fun tambah(resep: Resep) {
        simpanLokal(resep)
    }

    override suspend fun perbarui(resep: Resep) {
        simpanLokal(resep)
    }

    override fun idBerikutnya(): Int = (resepQueries.semua().executeAsList().maxOfOrNull { it.id } ?: 0L)
        .toInt() + 1

    override fun ambilDraf(): FormDraf? = drafQueries.ambilDraf().executeAsOneOrNull()?.let {
        FormDraf(it.nama, it.deskripsi, it.durasiMenit, it.porsi, it.bahanTeks, it.alatTeks)
    }

    override fun simpanDraf(draf: FormDraf) {
        drafQueries.simpanDraf(
            draf.nama,
            draf.deskripsi,
            draf.durasiMenit,
            draf.porsi,
            draf.bahanTeks,
            draf.alatTeks
        )
    }

    override fun hapusDraf() {
        drafQueries.hapusDraf()
    }

    private fun simpanLokal(resep: Resep) {
        val row = resep.toRow()
        resepQueries.simpan(
            row.id, row.nama, row.deskripsi, row.durasiMenit, row.porsi, row.fotoUrl,
            row.statusJenis, row.statusRating, row.statusCatatan, row.daftarBahan, row.daftarAlat
        )
    }

    private fun Resep.toRow(): ResepEntity = when (val nilaiStatus = status) {
        StatusResep.BelumDicoba -> ResepEntity(
            id.toLong(), nama, deskripsi, durasiMenit.toLong(), porsi.toLong(), fotoUrl,
            "belum", null, null, json.encodeToString(daftarBahan.map { BahanJson(it.id, it.nama, it.jumlah, it.satuan, it.hargaEstimasi) }),
            json.encodeToString(daftarAlat.map { AlatJson(it.id, it.namaAlat, it.wajibAda) })
        )
        is StatusResep.SudahDicoba -> ResepEntity(
            id.toLong(), nama, deskripsi, durasiMenit.toLong(), porsi.toLong(), fotoUrl,
            "dicoba", nilaiStatus.rating.toLong(), null,
            json.encodeToString(daftarBahan.map { BahanJson(it.id, it.nama, it.jumlah, it.satuan, it.hargaEstimasi) }),
            json.encodeToString(daftarAlat.map { AlatJson(it.id, it.namaAlat, it.wajibAda) })
        )
        is StatusResep.Favorit -> ResepEntity(
            id.toLong(), nama, deskripsi, durasiMenit.toLong(), porsi.toLong(), fotoUrl,
            "favorit", null, nilaiStatus.catatan,
            json.encodeToString(daftarBahan.map { BahanJson(it.id, it.nama, it.jumlah, it.satuan, it.hargaEstimasi) }),
            json.encodeToString(daftarAlat.map { AlatJson(it.id, it.namaAlat, it.wajibAda) })
        )
    }

    private fun ResepEntity.toDomain(): Resep = Resep(
        id = id.toInt(),
        nama = nama,
        deskripsi = deskripsi,
        durasiMenit = durasiMenit.toInt(),
        porsi = porsi.toInt(),
        fotoUrl = fotoUrl,
        status = when (statusJenis) {
            "dicoba" -> StatusResep.SudahDicoba((statusRating ?: 0L).toInt())
            "favorit" -> StatusResep.Favorit(statusCatatan.orEmpty())
            else -> StatusResep.BelumDicoba
        },
        daftarBahan = json.decodeFromString<List<BahanJson>>(daftarBahan)
            .map { Bahan(it.id, it.nama, it.jumlah, it.satuan, it.hargaEstimasi) },
        daftarAlat = json.decodeFromString<List<AlatJson>>(daftarAlat)
            .map { Alat(it.id, it.namaAlat, it.wajibAda) }
    )
}

data class FormDraf(
    val nama: String,
    val deskripsi: String,
    val durasiMenit: String,
    val porsi: String,
    val bahanTeks: String,
    val alatTeks: String
)

@Serializable
private data class BahanJson(val id: Int, val nama: String, val jumlah: Double, val satuan: String, val hargaEstimasi: Int)

@Serializable
private data class AlatJson(val id: Int, val namaAlat: String, val wajibAda: Boolean)

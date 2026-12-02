package com.example.pam_tema20_resep_anak_kos.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.TextButton
import androidx.compose.material3.Text
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pam_tema20_resep_anak_kos.rememberPemilihFoto
import com.example.pam_tema20_resep_anak_kos.bukaPengaturanAplikasi
import com.example.pam_tema20_resep_anak_kos.PreviewFotoResep
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pam_tema20_resep_anak_kos.ai.*
import com.example.pam_tema20_resep_anak_kos.ui.AsistenViewModel
import com.example.pam_tema20_resep_anak_kos.ui.AsistenUiState

@Composable
fun FormResepScreen(
    geminiApiKey: String = "",
    idResep: Int? = null,
    onKembali: () -> Unit = {},
    onSimpan: (Int) -> Unit = {},                      
    vm: FormResepViewModel = viewModel(key = "form-resep-${idResep ?: "baru"}") { FormResepViewModel(idResep) }
) {
    val state by vm.uiState.collectAsState()
    val asistenVm = viewModel(key = "asisten-resep") {
        AsistenViewModel(if (geminiApiKey.isBlank()) AsistenPalsu() else AsistenGemini(geminiApiKey))
    }
    val asistenState by asistenVm.uiState.collectAsState()
    var masukanAsisten by remember { mutableStateOf("") }
    val ambilFoto = rememberPemilihFoto(vm::ubahFoto, vm::fotoDitolak)

    Column(
        modifier = Modifier
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(if (idResep == null) "Tambah Resep Anak Kos" else "Ubah Resep Anak Kos", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))

        Text("Asisten Resep", style = MaterialTheme.typography.titleMedium)
        Text("Ceritakan bahan, anggaran, dan alat masak yang tersedia.", style = MaterialTheme.typography.bodySmall)
        OutlinedTextField(masukanAsisten, { masukanAsisten = it }, label = { Text("Contoh: telur 2, nasi sisa, rice cooker, budget 10 ribu") }, modifier = Modifier.fillMaxWidth(), minLines = 2)
        Button(onClick = { asistenVm.mintaSaran(masukanAsisten) }, enabled = masukanAsisten.isNotBlank() && asistenState != AsistenUiState.Memuat, modifier = Modifier.fillMaxWidth()) { Text("Minta saran") }
        when (val saranState = asistenState) {
            AsistenUiState.Kosong -> Unit
            AsistenUiState.Memuat -> CircularProgressIndicator()
            is AsistenUiState.Gagal -> Text(saranState.pesan, color = MaterialTheme.colorScheme.error)
            is AsistenUiState.Saran -> {
                var saran by remember(saranState.isi) { mutableStateOf(saranState.isi) }
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Text("Saran AI", style = MaterialTheme.typography.labelLarge)
                        OutlinedTextField(saran.namaResep, { saran = saran.copy(namaResep = it); asistenVm.ubahSaran { saran } }, label = { Text("Nama resep") }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(saran.deskripsi, { saran = saran.copy(deskripsi = it); asistenVm.ubahSaran { saran } }, label = { Text("Deskripsi") }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(saran.bahan, { saran = saran.copy(bahan = it); asistenVm.ubahSaran { saran } }, label = { Text("Bahan") }, modifier = Modifier.fillMaxWidth())
                        PilihanEnum("Kategori", saran.kategori.label, daftarKategori.map { it.label }) { label -> saran = saran.copy(kategori = daftarKategori.first { it.label == label }); asistenVm.ubahSaran { saran } }
                        PilihanEnum("Alat", saran.alat.label, daftarAlatMasak.map { it.label }) { label -> saran = saran.copy(alat = daftarAlatMasak.first { it.label == label }); asistenVm.ubahSaran { saran } }
                        PilihanEnum("Kesulitan", saran.kesulitan.label, daftarKesulitan.map { it.label }) { label -> saran = saran.copy(kesulitan = daftarKesulitan.first { it.label == label }); asistenVm.ubahSaran { saran } }
                        OutlinedTextField(saran.estimasiWaktuMenit?.toString().orEmpty(), { saran = saran.copy(estimasiWaktuMenit = it.toIntOrNull()); asistenVm.ubahSaran { saran } }, label = { Text("Estimasi menit") }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(saran.alasan.orEmpty(), { saran = saran.copy(alasan = it); asistenVm.ubahSaran { saran } }, label = { Text("Alasan") }, textStyle = MaterialTheme.typography.bodySmall, modifier = Modifier.fillMaxWidth())
                        Text("Kamu bisa mengubah semua kolom sebelum memakai saran.", style = MaterialTheme.typography.bodySmall)
                        androidx.compose.foundation.layout.Row {
                            Button(onClick = {
                                vm.ubahNama(saran.namaResep); vm.ubahDeskripsi(saran.deskripsi)
                                vm.ubahBahan(saran.bahan)
                                vm.ubahDurasi(saran.estimasiWaktuMenit?.toString().orEmpty())
                                vm.ubahAlat("${saran.alat.label}, belum")
                                asistenVm.abaikan()
                            }) { Text("Pakai") }
                            OutlinedButton(onClick = asistenVm::abaikan) { Text("Abaikan") }
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(12.dp))

        KolomTeks(
            label = "Nama Resep",
            value = state.nama,
            onValueChange = vm::ubahNama,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        KolomTeks(
            label = "Deskripsi",
            value = state.deskripsi,
            onValueChange = vm::ubahDeskripsi,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        KolomTeks(
            label = "Durasi (Menit)",
            value = state.durasiMenit,
            onValueChange = vm::ubahDurasi,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        KolomTeks(
            label = "Porsi",
            value = state.porsi,
            onValueChange = vm::ubahPorsi,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        KolomTeks(
            label = "Bahan (Nama, jumlah, satuan, harga)",
            value = state.bahanTeks,
            onValueChange = vm::ubahBahan,
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            "Contoh: Telur, 2, butir, 2500 (satu bahan per baris)",
            style = MaterialTheme.typography.bodySmall
        )
        Spacer(Modifier.height(8.dp))

        KolomTeks(
            label = "Alat (satu per baris)",
            value = state.alatTeks,
            onValueChange = vm::ubahAlat,
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            "Contoh: Wajan  atau  Spatula, belum",
            style = MaterialTheme.typography.bodySmall
        )
        Spacer(Modifier.height(16.dp))

        OutlinedButton(onClick = ambilFoto, modifier = Modifier.fillMaxWidth()) {
            Text("Ambil Foto Resep")
        }
        state.fotoBytes?.let { bytes ->
            PreviewFotoResep(bytes, Modifier.fillMaxWidth().height(200.dp))
            TextButton(onClick = { vm.ubahFoto(null) }) { Text("Hapus foto") }
        }
        state.pesanIzinFoto?.let { pesan ->
            Text(pesan, color = MaterialTheme.colorScheme.error)
            if (state.izinDitolakPermanen) {
                TextButton(onClick = ::bukaPengaturanAplikasi) { Text("Buka Pengaturan") }
            }
        }
        Spacer(Modifier.height(12.dp))

        Button(
            onClick = { vm.simpanResep(onSelesai = onSimpan) },
            enabled = state.bisaSimpan,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (state.sedangMengirim) "Menyimpan..." else if (idResep == null) "Simpan Resep" else "Simpan Perubahan")
        }

        state.pesan?.let { pesan ->
            Spacer(Modifier.height(8.dp))
            Text(pesan, color = MaterialTheme.colorScheme.primary)
        }

        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = onKembali, modifier = Modifier.fillMaxWidth()) {
            Text("Kembali")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PilihanEnum(label: String, value: String, opsi: List<String>, onPilih: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
        OutlinedTextField(value, {}, readOnly = true, label = { Text(label) }, trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) }, modifier = Modifier.menuAnchor().fillMaxWidth())
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            opsi.forEach { pilihan -> DropdownMenuItem(text = { Text(pilihan) }, onClick = { onPilih(pilihan); expanded = false }) }
        }
    }
}

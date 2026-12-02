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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pam_tema20_resep_anak_kos.rememberPemilihFoto
import com.example.pam_tema20_resep_anak_kos.bukaPengaturanAplikasi
import com.example.pam_tema20_resep_anak_kos.PreviewFotoResep
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun FormResepScreen(
    idResep: Int? = null,
    onKembali: () -> Unit = {},
    onSimpan: (Int) -> Unit = {},                      
    vm: FormResepViewModel = viewModel(key = "form-resep-${idResep ?: "baru"}") { FormResepViewModel(idResep) }
) {
    val state by vm.uiState.collectAsState()
    val ambilFoto = rememberPemilihFoto(vm::ubahFoto, vm::fotoDitolak)

    Column(
        modifier = Modifier
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(if (idResep == null) "Tambah Resep Anak Kos" else "Ubah Resep Anak Kos", style = MaterialTheme.typography.titleLarge)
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

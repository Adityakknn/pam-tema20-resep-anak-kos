package com.example.pam_tema20_resep_anak_kos.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Box // TODO: TAMBAHAN REST API
import androidx.compose.foundation.layout.fillMaxSize // TODO: TAMBAHAN REST API
import androidx.compose.foundation.layout.Arrangement // TODO: TAMBAHAN REST API
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button // TODO: TAMBAHAN REST API
import androidx.compose.material3.CircularProgressIndicator // TODO: TAMBAHAN REST API
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Alignment // TODO: TAMBAHAN REST API
import com.example.pam_tema20_resep_anak_kos.model.Resep
import com.example.pam_tema20_resep_anak_kos.model.StatusResep
import androidx.compose.runtime.getValue // TODO: TAMBAHAN REST API

@Composable
fun LayarUtama(
    semua: List<Resep> = emptyList(),
    bukaDetail: (Int) -> Unit = {},
    onTambahClick: () -> Unit = {},
    daftarState: DaftarUiState? = null, // TODO: TAMBAHAN REST API
    cobaLagi: () -> Unit = {} // TODO: TAMBAHAN REST API
) {
    val tercepat = semua.sortedBy { it.durasiMenit }
    val jumlahFavorit = semua.count { it.status is StatusResep.Favorit }

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp, 0.dp, 0.dp, 0.dp),
        floatingActionButton = {
            FloatingActionButton(onClick = onTambahClick) {
                Text("+")
            }
        }
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {
            Text(
                text = "Resep Anak Kos",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 16.dp, top = 16.dp, end = 16.dp)
            )

            Text(
                text = "${semua.size} resep • $jumlahFavorit favorit • tercepat di atas",
                color = Color.Gray,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            when (val state = daftarState) { // TODO: TAMBAHAN REST API
                DaftarUiState.Memuat -> Box(Modifier.weight(1f).fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
                is DaftarUiState.Gagal -> Column( // TODO: TAMBAHAN REST API
                    modifier = Modifier.weight(1f).fillMaxSize().padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(state.pesan)
                    Button(onClick = cobaLagi) { Text("Coba Lagi") }
                }
                is DaftarUiState.Berhasil -> DaftarResep(
                    semua = state.data.sortedBy { it.durasiMenit },
                    onPilih = { resep -> bukaDetail(resep.id) },
                    modifier = Modifier.weight(1f)
                )
                null -> DaftarResep(
                    semua = tercepat,
                    onPilih = { resep -> bukaDetail(resep.id) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

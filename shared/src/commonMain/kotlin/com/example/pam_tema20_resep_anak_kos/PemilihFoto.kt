package com.example.pam_tema20_resep_anak_kos

import androidx.compose.ui.Modifier
import androidx.compose.runtime.Composable

@Composable
expect fun rememberPemilihFoto(
    onFotoDipilih: (ByteArray) -> Unit,
    onIzinDitolak: (permanen: Boolean) -> Unit
): () -> Unit

expect fun bukaPengaturanAplikasi()

@Composable
expect fun PreviewFotoResep(bytes: ByteArray, modifier: Modifier = Modifier)

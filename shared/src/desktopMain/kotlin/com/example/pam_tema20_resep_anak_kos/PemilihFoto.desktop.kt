package com.example.pam_tema20_resep_anak_kos

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

// TODO: TAMBAHAN KOIN & TEST
@Composable
actual fun rememberPemilihFoto(
    onFotoDipilih: (ByteArray) -> Unit,
    onIzinDitolak: (permanen: Boolean) -> Unit
): () -> Unit = {}

// TODO: TAMBAHAN KOIN & TEST
actual fun bukaPengaturanAplikasi() = Unit

// TODO: TAMBAHAN KOIN & TEST
@Composable
actual fun PreviewFotoResep(bytes: ByteArray, modifier: Modifier) = Unit

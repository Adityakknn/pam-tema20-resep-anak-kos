package com.example.pam_tema20_resep_anak_kos

import androidx.compose.ui.Modifier
import androidx.compose.runtime.Composable

/** Platform bridge: asks for camera access only after the user invokes the action. */
@Composable
expect fun rememberPemilihFoto(
    onFotoDipilih: (ByteArray) -> Unit,
    onIzinDitolak: (permanen: Boolean) -> Unit
): () -> Unit

expect fun bukaPengaturanAplikasi()



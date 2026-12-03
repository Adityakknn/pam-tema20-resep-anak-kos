package com.example.pam_tema20_resep_anak_kos

import android.Manifest
import android.content.Intent
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.activity.ComponentActivity
import java.io.ByteArrayOutputStream

private var applicationContext: Context? = null

@Composable
actual fun rememberPemilihFoto(
    onFotoDipilih: (ByteArray) -> Unit,
    onIzinDitolak: (permanen: Boolean) -> Unit
): () -> Unit {
    val context = LocalContext.current
    applicationContext = context.applicationContext
    val activity = context as? ComponentActivity
    var pernahMeminta by remember { mutableStateOf(false) }
    val kamera = rememberLauncherForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
        bitmap?.let {
            val output = ByteArrayOutputStream()
            it.compress(Bitmap.CompressFormat.JPEG, 90, output)
            onFotoDipilih(output.toByteArray())
        }
    }
    val izin = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { diberikan ->
        if (diberikan) kamera.launch(null)
        else onIzinDitolak(pernahMeminta && activity?.shouldShowRequestPermissionRationale(Manifest.permission.CAMERA) == false)
    }
    return {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            kamera.launch(null)
        } else {
            pernahMeminta = true
            izin.launch(Manifest.permission.CAMERA)
        }
    }
}

actual fun bukaPengaturanAplikasi() {
    applicationContext?.startActivity(
        Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = android.net.Uri.parse("package:" + applicationContext?.packageName)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
    )
}

package com.example.pam_tema20_resep_anak_kos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.platform.LocalContext
import com.example.pam_tema20_resep_anak_kos.db.AndroidDatabaseContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        AndroidDatabaseContext.initialize(applicationContext)

        setContent {
            App(BuildConfig.GEMINI_API_KEY)
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    AndroidDatabaseContext.initialize(LocalContext.current)
    App()
}

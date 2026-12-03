package com.example.pam_tema20_resep_anak_kos

// TODO: TAMBAHAN KOIN & TEST
private class DesktopPlatform : Platform { override val name: String = "Desktop" }

// TODO: TAMBAHAN KOIN & TEST
actual fun getPlatform(): Platform = DesktopPlatform()

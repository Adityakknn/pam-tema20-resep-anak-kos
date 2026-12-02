package com.example.pam_tema20_resep_anak_kos.ai

fun susunPrompt(masukan: String): String = buildString {
    appendLine("Peran: Kamu asisten resep murah dan mudah untuk anak kos. Beri saran yang bisa dikoreksi pengguna; jangan melakukan penyimpanan atau pengiriman apa pun.")
    appendLine("Konteks: kategori=${daftarKategori.joinToString { it.label }}; alat=${daftarAlatMasak.joinToString { it.label }}; kesulitan=${daftarKesulitan.joinToString { it.label }}. Sesuaikan dengan bahan, anggaran, dan alat pengguna. Jangan mengarang bahan mahal.")
    appendLine("Format: keluarkan hanya JSON sesuai skema. Enum harus persis sesuai pilihan. Isi bahan sebagai beberapa baris format Nama, jumlah, satuan, harga; gunakan harga 0 bila tidak diketahui. Estimasi menit dan alasan boleh tidak ada.")
    appendLine("Contoh: {\"namaResep\":\"Nasi telur kecap\",\"deskripsi\":\"Masak nasi dan telur dengan kecap.\",\"bahan\":\"Telur, 2, butir, 0\\nNasi sisa, 1, porsi, 0\\nKecap, 1, sdm, 0\",\"kategori\":\"Nasi\",\"alat\":\"Rice cooker\",\"kesulitan\":\"Mudah\",\"estimasiWaktuMenit\":10,\"alasan\":\"Bahan sederhana dan cocok dibuat dengan rice cooker.\"}")
    appendLine("Masukan pengguna: ${masukan.trim()}")
}
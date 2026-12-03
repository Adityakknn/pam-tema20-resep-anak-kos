package com.example.pam_tema20_resep_anak_kos

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.pam_tema20_resep_anak_kos.di.modulData
import com.example.pam_tema20_resep_anak_kos.di.modulUi
import com.example.pam_tema20_resep_anak_kos.nav.DAFTAR_TAB
import com.example.pam_tema20_resep_anak_kos.nav.RuteBeranda
import com.example.pam_tema20_resep_anak_kos.nav.RuteDetail
import com.example.pam_tema20_resep_anak_kos.nav.RuteForm
import com.example.pam_tema20_resep_anak_kos.nav.RuteProfil
import com.example.pam_tema20_resep_anak_kos.nav.RuteRiwayat
import com.example.pam_tema20_resep_anak_kos.nav.pindahTab
import com.example.pam_tema20_resep_anak_kos.ui.DetailViewModel
import com.example.pam_tema20_resep_anak_kos.ui.DaftarResepViewModel
import com.example.pam_tema20_resep_anak_kos.ui.FormResepScreen
import com.example.pam_tema20_resep_anak_kos.ui.LayarDetail
import com.example.pam_tema20_resep_anak_kos.ui.LayarProfil
import com.example.pam_tema20_resep_anak_kos.ui.LayarRiwayat
import com.example.pam_tema20_resep_anak_kos.ui.LayarUtama
import org.koin.compose.KoinApplication
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun App() {
    KoinApplication(application = { modules(modulData, modulUi) }) {
        val nav = rememberNavController()
        val daftarVm: DaftarResepViewModel = koinViewModel()
        val daftarResep by daftarVm.resep.collectAsState()
        val pesanDaftar by daftarVm.pesan.collectAsState()

        val entry by nav.currentBackStackEntryAsState()
        val tujuan = entry?.destination
        val tampilMenuBawah = DAFTAR_TAB.any { tujuan?.hasRoute(it.rute::class) == true }

        Scaffold(
            bottomBar = {
                if (tampilMenuBawah) {
                    NavigationBar {
                        DAFTAR_TAB.forEach { tab ->
                            NavigationBarItem(
                                selected = tujuan?.hasRoute(tab.rute::class) == true,
                                onClick = { pindahTab(nav, tab.rute) },
                                icon = { Icon(tab.ikon, contentDescription = null) },
                                label = { Text(tab.label) }
                            )
                        }
                    }
                }
            }
        ) { padding ->
            NavHost(
                navController = nav,
                startDestination = RuteBeranda,
                modifier = Modifier.padding(padding)
            ) {
                composable<RuteBeranda> {
                    LayarUtama(
                        semua = daftarResep,
                        bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                        onTambahClick = { nav.navigate(RuteForm) },
                        pesanOffline = pesanDaftar,
                        cobaLagi = daftarVm::muatUlang
                    )
                }
                composable<RuteDetail> { backStackEntry ->
                    val id = backStackEntry.toRoute<RuteDetail>().id
                    val vm: DetailViewModel = koinViewModel { parametersOf(id) }
                    val resep by vm.resep.collectAsState()
                    LayarDetail(resep = resep, kembali = { nav.popBackStack() })
                }
                composable<RuteForm> {
                    FormResepScreen(
                        onKembali = { nav.popBackStack() },
                        onSimpan = { idBaru ->
                            nav.navigate(RuteDetail(idBaru)) {
                                popUpTo<RuteBeranda>()
                                launchSingleTop = true
                            }
                        }
                    )
                }
                composable<RuteProfil> { LayarProfil() }
                composable<RuteRiwayat> { LayarRiwayat() }
            }
        }
    }
}

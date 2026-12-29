
package com.example.nutritrack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.nutritrack.data.NutriTrackRepository
import com.example.nutritrack.network.MakananItem
import com.example.nutritrack.network.RingkasanGizi
import com.example.nutritrack.network.RiwayatItem
import com.example.nutritrack.network.RiwayatRequest
import com.example.nutritrack.ui.components.AuthScreen
import com.example.nutritrack.ui.components.CatatRiwayatDialog
import com.example.nutritrack.ui.components.DashboardHeader
import com.example.nutritrack.ui.components.MakananTabContent
import com.example.nutritrack.ui.components.RiwayatTabContent
import com.example.nutritrack.ui.components.TambahMakananDialog
import com.example.nutritrack.ui.theme.NutriTrackTheme
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            NutriTrackTheme {
                NutriTrackApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NutriTrackApp() {

    val repo = remember { NutriTrackRepository() }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    var isLoggedIn by remember {
        mutableStateOf(FirebaseAuth.getInstance().currentUser != null)
    }

    var selectedTab by remember { mutableIntStateOf(0) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    var makananList by remember {
        mutableStateOf<List<MakananItem>>(emptyList())
    }

    var riwayatList by remember {
        mutableStateOf<List<RiwayatItem>>(emptyList())
    }

    var ringkasan by remember {
        mutableStateOf<RingkasanGizi?>(null)
    }

    var tanggalFilter by remember {
        mutableStateOf(
            SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                .format(Date())
        )
    }

    var showAddMakananDialog by remember {
        mutableStateOf(false)
    }

    var makananUntukDicatat by remember {
        mutableStateOf<MakananItem?>(null)
    }

    var makananUntukDiedit by remember {
        mutableStateOf<MakananItem?>(null)
    }

    fun showToast(message: String) {
        scope.launch {
            snackbarHostState.showSnackbar(message)
        }
    }

    fun muatSemuaData(syncUserFirst: Boolean = false) {
        scope.launch {
            isLoading = true
            errorMessage = null

            if (syncUserFirst) {
                repo.syncCurrentUser()
                    .onFailure {
                        errorMessage =
                            "Sync gagal: ${it.localizedMessage}"
                    }
            }

            repo.getMakanan()
                .onSuccess {
                    makananList = it
                }
                .onFailure {
                    errorMessage =
                        "Makanan error: ${it.localizedMessage}"
                }

            repo.getRiwayat(tanggalFilter.ifBlank { null })
                .onSuccess { response ->
                    riwayatList = response.data.orEmpty()
                    ringkasan = response.ringkasan
                }
                .onFailure {
                    errorMessage =
                        "Riwayat error: ${it.localizedMessage}"
                }

            isLoading = false
        }
    }

    LaunchedEffect(isLoggedIn) {
        if (isLoggedIn) {
            muatSemuaData(syncUserFirst = true)
        }
    }

    // HALAMAN LOGIN DAN REGISTER
    if (!isLoggedIn) {

        AuthScreen(
            isLoading = isLoading,
            errorMessage = errorMessage,

            onLogin = { email, password ->
                scope.launch {
                    isLoading = true
                    errorMessage = null

                    repo.login(email, password)
                        .onSuccess {
                            isLoggedIn = true
                        }
                        .onFailure {
                            errorMessage =
                                it.localizedMessage ?: "Login gagal"
                        }

                    isLoading = false
                }
            },

            onRegister = { nama, email, password ->
                scope.launch {
                    isLoading = true
                    errorMessage = null

                    repo.register(email, password, nama)
                        .onSuccess {
                            isLoggedIn = true
                        }
                        .onFailure {
                            errorMessage =
                                it.localizedMessage ?: "Registrasi gagal"
                        }

                    isLoading = false
                }
            }
        )

        return
    }

    // DASHBOARD UTAMA
    Scaffold(
        modifier = Modifier.fillMaxSize(),

        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },

        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "NutriTrack",
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = repo.currentUserEmail() ?: "",
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                },

                actions = {
                    IconButton(
                        onClick = {
                            muatSemuaData(syncUserFirst = true)
                        },
                        enabled = !isLoading
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Refresh"
                        )
                    }

                    IconButton(
                        onClick = {
                            repo.logout()

                            isLoggedIn = false
                            selectedTab = 0
                            errorMessage = null

                            makananList = emptyList()
                            riwayatList = emptyList()
                            ringkasan = null

                            makananUntukDicatat = null
                            makananUntukDiedit = null
                            showAddMakananDialog = false
                        }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Logout,
                            contentDescription = "Keluar"
                        )
                    }
                }
            )
        },

        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = {
                        selectedTab = 0
                        muatSemuaData()
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Restaurant,
                            contentDescription = "Makanan"
                        )
                    },
                    label = {
                        Text("Makanan")
                    }
                )

                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = {
                        selectedTab = 1
                        muatSemuaData()
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.History,
                            contentDescription = "Riwayat"
                        )
                    },
                    label = {
                        Text("Riwayat")
                    }
                )
            }
        },

        floatingActionButton = {
            if (selectedTab == 0) {
                FloatingActionButton(
                    onClick = {
                        showAddMakananDialog = true
                    },
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Tambah Makanan"
                    )
                }
            }
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            if (isLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            if (!errorMessage.isNullOrBlank()) {
                Text(
                    text = errorMessage!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(
                        horizontal = 16.dp,
                        vertical = 4.dp
                    )
                )
            }

            // TAB MAKANAN
            if (selectedTab == 0) {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                ) {
                    DashboardHeader(
                        ringkasan = ringkasan
                    )

                    // SISA RUANG DIPAKAI DAFTAR MAKANAN
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    ) {
                        MakananTabContent(
                            items = makananList,

                            onCatat = { makanan ->
                                makananUntukDicatat = makanan
                            },

                            onEdit = { makanan ->
                                makananUntukDiedit = makanan
                            },

                            onHapus = { item ->
                                scope.launch {
                                    repo.hapusMakanan(item.id)
                                        .onSuccess {
                                            showToast(
                                                "${item.namaMakanan} berhasil dihapus"
                                            )
                                            muatSemuaData()
                                        }
                                        .onFailure {
                                            errorMessage =
                                                it.localizedMessage
                                                    ?: "Gagal menghapus makanan"
                                        }
                                }
                            }
                        )
                    }
                }

            } else {

                // TAB RIWAYAT
                RiwayatTabContent(
                    tanggal = tanggalFilter,

                    onTanggalChange = {
                        tanggalFilter = it
                    },

                    onFilter = {
                        muatSemuaData()
                    },

                    ringkasan = ringkasan,
                    items = riwayatList,

                    onHapus = { item ->
                        scope.launch {
                            repo.hapusRiwayat(item.id)
                                .onSuccess {
                                    showToast("Riwayat berhasil dihapus")
                                    muatSemuaData()
                                }
                                .onFailure {
                                    errorMessage =
                                        it.localizedMessage
                                            ?: "Gagal menghapus riwayat"
                                }
                        }
                    }
                )
            }
        }
    }

    // DIALOG TAMBAH MAKANAN
    if (showAddMakananDialog) {
        TambahMakananDialog(
            onDismiss = {
                showAddMakananDialog = false
            },

            onSimpan = { request ->
                scope.launch {
                    repo.tambahMakanan(request)
                        .onSuccess {
                            showAddMakananDialog = false
                            showToast("Makanan berhasil ditambahkan")
                            muatSemuaData()
                        }
                        .onFailure {
                            errorMessage =
                                it.localizedMessage
                                    ?: "Gagal menambahkan makanan"
                        }
                }
            }
        )
    }

    // DIALOG EDIT MAKANAN
    if (makananUntukDiedit != null) {
        TambahMakananDialog(
            makananEdit = makananUntukDiedit,

            onDismiss = {
                makananUntukDiedit = null
            },

            onSimpan = { request ->
                val makanan = makananUntukDiedit

                if (makanan != null) {
                    scope.launch {
                        repo.updateMakanan(
                            makanan.id,
                            request
                        ).onSuccess {
                            makananUntukDiedit = null
                            showToast("Makanan berhasil diperbarui")
                            muatSemuaData()
                        }.onFailure {
                            errorMessage =
                                it.localizedMessage
                                    ?: "Gagal memperbarui makanan"
                        }
                    }
                }
            }
        )
    }

    // DIALOG CATAT RIWAYAT
    if (makananUntukDicatat != null) {
        CatatRiwayatDialog(
            makanan = makananUntukDicatat!!,
            tanggalDefault = tanggalFilter,

            onDismiss = {
                makananUntukDicatat = null
            },

            onSimpan = { porsi, waktu, tanggal ->
                val makanan = makananUntukDicatat

                if (makanan != null) {
                    scope.launch {
                        repo.tambahRiwayat(
                            RiwayatRequest(
                                makananId = makanan.id,
                                jumlahPorsi = porsi,
                                waktuMakan = waktu.ifBlank { null },
                                tanggal = tanggal.ifBlank { null }
                            )
                        ).onSuccess {
                            makananUntukDicatat = null
                            showToast("Berhasil dicatat ke riwayat")
                            muatSemuaData()
                        }.onFailure {
                            errorMessage =
                                it.localizedMessage
                                    ?: "Gagal mencatat riwayat"
                        }
                    }
                }
            }
        )
    }
}

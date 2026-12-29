
package com.example.nutritrack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
            SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        )
    }

    var showAddMakananDialog by remember { mutableStateOf(false) }
    var makananUntukDicatat by remember { mutableStateOf<MakananItem?>(null) }
    var makananUntukDiedit by remember { mutableStateOf<MakananItem?>(null) }

    fun showToast(msg: String) {
        scope.launch {
            snackbarHostState.showSnackbar(msg)
        }
    }

    fun muatSemuaData(syncUserFirst: Boolean = false) {
        scope.launch {
            isLoading = true
            errorMessage = null

            if (syncUserFirst) {
                repo.syncCurrentUser().onFailure {
                    errorMessage = "Sync gagal: ${it.localizedMessage}"
                }
            }

            repo.getMakanan()
                .onSuccess { makananList = it }
                .onFailure {
                    errorMessage = "Makanan error: ${it.localizedMessage}"
                }

            repo.getRiwayat(tanggalFilter.ifBlank { null })
                .onSuccess { res ->
                    riwayatList = res.data.orEmpty()
                    ringkasan = res.ringkasan
                }
                .onFailure {
                    errorMessage = "Riwayat error: ${it.localizedMessage}"
                }

            isLoading = false
        }
    }

    LaunchedEffect(isLoggedIn) {
        if (isLoggedIn) {
            muatSemuaData(syncUserFirst = true)
        }
    }

    if (!isLoggedIn) {
        AuthScreen(
            isLoading = isLoading,
            errorMessage = errorMessage,
            onLogin = { email, pass ->
                scope.launch {
                    isLoading = true
                    errorMessage = null

                    repo.login(email, pass)
                        .onSuccess { isLoggedIn = true }
                        .onFailure {
                            errorMessage = it.localizedMessage ?: "Login gagal"
                        }

                    isLoading = false
                }
            },
            onRegister = { nama, email, pass ->
                scope.launch {
                    isLoading = true
                    errorMessage = null

                    repo.register(email, pass, nama)
                        .onSuccess { isLoggedIn = true }
                        .onFailure {
                            errorMessage = it.localizedMessage ?: "Register gagal"
                        }

                    isLoading = false
                }
            }
        )
        return
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("NutriTrack", fontWeight = FontWeight.Bold)
                        Text(
                            text = repo.currentUserEmail() ?: "",
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { muatSemuaData(syncUserFirst = true) },
                        enabled = !isLoading
                    ) {
                        Icon(
                            Icons.Default.Refresh,
                            contentDescription = "Refresh & Sync"
                        )
                    }

                    IconButton(
                        onClick = {
                            repo.logout()
                            isLoggedIn = false
                            errorMessage = null
                            makananList = emptyList()
                            riwayatList = emptyList()
                            ringkasan = null
                        }
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.Logout,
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
                            Icons.Default.Restaurant,
                            contentDescription = "Makanan"
                        )
                    },
                    label = { Text("Makanan") }
                )

                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = {
                        selectedTab = 1
                        muatSemuaData()
                    },
                    icon = {
                        Icon(
                            Icons.Default.History,
                            contentDescription = "Riwayat"
                        )
                    },
                    label = { Text("Riwayat") }
                )
            }
        },
        floatingActionButton = {
            if (selectedTab == 0) {
                FloatingActionButton(
                    onClick = { showAddMakananDialog = true }
                ) {
                    Icon(
                        Icons.Default.Add,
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
                .padding(horizontal = 16.dp)
        ) {
            if (isLoading) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            if (!errorMessage.isNullOrBlank()) {
                Text(
                    text = errorMessage!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }

            if (selectedTab == 0) {
                MakananTabContent(
                    items = makananList,
                    onCatat = { makananUntukDicatat = it },
                    onEdit = { makananUntukDiedit = it },
                    onHapus = { item ->
                        scope.launch {
                            repo.hapusMakanan(item.id)
                                .onSuccess {
                                    showToast("${item.namaMakanan} dihapus")
                                    muatSemuaData()
                                }
                                .onFailure {
                                    errorMessage = it.localizedMessage
                                }
                        }
                    }
                )
            } else {
                RiwayatTabContent(
                    tanggal = tanggalFilter,
                    onTanggalChange = { tanggalFilter = it },
                    onFilter = { muatSemuaData() },
                    ringkasan = ringkasan,
                    items = riwayatList,
                    onHapus = { item ->
                        scope.launch {
                            repo.hapusRiwayat(item.id)
                                .onSuccess {
                                    showToast("Riwayat dihapus")
                                    muatSemuaData()
                                }
                                .onFailure {
                                    errorMessage = it.localizedMessage
                                }
                        }
                    }
                )
            }
        }
    }

    if (showAddMakananDialog) {
        TambahMakananDialog(
            onDismiss = { showAddMakananDialog = false },
            onSimpan = { req ->
                scope.launch {
                    repo.tambahMakanan(req)
                        .onSuccess {
                            showAddMakananDialog = false
                            showToast("Makanan ditambahkan")
                            muatSemuaData()
                        }
                        .onFailure {
                            errorMessage = it.localizedMessage
                        }
                }
            }
        )
    }

    if (makananUntukDiedit != null) {
        TambahMakananDialog(
            makananEdit = makananUntukDiedit,
            onDismiss = { makananUntukDiedit = null },
            onSimpan = { request ->
                val item = makananUntukDiedit!!

                scope.launch {
                    repo.updateMakanan(item.id, request)
                        .onSuccess {
                            makananUntukDiedit = null
                            showToast("Makanan berhasil diperbarui")
                            muatSemuaData()
                        }
                        .onFailure {
                            errorMessage = it.localizedMessage
                                ?: "Gagal memperbarui makanan"
                        }
                }
            }
        )
    }

    if (makananUntukDicatat != null) {
        CatatRiwayatDialog(
            makanan = makananUntukDicatat!!,
            tanggalDefault = tanggalFilter,
            onDismiss = { makananUntukDicatat = null },
            onSimpan = { porsi, waktu, tgl ->
                scope.launch {
                    repo.tambahRiwayat(
                        RiwayatRequest(
                            makananId = makananUntukDicatat!!.id,
                            jumlahPorsi = porsi,
                            waktuMakan = waktu.ifBlank { null },
                            tanggal = tgl.ifBlank { null }
                        )
                    ).onSuccess {
                        makananUntukDicatat = null
                        showToast("Berhasil dicatat ke riwayat")
                        muatSemuaData()
                    }.onFailure {
                        errorMessage = it.localizedMessage
                    }
                }
            }
        )
    }
}

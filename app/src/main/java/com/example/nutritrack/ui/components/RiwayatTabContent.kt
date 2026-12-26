package com.example.nutritrack.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.nutritrack.network.RingkasanGizi
import com.example.nutritrack.network.RiwayatItem

@Composable
fun RiwayatTabContent(
    tanggal: String,
    onTanggalChange: (String) -> Unit,
    onFilter: () -> Unit,
    ringkasan: RingkasanGizi?,
    items: List<RiwayatItem>,
    onHapus: (RiwayatItem) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = tanggal,
                onValueChange = onTanggalChange,
                label = { Text("Tanggal (YYYY-MM-DD)") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Button(onClick = onFilter) {
                Text("Muat")
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("Ringkasan Gizi", fontWeight = FontWeight.Bold)
                Text(
                    text = "Kalori: ${ringkasan?.totalKalori ?: 0.0} kkal",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Protein: ${ringkasan?.totalProtein ?: 0.0}g • Karbo: ${ringkasan?.totalKarbohidrat ?: 0.0}g • Lemak: ${ringkasan?.totalLemak ?: 0.0}g",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            contentPadding = PaddingValues(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(items, key = { it.id }) { item ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = item.namaMakanan ?: "Makanan #${item.makananId ?: item.id}",
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = "Porsi: ${item.jumlahPorsi} • ${item.waktuMakan ?: "-"} • ${item.tanggal ?: ""}",
                                style = MaterialTheme.typography.bodySmall
                            )
                            if (item.totalKalori != null) {
                                Text(
                                    text = "Total: ${item.totalKalori} kkal",
                                    style = MaterialTheme.typography.labelSmall
                                )
                            }
                        }
                        IconButton(onClick = { onHapus(item) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Hapus Riwayat")
                        }
                    }
                }
            }
        }
    }
}

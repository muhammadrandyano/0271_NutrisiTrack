
package com.example.nutritrack.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.nutritrack.network.MakananItem

@Composable
fun MakananTabContent(
    items: List<MakananItem>,
    onCatat: (MakananItem) -> Unit,
    onEdit: (MakananItem) -> Unit,
    onHapus: (MakananItem) -> Unit
) {
    if (items.isEmpty()) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Belum ada data makanan. Tekan + untuk menambah.")
        }
        return
    }

    LazyColumn(
        contentPadding = PaddingValues(vertical = 8.dp),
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
                            item.namaMakanan,
                            fontWeight = FontWeight.SemiBold
                        )

                        Text(
                            "${item.kalori} kkal • P: ${item.protein ?: 0.0}g • K: ${item.karbohidrat ?: 0.0}g • L: ${item.lemak ?: 0.0}g",
                            style = MaterialTheme.typography.bodySmall
                        )

                        if (!item.porsi.isNullOrBlank()) {
                            Text(
                                "Porsi: ${item.porsi}",
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OutlinedButton(onClick = { onCatat(item) }) {
                            Text("Catat")
                        }

                        IconButton(onClick = { onEdit(item) }) {
                            Icon(
                                Icons.Default.Edit,
                                contentDescription = "Edit makanan"
                            )
                        }

                        IconButton(onClick = { onHapus(item) }) {
                            Icon(
                                Icons.Default.Delete,
                                contentDescription = "Hapus makanan"
                            )
                        }
                    }
                }
            }
        }
    }
}

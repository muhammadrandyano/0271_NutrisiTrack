
package com.example.nutritrack.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.nutritrack.network.MakananItem

private val NutriPurple = Color(0xFF7655D9)
private val NutriGreen = Color(0xFF36A875)
private val NutriBackground = Color(0xFFF8F7FC)
private val NutriLightPurple = Color(0xFFF0EBFC)
private val NutriTextDark = Color(0xFF242033)
private val NutriTextMuted = Color(0xFF777487)
private val NutriRed = Color(0xFFE05252)

@Composable
fun MakananTabContent(
    items: List<MakananItem>,
    onCatat: (MakananItem) -> Unit,
    onEdit: (MakananItem) -> Unit,
    onHapus: (MakananItem) -> Unit
) {
    var makananUntukDihapus by remember {
        mutableStateOf<MakananItem?>(null)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NutriBackground)
    ) {

        // HEADER KOLEKSI MAKANAN
        if (items.isEmpty()) {
            EmptyMakananState()
        } else {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = 16.dp,
                        end = 16.dp,
                        top = 12.dp,
                        bottom = 8.dp
                    ),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Koleksi Makanan",
                        style = MaterialTheme.typography.titleLarge,
                        color = NutriTextDark,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "${items.size} makanan tersimpan",
                        style = MaterialTheme.typography.bodySmall,
                        color = NutriTextMuted
                    )
                }

                Surface(
                    color = NutriLightPurple,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "${items.size} item",
                        modifier = Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 7.dp
                        ),
                        color = NutriPurple,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }

            // DAFTAR MAKANAN
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 8.dp,
                    bottom = 120.dp
                ),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(
                    items = items,
                    key = { it.id }
                ) { item ->
                    MakananCard(
                        item = item,
                        onCatat = {
                            onCatat(item)
                        },
                        onEdit = {
                            onEdit(item)
                        },
                        onHapus = {
                            makananUntukDihapus = item
                        }
                    )
                }
            }
        }
    }

    // DIALOG KONFIRMASI HAPUS
    makananUntukDihapus?.let { item ->

        AlertDialog(
            onDismissRequest = {
                makananUntukDihapus = null
            },
            shape = RoundedCornerShape(24.dp),
            containerColor = Color.White,

            title = {
                Text(
                    text = "Hapus Makanan?",
                    fontWeight = FontWeight.Bold,
                    color = NutriTextDark
                )
            },

            text = {
                Text(
                    text = "Apakah kamu yakin ingin menghapus ${item.namaMakanan}? Tindakan ini tidak dapat dibatalkan.",
                    color = NutriTextMuted
                )
            },

            confirmButton = {
                Button(
                    onClick = {
                        makananUntukDihapus = null
                        onHapus(item)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NutriRed
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Ya, Hapus")
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        makananUntukDihapus = null
                    }
                ) {
                    Text(
                        text = "Batal",
                        color = NutriTextMuted
                    )
                }
            }
        )
    }
}

@Composable
private fun MakananCard(
    item: MakananItem,
    onCatat: () -> Unit,
    onEdit: () -> Unit,
    onHapus: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            // INFORMASI MAKANAN
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    modifier = Modifier.size(48.dp),
                    shape = RoundedCornerShape(15.dp),
                    color = NutriLightPurple
                ) {
                    Box(
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Restaurant,
                            contentDescription = "Makanan",
                            tint = NutriPurple,
                            modifier = Modifier.size(25.dp)
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = item.namaMakanan,
                        color = NutriTextDark,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "${item.kalori} kkal",
                        color = NutriPurple,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }

                Surface(
                    color = Color(0xFFE7F6EE),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text(
                        text = "MAKANAN",
                        modifier = Modifier.padding(
                            horizontal = 10.dp,
                            vertical = 6.dp
                        ),
                        color = NutriGreen,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // KANDUNGAN GIZI
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                NutritionChip(
                    modifier = Modifier.weight(1f),
                    label = "Protein",
                    value = "${item.protein ?: 0.0} g"
                )

                NutritionChip(
                    modifier = Modifier.weight(1f),
                    label = "Karbo",
                    value = "${item.karbohidrat ?: 0.0} g"
                )

                NutritionChip(
                    modifier = Modifier.weight(1f),
                    label = "Lemak",
                    value = "${item.lemak ?: 0.0} g"
                )
            }

            // KETERANGAN PORSI
            if (!item.porsi.isNullOrBlank()) {
                Text(
                    text = "Keterangan porsi: ${item.porsi}",
                    color = NutriTextMuted,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            // TOMBOL AKSI
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onCatat,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NutriPurple
                    ),
                    contentPadding = PaddingValues(
                        horizontal = 8.dp,
                        vertical = 10.dp
                    )
                ) {
                    Text(
                        text = "Catat Konsumsi",
                        maxLines = 1
                    )
                }

                OutlinedButton(
                    onClick = onEdit,
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Edit makanan",
                        tint = NutriPurple
                    )
                }

                IconButton(
                    onClick = onHapus,
                    modifier = Modifier
                        .background(
                            color = Color(0xFFFFEEEE),
                            shape = RoundedCornerShape(12.dp)
                        )
                        .size(44.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Hapus makanan",
                        tint = NutriRed
                    )
                }
            }
        }
    }
}

@Composable
private fun NutritionChip(
    modifier: Modifier = Modifier,
    label: String,
    value: String
) {
    Column(
        modifier = modifier
            .background(
                color = NutriLightPurple,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(
                horizontal = 6.dp,
                vertical = 10.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = label,
            color = NutriTextMuted,
            style = MaterialTheme.typography.labelSmall
        )

        Text(
            text = value,
            color = NutriTextDark,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Composable
private fun EmptyMakananState() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Surface(
            modifier = Modifier.size(88.dp),
            shape = CircleShape,
            color = NutriLightPurple
        ) {
            Box(
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Restaurant,
                    contentDescription = null,
                    tint = NutriPurple,
                    modifier = Modifier.size(42.dp)
                )
            }
        }

        Spacer(modifier = Modifier.size(18.dp))

        Text(
            text = "Belum Ada Makanan",
            color = NutriTextDark,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.size(6.dp))

        Text(
            text = "Mulai bangun koleksi makananmu dengan menekan tombol + di bawah.",
            color = NutriTextMuted,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

package com.example.nutritrack.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.example.nutritrack.network.MakananItem
import com.example.nutritrack.network.MakananRequest

@Composable
fun TambahMakananDialog(
    onDismiss: () -> Unit,
    onSimpan: (MakananRequest) -> Unit
) {
    var nama by remember { mutableStateOf("") }
    var kalori by remember { mutableStateOf("") }
    var protein by remember { mutableStateOf("0") }
    var karbo by remember { mutableStateOf("0") }
    var lemak by remember { mutableStateOf("0") }
    var porsi by remember { mutableStateOf("1 porsi") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Tambah Makanan") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                OutlinedTextField(
                    value = nama,
                    onValueChange = { nama = it },
                    label = { Text("Nama Makanan") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = kalori,
                    onValueChange = { kalori = it },
                    label = { Text("Kalori (kkal)") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = protein,
                    onValueChange = { protein = it },
                    label = { Text("Protein (g)") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = karbo,
                    onValueChange = { karbo = it },
                    label = { Text("Karbohidrat (g)") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = lemak,
                    onValueChange = { lemak = it },
                    label = { Text("Lemak (g)") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = porsi,
                    onValueChange = { porsi = it },
                    label = { Text("Keterangan Porsi") },
                    singleLine = true
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val kal = kalori.toDoubleOrNull() ?: 0.0
                    if (nama.isNotBlank() && kal > 0.0) {
                        onSimpan(
                            MakananRequest(
                                namaMakanan = nama.trim(),
                                kalori = kal,
                                protein = protein.toDoubleOrNull() ?: 0.0,
                                karbohidrat = karbo.toDoubleOrNull() ?: 0.0,
                                lemak = lemak.toDoubleOrNull() ?: 0.0,
                                porsi = porsi.trim().ifBlank { null }
                            )
                        )
                    }
                }
            ) {
                Text("Simpan")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Batal")
            }
        }
    )
}

@Composable
fun CatatRiwayatDialog(
    makanan: MakananItem,
    tanggalDefault: String,
    onDismiss: () -> Unit,
    onSimpan: (Double, String, String) -> Unit
) {
    var porsi by remember { mutableStateOf("1") }
    var waktuMakan by remember { mutableStateOf("siang") }
    var tanggal by remember { mutableStateOf(tanggalDefault) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Catat: ${makanan.namaMakanan}") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = porsi,
                    onValueChange = { porsi = it },
                    label = { Text("Jumlah Porsi") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = waktuMakan,
                    onValueChange = { waktuMakan = it },
                    label = { Text("Waktu Makan (pagi/siang/malam)") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = tanggal,
                    onValueChange = { tanggal = it },
                    label = { Text("Tanggal (YYYY-MM-DD)") },
                    singleLine = true
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val jml = porsi.toDoubleOrNull() ?: 1.0
                    onSimpan(jml, waktuMakan.trim(), tanggal.trim())
                }
            ) {
                Text("Simpan")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Batal")
            }
        }
    )
}

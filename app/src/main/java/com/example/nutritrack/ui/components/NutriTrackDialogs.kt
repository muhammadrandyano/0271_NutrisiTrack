
package com.example.nutritrack.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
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
    onSimpan: (MakananRequest) -> Unit,
    makananEdit: MakananItem? = null
) {
    key(makananEdit?.id) {
        var nama by remember {
            mutableStateOf(makananEdit?.namaMakanan ?: "")
        }

        var kalori by remember {
            mutableStateOf(makananEdit?.kalori?.toString() ?: "")
        }

        var protein by remember {
            mutableStateOf(makananEdit?.protein?.toString() ?: "0")
        }

        var karbo by remember {
            mutableStateOf(makananEdit?.karbohidrat?.toString() ?: "0")
        }

        var lemak by remember {
            mutableStateOf(makananEdit?.lemak?.toString() ?: "0")
        }

        var porsi by remember {
            mutableStateOf(makananEdit?.porsi ?: "1 porsi")
        }

        AlertDialog(
            onDismissRequest = onDismiss,
            title = {
                Text(
                    if (makananEdit == null) {
                        "Tambah Makanan"
                    } else {
                        "Edit Makanan"
                    }
                )
            },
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
                        val kal = kalori.toDoubleOrNull()
                        val prot = protein.toDoubleOrNull()
                        val karb = karbo.toDoubleOrNull()
                        val le = lemak.toDoubleOrNull()

                        if (
                            nama.isNotBlank() &&
                            kal != null && kal > 0.0 &&
                            prot != null && prot >= 0.0 &&
                            karb != null && karb >= 0.0 &&
                            le != null && le >= 0.0
                        ) {
                            onSimpan(
                                MakananRequest(
                                    namaMakanan = nama.trim(),
                                    kalori = kal,
                                    protein = prot,
                                    karbohidrat = karb,
                                    lemak = le,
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
                    val jumlah = porsi.toDoubleOrNull()

                    if (jumlah != null && jumlah > 0) {
                        onSimpan(
                            jumlah,
                            waktuMakan.trim(),
                            tanggal.trim()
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

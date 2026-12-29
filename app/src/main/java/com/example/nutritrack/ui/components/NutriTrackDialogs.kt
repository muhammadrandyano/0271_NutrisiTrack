
package com.example.nutritrack.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.nutritrack.network.MakananItem
import com.example.nutritrack.network.MakananRequest

private val DialogShape = RoundedCornerShape(24.dp)

@Composable
private fun NutriTrackInput(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    numeric: Boolean = false
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        shape = RoundedCornerShape(14.dp),
        keyboardOptions = KeyboardOptions(
            keyboardType = if (numeric) KeyboardType.Decimal
            else KeyboardType.Text
        ),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            focusedLabelColor = MaterialTheme.colorScheme.primary,
            cursorColor = MaterialTheme.colorScheme.primary
        )
    )
}

@Composable
fun TambahMakananDialog(
    onDismiss: () -> Unit,
    onSimpan: (MakananRequest) -> Unit,
    makananEdit: MakananItem? = null
) {
    var nama by remember(makananEdit?.id) {
        mutableStateOf(makananEdit?.namaMakanan ?: "")
    }

    var kalori by remember(makananEdit?.id) {
        mutableStateOf(makananEdit?.kalori?.toString() ?: "")
    }

    var protein by remember(makananEdit?.id) {
        mutableStateOf(makananEdit?.protein?.toString() ?: "0")
    }

    var karbo by remember(makananEdit?.id) {
        mutableStateOf(makananEdit?.karbohidrat?.toString() ?: "0")
    }

    var lemak by remember(makananEdit?.id) {
        mutableStateOf(makananEdit?.lemak?.toString() ?: "0")
    }

    var porsi by remember(makananEdit?.id) {
        mutableStateOf(makananEdit?.porsi ?: "1 porsi")
    }

    var errorMessage by remember(makananEdit?.id) {
        mutableStateOf("")
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        shape = DialogShape,
        containerColor = MaterialTheme.colorScheme.surface,
        title = {
            Column {
                Text(
                    text = if (makananEdit == null)
                        "Tambah Makanan" else "Edit Makanan",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = if (makananEdit == null)
                        "Masukkan informasi nilai gizi makanan."
                    else
                        "Perbarui informasi makananmu.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 420.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                NutriTrackInput(
                    value = nama,
                    onValueChange = { nama = it },
                    label = "Nama Makanan"
                )

                NutriTrackInput(
                    value = kalori,
                    onValueChange = { kalori = it },
                    label = "Kalori (kkal)",
                    numeric = true
                )

                NutriTrackInput(
                    value = protein,
                    onValueChange = { protein = it },
                    label = "Protein (gram)",
                    numeric = true
                )

                NutriTrackInput(
                    value = karbo,
                    onValueChange = { karbo = it },
                    label = "Karbohidrat (gram)",
                    numeric = true
                )

                NutriTrackInput(
                    value = lemak,
                    onValueChange = { lemak = it },
                    label = "Lemak (gram)",
                    numeric = true
                )

                NutriTrackInput(
                    value = porsi,
                    onValueChange = { porsi = it },
                    label = "Keterangan Porsi"
                )

                if (errorMessage.isNotBlank()) {
                    Text(
                        text = errorMessage,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val kal = kalori.toDoubleOrNull()
                    val prot = protein.toDoubleOrNull()
                    val karb = karbo.toDoubleOrNull()
                    val lemakValue = lemak.toDoubleOrNull()

                    errorMessage = when {
                        nama.isBlank() ->
                            "Nama makanan wajib diisi."

                        kal == null || kal <= 0 ->
                            "Kalori harus lebih dari 0."

                        prot == null || prot < 0 ->
                            "Protein tidak valid."

                        karb == null || karb < 0 ->
                            "Karbohidrat tidak valid."

                        lemakValue == null || lemakValue < 0 ->
                            "Lemak tidak valid."

                        else -> ""
                    }

                    if (errorMessage.isBlank()) {
                        onSimpan(
                            MakananRequest(
                                namaMakanan = nama.trim(),
                                kalori = kal!!,
                                protein = prot!!,
                                karbohidrat = karb!!,
                                lemak = lemakValue!!,
                                porsi = porsi.trim().ifBlank { null }
                            )
                        )
                    }
                },
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    if (makananEdit == null)
                        "Simpan Makanan"
                    else
                        "Simpan Perubahan"
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    "Batal",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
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
    var porsi by remember(makanan.id) {
        mutableStateOf("1")
    }

    var waktuMakan by remember(makanan.id) {
        mutableStateOf("siang")
    }

    var tanggal by remember(makanan.id, tanggalDefault) {
        mutableStateOf(tanggalDefault)
    }

    var errorMessage by remember(makanan.id) {
        mutableStateOf("")
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        shape = DialogShape,
        containerColor = MaterialTheme.colorScheme.surface,
        title = {
            Column {
                Text(
                    text = "Catat Konsumsi",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = makanan.namaMakanan,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 360.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                NutriTrackInput(
                    value = porsi,
                    onValueChange = { porsi = it },
                    label = "Jumlah Porsi",
                    numeric = true
                )

                NutriTrackInput(
                    value = waktuMakan,
                    onValueChange = { waktuMakan = it },
                    label = "Waktu Makan (pagi/siang/malam)"
                )

                NutriTrackInput(
                    value = tanggal,
                    onValueChange = { tanggal = it },
                    label = "Tanggal (YYYY-MM-DD)"
                )

                if (errorMessage.isNotBlank()) {
                    Text(
                        text = errorMessage,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val jumlah = porsi.toDoubleOrNull()

                    errorMessage = when {
                        jumlah == null || jumlah <= 0 ->
                            "Jumlah porsi harus lebih dari 0."

                        waktuMakan.isBlank() ->
                            "Waktu makan wajib diisi."

                        !tanggal.matches(
                            Regex("\\d{4}-\\d{2}-\\d{2}")
                        ) ->
                            "Format tanggal harus YYYY-MM-DD."

                        else -> ""
                    }

                    if (errorMessage.isBlank()) {
                        onSimpan(
                            jumlah!!,
                            waktuMakan.trim(),
                            tanggal.trim()
                        )
                    }
                },
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text("Simpan Konsumsi")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    "Batal",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    )
}

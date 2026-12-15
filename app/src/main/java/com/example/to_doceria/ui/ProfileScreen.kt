package com.example.todoceria.ui

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todoceria.data.TodoViewModel
import com.example.todoceria.ui.theme.Palette

@Composable
fun ProfileScreen(vm: TodoViewModel, onLogout: () -> Unit) {
    val context = LocalContext.current
    val profile by vm.profile.collectAsStateCompat()
    val p = profile ?: return

    var showEdit by remember { mutableStateOf(false) }
    var showPassword by remember { mutableStateOf(false) }
    val avatarIndex = p.avatarIndex.coerceIn(0, doodleAvatarCount - 1)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Palette.Orange)
    ) {
        // Orange Header with selected Doodle Avatar, Name & Email
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(top = 20.dp, bottom = 26.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            DoodleAvatar(
                index = avatarIndex,
                size = 96.dp,
                borderColor = Color.White,
                borderWidth = 3.dp
            )
            Spacer(Modifier.height(12.dp))
            Text(p.name, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text(p.email, fontSize = 14.sp, color = Color.White.copy(alpha = 0.9f))
        }

        // Rounded Peach/White Sheet
        Surface(
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
            color = Palette.White
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 22.dp)
            ) {
                Text(
                    "Pilih Avatar",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Palette.Ink
                )
                Spacer(Modifier.height(10.dp))

                // 2 rows x 6 columns Doodle Avatar grid
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(Palette.PeachSoft)
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    val rows = (0 until doodleAvatarCount).chunked(6)
                    rows.forEach { rowIndices ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            rowIndices.forEach { index ->
                                val selected = index == avatarIndex
                                DoodleAvatar(
                                    index = index,
                                    size = 46.dp,
                                    borderColor = if (selected) Palette.Orange else Palette.Peach,
                                    borderWidth = if (selected) 3.dp else 1.dp,
                                    modifier = Modifier.clickable { vm.setAvatar(index) }
                                )
                            }
                        }
                    }
                }

                Spacer(Modifier.height(18.dp))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(Palette.Peach.copy(alpha = 0.35f))
                        .padding(16.dp)
                ) {
                    InfoRow("Nama", p.name)
                    Spacer(Modifier.height(12.dp))
                    InfoRow("Email", p.email)
                }

                Spacer(Modifier.height(20.dp))
                Button(
                    onClick = { showEdit = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Palette.Blue)
                ) {
                    Text("Edit Profile", fontWeight = FontWeight.Bold, color = Color.White)
                }

                Spacer(Modifier.height(12.dp))
                Button(
                    onClick = { showPassword = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Palette.Orange)
                ) {
                    Text("Change Password", fontWeight = FontWeight.Bold, color = Color.White)
                }

                Spacer(Modifier.height(12.dp))
                OutlinedButton(
                    onClick = {
                        vm.logout()
                        onLogout()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.5.dp, Palette.Red),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Palette.Red)
                ) {
                    Text("Logout", fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(24.dp))
            }
        }
    }

    if (showEdit) {
        EditProfileDialog(
            initialName = p.name,
            initialEmail = p.email,
            onDismiss = { showEdit = false },
            onSave = { name, email ->
                vm.updateProfile(name, email) { ok, message ->
                    Toast.makeText(
                        context,
                        message ?: if (ok) "Profil berhasil diperbarui" else "Gagal memperbarui profil",
                        Toast.LENGTH_SHORT
                    ).show()
                    if (ok) showEdit = false
                }
            }
        )
    }

    if (showPassword) {
        ChangePasswordDialog(
            onDismiss = { showPassword = false },
            onSave = { oldPass, newPass ->
                vm.changePassword(oldPass, newPass) { ok, message ->
                    Toast.makeText(
                        context,
                        message ?: if (ok) "Password berhasil diubah" else "Gagal mengubah password",
                        Toast.LENGTH_SHORT
                    ).show()
                    if (ok) showPassword = false
                }
            }
        )
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Column {
        Text(label, fontSize = 12.sp, color = Palette.Ink.copy(alpha = 0.6f))
        Text(value, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Palette.Ink)
    }
}

@Composable
private fun EditProfileDialog(
    initialName: String,
    initialEmail: String,
    onDismiss: () -> Unit,
    onSave: (String, String) -> Unit
) {
    var name by remember { mutableStateOf(initialName) }
    var email by remember { mutableStateOf(initialEmail) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Profile", fontWeight = FontWeight.Bold, color = Palette.Ink) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Nama") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp)
                )
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                )
            }
        },
        confirmButton = {
            TextButton(onClick = {
                if (name.isNotBlank() && email.isNotBlank()) onSave(name.trim(), email.trim())
            }) { Text("Simpan", color = Palette.Orange, fontWeight = FontWeight.Bold) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Batal", color = Palette.Ink.copy(alpha = 0.6f)) }
        }
    )
}

@Composable
private fun ChangePasswordDialog(
    onDismiss: () -> Unit,
    onSave: (String, String) -> Unit
) {
    var oldPass by remember { mutableStateOf("") }
    var newPass by remember { mutableStateOf("") }
    var confirmPass by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Change Password", fontWeight = FontWeight.Bold, color = Palette.Ink) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = oldPass,
                    onValueChange = { oldPass = it },
                    label = { Text("Password lama") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
                )
                OutlinedTextField(
                    value = newPass,
                    onValueChange = { newPass = it },
                    label = { Text("Password baru") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
                )
                OutlinedTextField(
                    value = confirmPass,
                    onValueChange = { confirmPass = it },
                    label = { Text("Konfirmasi password baru") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
                )
                error?.let { Text(it, color = Palette.Red, fontSize = 13.sp) }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                error = when {
                    oldPass.isBlank() -> "Masukkan password lama"
                    newPass.length < 6 -> "Password baru minimal 6 karakter"
                    newPass != confirmPass -> "Konfirmasi password tidak cocok"
                    else -> null
                }
                if (error == null) onSave(oldPass, newPass)
            }) { Text("Simpan", color = Palette.Orange, fontWeight = FontWeight.Bold) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Batal", color = Palette.Ink.copy(alpha = 0.6f)) }
        }
    )
}

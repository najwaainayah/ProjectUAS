package com.example.todoceria.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todoceria.data.TodoViewModel
import com.example.todoceria.ui.theme.Palette

@Composable
fun LoginScreen(vm: TodoViewModel, onLoggedIn: () -> Unit) {
    val profile by vm.profile.collectAsStateCompat()
    val isLoading by vm.isAuthLoading.collectAsStateCompat()

    var isRegisterMode by remember { mutableStateOf(profile == null) }
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(profile?.isLoggedIn) {
        if (profile?.isLoggedIn == true) onLoggedIn()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Palette.White)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        DoodleAvatar(
            index = profile?.avatarIndex ?: 0,
            size = 88.dp,
            borderColor = Palette.Orange,
            borderWidth = 2.5.dp
        )
        Spacer(Modifier.height(14.dp))
        Text("Todo Ceria", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Palette.Red)
        Text("Atur tugasmu dengan ceria!", color = Palette.Ink.copy(alpha = 0.6f))
        Spacer(Modifier.height(32.dp))

        if (isRegisterMode) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nama") },
                singleLine = true,
                enabled = !isLoading,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            )
            Spacer(Modifier.height(12.dp))
        }

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            singleLine = true,
            enabled = !isLoading,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            singleLine = true,
            enabled = !isLoading,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )

        error?.let {
            Spacer(Modifier.height(8.dp))
            Text(it, color = Palette.Red, fontSize = 13.sp)
        }

        Spacer(Modifier.height(20.dp))
        Button(
            onClick = {
                error = null
                if (isRegisterMode) {
                    if (name.isBlank() || email.isBlank() || password.length < 6) {
                        error = "Isi semua data (password minimal 6 karakter)"
                    } else {
                        vm.register(name.trim(), email.trim(), password) { ok, message ->
                            if (!ok) error = message ?: "Pendaftaran gagal"
                        }
                    }
                } else {
                    if (email.isBlank() || password.isBlank()) {
                        error = "Isi email dan password"
                    } else {
                        vm.login(email.trim(), password) { ok, message ->
                            if (!ok) error = message ?: "Email atau password salah"
                        }
                    }
                }
            },
            enabled = !isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Palette.Orange)
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    color = Color.White,
                    strokeWidth = 2.5.dp,
                    modifier = Modifier.size(22.dp)
                )
            } else {
                Text(
                    if (isRegisterMode) "Daftar" else "Masuk",
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }

        Spacer(Modifier.height(8.dp))
        TextButton(
            onClick = {
                error = null
                isRegisterMode = !isRegisterMode
            },
            enabled = !isLoading
        ) {
            Text(
                text = if (isRegisterMode) "Sudah punya akun? Masuk" else "Belum punya akun? Daftar",
                color = Palette.Blue,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

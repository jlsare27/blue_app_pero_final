package com.example.blue_app.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.blue_app.*
import com.example.blue_app.R
import com.example.blue_app.components.ClickableTextComponent
import com.example.blue_app.components.CustomButton
import com.example.blue_app.components.CustomTextField
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

@Composable
fun LoginScreen(
    onLoginClick: () -> Unit = {},
    onRegisterClick: () -> Unit = {},
    onForgotPasswordClick: () -> Unit = {}
) {
    val email = remember { mutableStateOf("") }
    val password = remember { mutableStateOf("") }
    val context = LocalContext.current
    val colorScheme = MaterialTheme.colorScheme


    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.background),
            contentDescription = "Fondo de pantalla",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            colorScheme.primary.copy(alpha = 0.3f),
                            colorScheme.primaryContainer.copy(alpha = 0.7f)
                        ),
                        startY = 0f,
                        endY = 1000f
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                shape = RoundedCornerShape(16.dp),
                color = colorScheme.surface.copy(alpha = 0.9f),
                shadowElevation = 8.dp
            ) {
                Column(
                    modifier = Modifier
                        .padding(24.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Iniciar Sesión",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            color = colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        ),
                        modifier = Modifier.padding(bottom = 24.dp)
                    )

                    CustomTextField(
                        value = email.value,
                        onValueChange = { email.value = it },
                        label = "Email",
                        leadingIcon = Icons.Default.Email,
                        containerColor = colorScheme.surfaceVariant,
                        borderColor = Color.Transparent
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    CustomTextField(
                        value = password.value,
                        onValueChange = { password.value = it },
                        label = "Contraseña",
                        leadingIcon = Icons.Default.Lock,
                        isPassword = true,
                        containerColor = colorScheme.surfaceVariant,
                        borderColor = Color.Transparent
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    CustomButton(
                        onClick = {
                            val request = LoginRequest(
                                email = email.value,
                                password = password.value
                            )

                            ApiClient.authService.login(request)
                                .enqueue(object : Callback<AuthResponse> {
                                    override fun onResponse(call: Call<AuthResponse>, response: Response<AuthResponse>) {
                                        if (response.isSuccessful && response.body()?.success == true) {
                                            val token = response.body()?.data?.token
                                            val userId = response.body()?.data?.user?.id

                                            saveToken(context, token ?: "")
                                            saveUserId(context, userId ?: 0) // 👈 Guardamos ID del usuario

                                            onLoginClick()
                                        } else {
                                            Toast.makeText(context, "Credenciales inválidas", Toast.LENGTH_LONG).show()
                                        }
                                    }

                                    override fun onFailure(call: Call<AuthResponse>, t: Throwable) {
                                        Toast.makeText(context, "Error de conexión: ${t.message}", Toast.LENGTH_LONG).show()
                                    }
                                })
                        },
                        text = "Iniciar sesión",
                        containerColor = colorScheme.primary,
                        contentColor = colorScheme.onPrimary,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            ClickableTextComponent(
                text = "No tienes cuenta? Regístrate",
                onClick = onRegisterClick,
                color = colorScheme.onSurfaceVariant
            )
        }
    }
}

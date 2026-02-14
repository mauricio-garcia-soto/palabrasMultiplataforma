package com.example.juegopalabras

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.palabrasmultiplaforma.UI.PreferenciasViewModel
import org.jetbrains.compose.resources.painterResource
import palabrasmultiplaforma.composeapp.generated.resources.Res
import palabrasmultiplaforma.composeapp.generated.resources.ojo
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow

class CrearUsuarioScreen(val viewModel: PreferenciasViewModel): Screen {

    @Composable
    override fun Content() {
        PantallaCrearUsuario(viewModel)
    }


    @Composable
    fun PantallaCrearUsuario(viewModel: PreferenciasViewModel) {
        val state by viewModel.uiState.collectAsState()
        var usuario by remember { mutableStateOf("") }
        var contraseña by remember { mutableStateOf("") }
        var email by remember { mutableStateOf("") }
        var visible by remember { mutableStateOf(false) }
        val colorDelTexto = if (state.modoNocturno) Color.White else Color.Black
        val navigator = LocalNavigator.currentOrThrow


        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Usuario",
                fontSize = state.tamañoTexto.sp,
                color = colorDelTexto,
                modifier = Modifier.padding(end = 220.dp, bottom = 10.dp)
            )
            TextField(
                modifier = Modifier.padding(bottom = 35.dp),
                value = usuario,
                onValueChange = { usuario = it },
            )
            Text(
                "Contraseña",
                color = colorDelTexto,
                fontSize = state.tamañoTexto.sp,
                modifier = Modifier.padding(end = 200.dp, bottom = 10.dp)
            )
            OutlinedTextField(
                modifier = Modifier.padding(bottom = 35.dp),
                value = contraseña,
                onValueChange = { contraseña = it },
                visualTransformation = if (!visible) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
                trailingIcon = {
                    IconButton(onClick = { visible = !visible }) {
                        Icon(
                            painter = painterResource(Res.drawable.ojo),
                            contentDescription = "ojo"
                        )
                    }
                })
            Text(
                "Email",
                color = colorDelTexto,
                fontSize = state.tamañoTexto.sp,
                modifier = Modifier.padding(end = 235.dp, bottom = 10.dp)
            )
            TextField(
                modifier = Modifier.padding(bottom = 35.dp),
                value = usuario,
                onValueChange = { usuario = it },
            )
            Button(
                onClick = { navigator.push(PaginaInicioSesionScreen(viewModel)) },
                modifier = Modifier.padding(bottom = 7.dp)
            ) {
                Text("Crear cuenta", color = colorDelTexto, fontSize = state.tamañoTexto.sp)
            }

        }
    }
}


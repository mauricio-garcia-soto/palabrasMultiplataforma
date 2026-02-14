package com.example.juegopalabras

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.palabrasmultiplaforma.UI.PreferenciasViewModel
import androidx.compose.ui.graphics.Color
import cafe.adriel.voyager.core.screen.Screen

class PaginaPrincipalScreen(val viewModel: PreferenciasViewModel): Screen{
    @Composable
    override fun Content(){
        pantallaPrincipal(viewModel)
    }
}



@Composable
fun pantallaPrincipal(viewModel: PreferenciasViewModel){
    val state by viewModel.uiState.collectAsState()
    val colorDelTexto = if (state.modoNocturno) Color.White else Color.Black

    Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text("La palabra del dia es:", color =colorDelTexto , fontSize = state.tamañoTexto.sp, modifier = Modifier.padding(bottom = 20.dp))

        Text(state.palabraActual.palabra, fontSize = (10 + state.tamañoTexto).sp,color=colorDelTexto, modifier = Modifier.padding(bottom = 10.dp))
        Text(state.palabraActual.significado, fontSize = state.tamañoTexto.sp,color=colorDelTexto, modifier = Modifier.padding(bottom = 20.dp))


        Button(onClick = {viewModel.nuevaPalabraAleatoria()}) {
            Text("Pracitcar nueva palabra", color =colorDelTexto , fontSize = state.tamañoTexto.sp)
        }

    }
}

package com.example.juegopalabras


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.transitions.SlideTransition
import com.example.palabrasmultiplaforma.UI.PreferenciasViewModel

class PersonalizacionScreen(val viewModel: PreferenciasViewModel): Screen{
    @Composable
    override fun Content(){
        PantallaPersonalizacion(viewModel)
    }
}

@Composable
fun PantallaPersonalizacion( viewModel: PreferenciasViewModel){
    val state by viewModel.uiState.collectAsState()
    val colors = listOf(Color.Blue, Color.Green, Color.Yellow, Color.Red)
    val tamañoLetras = listOf(12, 16, 24)
    val colorDelTexto = if (state.modoNocturno) Color.White else Color.Black


    Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {

        Row(modifier = Modifier.padding(bottom = 30.dp)){
            Text("Modo nocturno", color = colorDelTexto, fontSize = state.tamañoTexto.sp,modifier = Modifier.padding(top = 10.dp, end = 25.dp))
            Switch(checked = state.modoNocturno , onCheckedChange = {viewModel.actualizarModoNocturno(it)})

        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(bottom = 25.dp).horizontalScroll(
            rememberScrollState()
        )) {
            Text("Personliza el color del tema: ", color = colorDelTexto, fontSize = state.tamañoTexto.sp, modifier = Modifier.padding(top = 10.dp))
            colors.forEach { color ->

                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(color)
                        .clickable { viewModel.actualizarColorTema(color) }
                        .border(
                            width = if (state.colorTema == color) 3.dp else 0.dp,
                            color = Color.Black,
                            shape = CircleShape
                        )
                )
            }
        }
        Text("Personliza el tamaño de las letras: ", color = colorDelTexto, fontSize = state.tamañoTexto.sp, modifier = Modifier.padding(top = 20.dp))
        Column {
            tamañoLetras.forEach { tamaño ->
                Row(Modifier.clickable { viewModel.actualizarTamañoLetra(tamaño) }, verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(selected = (state.tamañoTexto == tamaño), onClick = { viewModel.actualizarTamañoLetra(tamaño) })
                   val texto= when(tamaño){
                       12->"Pequeño"
                       16->"Mediano"
                       24->"Grande"
                       else -> ""
                   }
                    Text(texto, color = colorDelTexto, fontSize =state.tamañoTexto.sp)
                }
            }
        }

    }
}

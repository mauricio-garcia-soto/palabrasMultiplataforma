package com.example.palabrasmultiplaforma.UI

import androidx.compose.ui.graphics.Color
import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.example.palabrasmultiplaforma.Models.Palabra
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update


class PreferenciasViewModel : ScreenModel {

    val listaPalabras = listOf(
        Palabra("Efímero", "Aquello que dura por un periodo muy corto de tiempo."),
        Palabra("Resiliencia", "Capacidad de adaptación de un ser vivo frente a un agente perturbador."),
        Palabra("Serendipia", "Hallazgo afortunado e inesperado que se produce cuando se está buscando otra cosa."),
        Palabra("Elocuencia", "Facultad de hablar con fluidez y propiedad para convencer."),
        Palabra("Inmarcesible", "Que no se puede marchitar."),
        Palabra("Etéreo", "Extremadamente delicado y ligero, algo fuera de este mundo."),
        Palabra("Sempiterno", "Que durará siempre; que habiendo tenido principio, no tendrá fin."),
        Palabra("Petricor", "Es el nombre que recibe el olor a lluvia al caer sobre suelos secos."),
        Palabra("Melifluo", "Un sonido suave, dulce y delicado."),
        Palabra("Inefable", "Algo tan increíble que no puede ser expresado con palabras."),
        Palabra("Luminiscencia", "Propiedad de un cuerpo de emitir una luz débil pero visible en la oscuridad."),
        Palabra("Mondo", "Limpio y libre de cosas añadidas o superfluas."),
        Palabra("Bonhomía", "Afabilidad, sencillez, bondad y honradez en el carácter."),
        Palabra("Nefelibata", "Dicho de una persona soñadora que no se apercibe de la realidad."),
        Palabra("Ataraxia", "Estado de ánimo que se caracteriza por la tranquilidad y la total ausencia de deseos o miedos."),
        Palabra("Entelequia", "Cosa, persona o situación perfecta e ideal que solo existe en la imaginación."),
        Palabra("Iridiscencia", "Fenómeno óptico donde el tono de la luz varía creando pequeños arcoíris."),
        Palabra("Ojalá", "Denota vivo deseo de que suceda algo."),
        Palabra("Limerencia", "Estado mental involuntario en el cual una persona siente una atracción romántica profunda por otra."),
        Palabra("Acendrado", "Puro, sin mancha ni defecto."),
        Palabra("Arrebol", "Cuando las nubes adquieren un color rojo al ser iluminadas por los rayos del sol."),
        Palabra("Utopía", "Plan, proyecto, doctrina o sistema optimista que aparece como irrealizable."),
        Palabra("Amplexo", "Sinónimo de abrazo."),
        Palabra("Alba", "Primera luz del día antes de salir el sol."),
        Palabra("Vulnerabilidad", "Capacidad de ser herido o recibir daños, física o moralmente.")
    )

    private val _uiState = MutableStateFlow(PreferenciasState(palabraActual = listaPalabras.random()))
    val uiState: StateFlow<PreferenciasState> = _uiState.asStateFlow()

    fun actualizarTamañoLetra(nuevoTamaño: Int) {
        _uiState.update { it.copy(tamañoTexto = nuevoTamaño) }
    }

    fun actualizarModoNocturno(activado: Boolean) {
        _uiState.update { it.copy(modoNocturno = activado) }
    }

    fun actualizarColorTema(color: Color) {
        _uiState.update { it.copy(colorTema = color) }
    }

    fun nuevaPalabraAleatoria() {
        _uiState.update { it.copy(palabraActual = listaPalabras.random()) }
    }

    // Si necesitas usar corrutinas, ahora usas `screenModelScope` en lugar de `viewModelScope`
}

data class PreferenciasState(
    val tamañoTexto: Int = 16,
    val modoNocturno: Boolean = false,
    val colorTema: Color = Color.Blue,
    val palabraActual: Palabra
)
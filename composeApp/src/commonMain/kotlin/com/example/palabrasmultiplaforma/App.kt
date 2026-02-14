import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.transitions.SlideTransition
import com.example.juegopalabras.PaginaInicioSesionScreen
import com.example.juegopalabras.PaginaPrincipalScreen
import com.example.juegopalabras.PersonalizacionScreen
import com.example.palabrasmultiplaforma.UI.PreferenciasViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App() {
    val viewModel = remember { PreferenciasViewModel() }
    val state by viewModel.uiState.collectAsState()

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val colorDeFondo = if (state.modoNocturno) Color(0xFF121212) else Color.White

    MaterialTheme {
        Navigator(PaginaInicioSesionScreen(viewModel)) { navigator ->
            ModalNavigationDrawer(
                drawerState = drawerState,
                drawerContent = {
                    ModalDrawerSheet(
                        drawerContainerColor = state.colorTema,
                        drawerTonalElevation = 4.dp,
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "Menú", color = Color.White, style = MaterialTheme.typography.titleLarge)
                            Spacer(modifier = Modifier.height(16.dp))
                            HorizontalDivider(color = Color.White.copy(alpha = 0.5f))

                            NavigationDrawerItem(
                                label = { Text("Palabras diarias") },
                                selected = false,
                                onClick = {
                                    scope.launch { drawerState.close() }
                                    navigator.replaceAll(PaginaPrincipalScreen(viewModel))
                                }
                            )
                            NavigationDrawerItem(
                                label = { Text("Personalización") },
                                selected = false,
                                onClick = {
                                    scope.launch { drawerState.close() }
                                    navigator.push(PersonalizacionScreen(viewModel))
                                }
                            )
                            NavigationDrawerItem(
                                label = { Text("Salir") },
                                selected = false,
                                onClick = {
                                    scope.launch { drawerState.close() }
                                    navigator.replaceAll(PaginaInicioSesionScreen(viewModel))
                                }
                            )
                        }
                    }
                },
            ) {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text(text = "Palabras diarias", color = Color.White) },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = state.colorTema
                            ),
                            navigationIcon = {
                                IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                    Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color.White)
                                }
                            }
                        )
                    }
                ) { paddingValues ->
                    Box(
                        modifier = Modifier
                            .padding(paddingValues)
                            .fillMaxSize()
                            .background(colorDeFondo)
                    ) {

                        SlideTransition(navigator)
                    }
                }
            }
        }
    }
}
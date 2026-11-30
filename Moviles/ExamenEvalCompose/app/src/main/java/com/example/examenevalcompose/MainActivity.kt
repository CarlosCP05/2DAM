
package com.example.examenevalcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.examenevalcompose.domain.model.Libro
import com.example.examenevalcompose.domain.useCase.*
import com.example.examenevalcompose.ui.theme.ExamenEvalComposeTheme


class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels { MainViewModelFactory() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ExamenEvalComposeTheme {
                val state by viewModel.state.observeAsState()

                state?.let {
                    BibliotecaPantalla(
                        state = it,
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}


@Composable
fun BibliotecaPantalla(
    state: MainState,
    viewModel: MainViewModel
) {
    Column(
        modifier = Modifier.padding(10.dp)
    ) {
        Row(
            modifier = Modifier
                .background(Color.Magenta)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row {
                Icon(
                    painter = painterResource(id = R.drawable.libro),
                    contentDescription = "libro",
                    modifier = Modifier.size(40.dp),
                )

                Spacer(Modifier.width(10.dp))

                Column {
                    Text("Mi biblioteca")
                    Spacer(Modifier.width(5.dp))
                    Text("Personas y colecciones")
                }
            }
        }

        Personas(
            state = state,
            seleccionado = state.personaSeleccionada,
            seleccionar = { id ->
                viewModel.handleSeleccionPersona(id)
                viewModel.handleSeleccionLibro(-1)
                viewModel.handleCargarLibros(id)
            },
            borrar = {
                state.personaSeleccionada?.let {
                    viewModel.handleDelPersona(it)
                }
            }
        )

        Spacer(Modifier.width(10.dp))

        Libros(
            state = state,
            nombre = state.personas.find {
                it.id == state.personaSeleccionada
            }?.nombre ?: "Sin seleccion",
            seleccionado = state.libroSeleccionado,
            seleccionar = {
                viewModel.handleSeleccionLibro(it)
            },
            marcarLeido = { idLibro ->
                state.personaSeleccionada?.let { idPersona ->
                    viewModel.handleCambiarLeido(idPersona, idLibro)
                }
            },
            borrar = {
                state.personaSeleccionada?.let { idPersona ->
                    state.libroSeleccionado?.let { idLibro ->
                        viewModel.hanldeDelLibro(idPersona, idLibro)
                        viewModel.handleSeleccionLibro(-1)
                    }
                }
            },
            aniadir = { titulo, autor, genero, leido ->
                state.personaSeleccionada?.let { idPersona ->
                    val id = (state.libros?.maxOfOrNull { it.id } ?: 0) + 1

                    viewModel.handleAddLibro(
                        idPersona,
                        Libro(id, titulo, autor, genero, leido)
                    )
                }
            }
        )
    }
}


@Composable
fun Libros(
    state: MainState,
    nombre: String,
    seleccionado: Int?,
    seleccionar: (Int) -> Unit,
    marcarLeido: (Int) -> Unit,
    borrar: () -> Unit,
    aniadir: (String, String, String, Boolean) -> Unit
) {
    var libros: List<Libro>? = state.libros
    if (libros == null) libros = listOf()

    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row {
                Icon(
                    painter = painterResource(id = R.drawable.libro),
                    contentDescription = "libro"
                )

                Spacer(modifier = Modifier.width(10.dp))
                Text("Libros de $nombre")
            }

            Text("${libros.size} libros")
        }

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(5.dp),
            modifier = Modifier.weight(1f, fill = false)
        ) {
            items(libros) { libro ->
                TarjetaLibro(
                    titulo = libro.titulo,
                    autor = libro.autor,
                    genero = libro.genero,
                    leido = libro.leido,
                    seleccionado = seleccionado == libro.id,
                    seleccionar = { seleccionar(libro.id) },
                    marcarLeido = { marcarLeido(libro.id) },
                    borrar = borrar
                )
            }
        }

        FormularioLibro(
            habilitado = state.personaSeleccionada != null,
            aniadir = aniadir
        )
    }
}



@Composable
fun TarjetaLibro(
    titulo: String,
    autor: String,
    genero: String,
    leido: Boolean,
    seleccionado: Boolean,
    seleccionar: () -> Unit,
    marcarLeido: () -> Unit,
    borrar: () -> Unit
) {
    Card {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    if (seleccionado) Color.LightGray
                    else Color.Transparent
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable {
                        seleccionar()
                    },
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Text(titulo)
                Text(autor, fontSize = 12.sp)

                Row {
                    if (leido) Text("Leido", color = Color.Green, fontSize = 8.sp)
                    else Text("Sin leer", color = Color.Red, fontSize = 8.sp)

                    Text(" | ")
                    Text(genero, fontSize = 8.sp)
                }
            }

            Checkbox(
                checked = leido,
                onCheckedChange = { nuevoEstado ->
                    marcarLeido()
                }
            )

            if (seleccionado) {
                Button(
                    onClick = borrar,
                    colors = ButtonColors(
                        Color.Red,
                        Color.Black,
                        Color.Magenta,
                        Color.Gray
                    )
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.papelera),
                        contentDescription = "papelera",
                        tint = Color.White
                    )
                }
            }
        }
    }
}



@Composable
fun FormularioLibro(
    habilitado: Boolean,
    aniadir: (String, String, String, Boolean) -> Unit
) {
    var titulo by remember { mutableStateOf("") }
    var autor by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var leido by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp)
    ) {
        Text("Añadir libro")

        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Título") },
            modifier = Modifier.fillMaxWidth(),
            enabled = habilitado
        )

        OutlinedTextField(
            value = autor,
            onValueChange = { autor = it },
            label = { Text("Autor") },
            modifier = Modifier.fillMaxWidth(),
            enabled = habilitado
        )

        OutlinedTextField(
            value = genero,
            onValueChange = { genero = it },
            label = { Text("Género") },
            modifier = Modifier.fillMaxWidth(),
            enabled = habilitado
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = leido,
                onCheckedChange = { leido = it },
                enabled = habilitado
            )

            Text("¿Está leído?")
        }

        Button(
            onClick = {
                aniadir(titulo, autor, genero, leido)

                titulo = ""
                autor = ""
                genero = ""
                leido = false
            },
            enabled = habilitado &&
                    titulo.isNotBlank() &&
                    autor.isNotBlank() &&
                    genero.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Añadir libro")
        }
    }
}


@Composable
fun Personas(
    state: MainState,
    seleccionado: Int?,
    seleccionar: (Int) -> Unit,
    borrar: () -> Unit
) {
    val personas = state.personas

    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row {
                Icon(
                    painter = painterResource(id = R.drawable.persona),
                    contentDescription = "persona"
                )

                Spacer(modifier = Modifier.width(10.dp))
                Text("Personas")
            }

            Button(
                onClick = borrar,
                enabled = seleccionado != null,
                colors = ButtonColors(
                    Color.Red,
                    Color.Black,
                    Color.Magenta,
                    Color.Gray
                )
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.papelera),
                    contentDescription = "papelera",
                    tint = Color.White
                )

                Spacer(modifier = Modifier.width(2.dp))
                Text("Borrar persona", color = Color.White)
            }
        }

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(personas) { persona ->
                TarjetaPersona(
                    persona.nombre,
                    persona.libros.size,
                    seleccionado = seleccionado == persona.id,
                    modifier = Modifier
                        .fillParentMaxWidth(1f / personas.size)
                        .clickable {
                            seleccionar(persona.id)
                        }
                )
            }
        }
    }
}


@Composable
fun TarjetaPersona(
    nombre: String,
    numLibros: Int,
    seleccionado: Boolean,
    modifier: Modifier
) {
    Card(
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp, 8.dp)
                .border(
                    width = 2.dp,
                    color = if (seleccionado) Color.Magenta else Color.Gray
                ),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = nombre[0].toString(),
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        color = Color.Cyan,
                        shape = CircleShape
                    )
                    .wrapContentSize(Alignment.Center),
                textAlign = TextAlign.Center,
                style = TextStyle(
                    color = Color.White,
                    fontWeight = FontWeight(1000),
                    fontSize = 20.sp
                )
            )

            Spacer(modifier = Modifier.height(16.dp))
            Text(nombre)
            Spacer(modifier = Modifier.height(16.dp))
            Text("$numLibros libros")
        }
    }
}


//============= PREVIEWS ==============

@Preview(showBackground = true)
@Composable
fun BibliotecaPantallaPreview() {
    val personas = CargarPersonasUseCases().cargarPersona()
    val libros = CargarLibrosUseCases().cargarLibros(2)

    val state = MainState(
        personas = personas,
        libros = libros,
        personaSeleccionada = 2,
        libroSeleccionado = 1,
        error = null
    )

    val viewModel = MainViewModelFactory().create(
        MainViewModel::class.java
    )

    ExamenEvalComposeTheme {
        BibliotecaPantalla(state, viewModel)
    }
}

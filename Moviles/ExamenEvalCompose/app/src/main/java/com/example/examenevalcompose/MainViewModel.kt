package com.example.examenevalcompose

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.examenevalcompose.domain.model.Libro
import com.example.examenevalcompose.domain.useCase.AddLibroUseCases
import com.example.examenevalcompose.domain.useCase.CambiarLeidoUseCases
import com.example.examenevalcompose.domain.useCase.CargarLibrosUseCases
import com.example.examenevalcompose.domain.useCase.CargarPersonasUseCases
import com.example.examenevalcompose.domain.useCase.DelLibroUseCases
import com.example.examenevalcompose.domain.useCase.DelPersonaUseCases

class MainViewModel(
    private val addLibro: AddLibroUseCases,
    private val cambiarLeido: CambiarLeidoUseCases,
    private val cargarLibros: CargarLibrosUseCases,
    private val cargarPersonas: CargarPersonasUseCases,
    private val delLibro: DelLibroUseCases,
    private val delPersona: DelPersonaUseCases
): ViewModel() {

    private val _state = MutableLiveData<MainState>(MainState(listOf(), listOf(), null, null, null))
    val state: LiveData<MainState> = _state

    init {
        handleCargarPersonas()
    }

    fun handleAddLibro(idPersona: Int, libro: Libro){
        addLibro.addLibro(idPersona, libro)
        handleCargarLibros(idPersona)
    }

    fun handleCambiarLeido(idPersona: Int, idLibro: Int) {
        cambiarLeido.cambiarLeido(idPersona, idLibro)
        handleCargarLibros(idPersona)
    }

    fun handleCargarLibros(idPersona: Int) {
        _state.value = _state.value?.copy(libros = cargarLibros.cargarLibros(idPersona))
        handleCargarPersonas()
    }

    fun handleCargarPersonas() {
        _state.value = _state.value?.copy(personas = cargarPersonas.cargarPersona())
    }

    fun hanldeDelLibro(idPersona: Int, idLibro: Int) {
        delLibro.delLibro(idPersona, idLibro)
        handleCargarLibros(idPersona)
    }

    fun handleDelPersona(idPersona: Int) {
        if (!delPersona.delPersona(idPersona)){
            _state.value = _state.value?.copy(error = "No se ha podido borrar la persona ya que tiene libros asociados")
        }
        handleCargarPersonas()
    }

    fun handleSeleccionLibro(idLibro: Int) {
        _state.value = _state.value?.copy(libroSeleccionado = idLibro)
    }

    fun handleSeleccionPersona(idPersona: Int) {
        _state.value = _state.value?.copy(personaSeleccionada = idPersona)
    }

    fun handleLimpiarError(){
        _state.value = _state.value?.copy(error = null)
    }
}

@Suppress("UNCHECKED_CAST")
class MainViewModelFactory : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            return MainViewModel(
                AddLibroUseCases(),
                CambiarLeidoUseCases(),
                CargarLibrosUseCases(),
                CargarPersonasUseCases(),
                DelLibroUseCases(),
                DelPersonaUseCases()
            ) as T
        }

        throw IllegalArgumentException("ViewModel desconocido")
    }
}
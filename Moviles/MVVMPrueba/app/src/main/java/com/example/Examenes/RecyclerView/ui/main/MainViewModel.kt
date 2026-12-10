package com.example.Examenes.RecyclerView.ui.main

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.Examenes.RecyclerView.domain.model.Alumno
import com.example.Examenes.RecyclerView.domain.useCases.DelAlumnoUseCase
import com.example.Examenes.RecyclerView.domain.useCases.ObtenerAlumnosUseCase

class MainViewModel(
    private val delAlumnoUseCase: DelAlumnoUseCase,
    private val obtenerAlumnosUseCase: ObtenerAlumnosUseCase,
): ViewModel() {
    private val _state = MutableLiveData<MainState>(MainState(listOf()))
    val state: LiveData<MainState> = _state

    fun handleObtenerAlumnos() {
        _state.value = _state.value?.copy(alumnos = obtenerAlumnosUseCase.obtenerAlumnos())
    }

    fun handleDel(a: Alumno){
        try {
            delAlumnoUseCase.delAlumno(a)
            _state.value = _state.value?.copy(alumnos = obtenerAlumnosUseCase.obtenerAlumnos())
        } catch (e: Exception) {
            _state.value = _state.value?.copy(error = e.message)
        }
    }

    fun handleLimpiarError() {
        _state.value = _state.value?.copy(error = null)
    }

}

class MainViewModelFactory(
    val delAlumnoUseCase: DelAlumnoUseCase,
    val obtenerAlumnosUseCase: ObtenerAlumnosUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)){
            @Suppress("UNCHECKED_CAST") return MainViewModel(
                delAlumnoUseCase,
                obtenerAlumnosUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

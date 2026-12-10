package com.example.Examenes.RecyclerView.ui.main

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.Examenes.RecyclerView.di.AppModule
import com.example.Examenes.RecyclerView.ui.Alumno.AlumnoAdapter
import com.example.mvvmprueba.R
import com.example.mvvmprueba.databinding.ExamenRecyclerviewBinding

class MainActivity: AppCompatActivity() {
    private val binding: ExamenRecyclerviewBinding by lazy { ExamenRecyclerviewBinding.inflate(layoutInflater) }

    private val viewModel: MainViewModel by viewModels { MainViewModelFactory(
        AppModule.delAlumnoUseCase,
        AppModule.obtenerAlumnosUseCase
    ) }

    private lateinit var adapter: AlumnoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        viewModel.handleObtenerAlumnos()

        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
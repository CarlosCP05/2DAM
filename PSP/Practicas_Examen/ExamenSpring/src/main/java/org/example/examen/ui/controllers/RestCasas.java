package org.example.examen.ui.controllers;

import jakarta.servlet.http.HttpSession;
import org.example.examen.data.CasaRepository;
import org.example.examen.data.modelo.CasaEntity;
import org.example.examen.domain.dto.CasaResponse;
import org.example.examen.domain.modelo.Casa;
import org.example.examen.domain.modelo.Direccion;
import org.example.examen.domain.modelo.Usuario;
import org.example.examen.domain.usecases.casas.CasaServicios;
import org.example.examen.ui.interceptor.RequiresAuth;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/houses")
@RequiresAuth
public class RestCasas {

    private final CasaRepository casaRepository;
    private final CasaServicios casaServicios;

    public RestCasas(CasaRepository casaRepository, CasaServicios casaServicios) {
        this.casaRepository = casaRepository;
        this.casaServicios = casaServicios;
    }


    @GetMapping
    public List<Casa> listCasas(HttpSession session) {
        return casaServicios.listaCasas();
    }


    @GetMapping("/{id}")
    public ResponseEntity<Object> casaId(@PathVariable long id, HttpSession session) {
        if (casaRepository.findById(id).isPresent()) {
            return  new ResponseEntity<>(casaServicios.CasaId(id), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/{id}/addres")
    public ResponseEntity<Object> casaIdAddress(@PathVariable long id, HttpSession session) {
        if (casaRepository.findById(id).isPresent()) {
            return  new ResponseEntity<>(casaServicios.CasaIdAddress(id), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

//    @GetMapping("/{id}/mio")
//    public List<Casa> listCasas(HttpSession session) {
//        return casaServicios.listaCasasId( Usuario) session.getAttribute("usuario").getId());
//    }

//
//    @PostMapping
//    @ResponseStatus(HttpStatus.CREATED)
//    public Casa newCasas(@RequestBody CasaPostDTO casa, HttpSession session) {
//        addCasaUseCase.newCasa(new Casa(0L, casa.nombre(), casa.descripcion(), casa.usuarioId(), casa.usuario(), casa.direccion());
//        return casaServicios.newCasa(new Casa(0L, casa.nombre(), casa.descripcion(), casa.usuarioId(), casa.usuario(), casa.direccion());
//    }
//
//    @PutMapping
//    public Casa updateCasas(@RequestBody Casa casa,@RequestParam int id, HttpSession session) {
//        return casaRepository.update(id,casa).get();
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<Void> deleteCasas(@RequestParam int id, HttpSession session) {
//
//        casaRepository.delete(id,1L);
//        return new  ResponseEntity<>(HttpStatus.NO_CONTENT);
//    }

}
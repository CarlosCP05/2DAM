package org.example.examen.ui.controllers;

import jakarta.servlet.http.HttpSession;
import org.example.examen.data.UserRepository;
import org.example.examen.domain.dto.UserResponse;
import org.example.examen.data.modelo.UserEntity;
import org.example.examen.domain.usecases.users.UserServicios;
import org.example.examen.ui.interceptor.RequiresAuth;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
@RequiresAuth
public class RestUsers {

    private final UserRepository userRepository;
    private final UserServicios userServicios;

    public RestUsers(UserRepository userRepository, UserServicios userServicios) {
        this.userRepository = userRepository;
        this.userServicios = userServicios;
    }


    @GetMapping
    public List<UserResponse> listUsers(HttpSession session) {
        return userServicios.listaUsers();
    }


    @GetMapping("/{id}")
    public ResponseEntity<Object> listUsers(@PathVariable long id, HttpSession session) {
        if (userServicios.UserId(id) != Optional.empty()) {
            return new ResponseEntity<>(userServicios.UserId(id), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@RequestParam long id, HttpSession session) {
        userRepository.deleteById(id);
        return new  ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
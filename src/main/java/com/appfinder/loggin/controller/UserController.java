package com.appfinder.loggin.controller;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.appfinder.loggin.models.UserModels;
import com.appfinder.loggin.services.UserServices;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserServices userService;


    // Obtener todos los usuarios
    @GetMapping
    public ArrayList<UserModels> getUsers() {
        return userService.getUsers();
    }


    // Obtener usuario por ID
    @GetMapping(path = "/{id}")
    public Optional<UserModels> getUserById(@PathVariable("id") Long id) {
        return userService.getById(id);
    }


    // Crear usuario
    @PostMapping
    public UserModels createUser(@RequestBody UserModels user) {
        return userService.createUser(user);
    }


    // Actualizar usuario
    @PutMapping(path = "/{id}")
    public UserModels updateUser(@RequestBody UserModels request,
        @PathVariable("id") Long id) {

        return userService.updateUser(request, id);
    }


    // Eliminar usuario
    @DeleteMapping(path = "/{id}")
    public String deleteUser(@PathVariable("id") Long id) {
        return userService.deleteUser(id);
    }

}

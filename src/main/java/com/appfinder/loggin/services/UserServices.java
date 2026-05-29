package com.appfinder.loggin.services;

import com.appfinder.loggin.models.UserModels;
import com.appfinder.loggin.repositories.IUserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class UserServices {

    @Autowired
    IUserRepository userRepository;

    public ArrayList<UserModels> getUsers() {
        return (ArrayList<UserModels>) userRepository.findAll();
    }

    public Optional<UserModels> getById(Long id) {
        return userRepository.findById(id);
    }

    public UserModels createUser(UserModels user) {
        return userRepository.save(user);
    }

    public UserModels updateUser(UserModels request, Long id) {
        UserModels user = userRepository.findById(id).get();
        user.setNombre(request.getNombre());
        user.setApellido(request.getApellido());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        return userRepository.save(user);
    }



    public String deleteUser(Long id) {
        try {
            userRepository.deleteById(id);
            return "Usuario eliminado correctamente";
        } catch (Exception e) {
            return "Error al eliminar el usuario: " + e.getMessage();
        }
       
    }

}
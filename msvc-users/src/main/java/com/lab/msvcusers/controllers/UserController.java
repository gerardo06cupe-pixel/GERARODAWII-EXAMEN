package com.lab.msvcusers.controllers;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.lab.msvcusers.models.User;

@RestController
public class UserController {

    @Value("${server.port}")
    private int port;

    @GetMapping("/users")
    public List<User> listarUsuarios() {
        List<User> lista = new ArrayList<>();
        lista.add(new User(1L, "12345678", "Juan", "Pérez", new Date(), port));
        lista.add(new User(2L, "87654321", "María", "López", new Date(), port));
        lista.add(new User(3L, "45678912", "Pedro", "Ramos", new Date(), port));
        return lista;
    }
    
}

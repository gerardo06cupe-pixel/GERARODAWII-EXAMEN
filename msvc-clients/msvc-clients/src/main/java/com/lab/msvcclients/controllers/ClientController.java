package com.lab.msvcclients.controllers;

import com.lab.msvcclients.clients.UserClientRest;
import com.lab.msvcclients.models.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class ClientController {

    private final UserClientRest userClient;

    public ClientController(UserClientRest userClient) {
        this.userClient = userClient;
    }

    @GetMapping("/clients/users")
    public List<User> listarUsuariosDesdeOtroServicio() {
        return userClient.listarUsuarios();
    }
}

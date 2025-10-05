package com.lab.msvcclients.clients;

import com.lab.msvcclients.models.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "msvc-users", url = "${msvc.users.urls[0]}")
public interface UserClientRest {
    @GetMapping("/users")
    List<User> listarUsuarios();
}

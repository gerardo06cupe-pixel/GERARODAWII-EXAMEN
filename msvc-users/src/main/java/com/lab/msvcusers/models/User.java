package com.lab.msvcusers.models;

import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private Long id;
    private String dni;
    private String nombres;
    private String apellidos;
    private Date nacimiento;
    private int port;
}

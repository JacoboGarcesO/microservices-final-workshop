package com.example.cuentas.Entidades;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document(collection = "cuentas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cuenta {
    @Id
    private String id;
    private String numeroCuenta;
    private String tipoCuenta;
    private Double saldo;
    private String cedula;
    private String nit;
    private String fechaCreacion;
}

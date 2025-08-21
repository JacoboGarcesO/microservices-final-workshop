package com.example.cuentas.Entidades;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "banco")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Banco {
    @Id
    private String id;
    private String nit;
    private String nombre;
    private String direccion;
}
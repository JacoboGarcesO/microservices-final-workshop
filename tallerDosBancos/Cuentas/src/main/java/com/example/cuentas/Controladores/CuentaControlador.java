package com.example.cuentas.Controladores;

import com.example.cuentas.Entidades.Cuenta;
import com.example.cuentas.servicios.CuentaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CuentaControlador {

    @Autowired
    private CuentaServicio cuentaServicio;

    @PostMapping("/cuenta")
    public ResponseEntity<String> guardarCuenta(@RequestBody Cuenta cuenta){
        String resultado = cuentaServicio.crearCuenta( cuenta );
        return ResponseEntity.ok(resultado);
    }
}

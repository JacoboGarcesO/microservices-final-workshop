package com.example.transacciones.Controladores;

import com.example.transacciones.Entidades.Transaccion;
import com.example.transacciones.Servicios.TransaccionServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TransaccionesControlador {

    @Autowired
    private TransaccionServicio transaccionServicio;

    @PostMapping("/transaccion")
    public ResponseEntity<String> realizarTransaccion(@RequestBody Transaccion transaccion) {

        String resultado = transaccionServicio.depositoEntreCuentas(transaccion);

        return ResponseEntity.ok(resultado);
    }
}

package com.example.cuentas.Controladores;

import com.example.cuentas.Entidades.Cuenta;
import com.example.cuentas.servicios.CuentaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CuentaControlador {

    @Autowired
    private CuentaServicio cuentaServicio;

    @PostMapping("/cuenta")
    public ResponseEntity<String> guardarCuenta(@RequestBody Cuenta cuenta){
        String resultado = cuentaServicio.crearCuenta( cuenta );
        return ResponseEntity.ok(resultado);
    }

    @GetMapping("/cuentas")
    public ResponseEntity<List<Cuenta>> obtenerCuentas(){
        List<Cuenta> cuentas = cuentaServicio.obtenerCuentas();
        return ResponseEntity.ok(cuentas);
    }

    @GetMapping("/cuenta/{numeroCuenta}")
    public ResponseEntity<Cuenta> obtenerCuentas(@RequestParam String numeroCuenta){
        Cuenta cuenta = cuentaServicio.obtenerCuentaPorNumero(numeroCuenta);
        return ResponseEntity.ok(cuenta);
    }

    @PutMapping("/cuenta")
    public ResponseEntity<String> actualizarCuenta(@RequestBody Cuenta cuenta) {
        String resultado = cuentaServicio.actualizarCuenta(cuenta);
        return ResponseEntity.ok(resultado);
    }

    @DeleteMapping("/cuenta")
    public ResponseEntity<String> eliminarCuenta(@RequestBody Cuenta cuenta) {
        String resultado = cuentaServicio.eliminarCuenta(cuenta);
        return ResponseEntity.ok(resultado);
    }

}

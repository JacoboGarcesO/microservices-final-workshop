package com.example.bancos.Controladores;

import com.example.bancos.Entidades.Banco;
import com.example.bancos.Servicios.BancoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BancoControler {

    @Autowired
    private BancoService bancoService;

     @PostMapping("/bancos")
     public ResponseEntity<String> crearBanco(@RequestBody Banco banco) {
         String resultado = bancoService.guardarBanco(banco);
        return ResponseEntity.status(HttpStatus.CREATED).body(resultado);
    }
    @PutMapping("/bancos")
    public ResponseEntity<String> actualizarBanco(@RequestBody Banco banco) {
        String resultado = bancoService.actualizarBanco(banco);
        return ResponseEntity.ok(resultado);
    }
    @GetMapping("/bancos")
    public ResponseEntity<List<Banco>> obtenerBancos() {
        List<Banco> bancos = bancoService.obtenerTodosBancos();
        return ResponseEntity.ok(bancos);
    }
    @GetMapping("/bancos/{nit}")
    public ResponseEntity<Banco> obtenerBancoPorNit(@PathVariable("nit") String nit) {
         System.out.println("-------> nit: "+nit);
         Banco banco = bancoService.obtenerBancoPorNit(nit);
         return ResponseEntity.ok(banco);
     }

    @GetMapping("/test")
    public ResponseEntity<String> testConRequestParam(@RequestParam String id) {
        return ResponseEntity.ok("Recibí el id como request param: " + id);
    }

}

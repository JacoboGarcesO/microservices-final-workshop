package com.example.cuentas.Controladores;

import com.example.cuentas.Entidades.Usuario;
import com.example.cuentas.servicios.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UsuarioControlador {

    @Autowired
    private UsuarioServicio usuarioServicio;

    @PostMapping("/usuario")
    public ResponseEntity<String> crearUsuario(@RequestBody Usuario usuario){
        String resultado = usuarioServicio.crearUsuario(usuario);
        return ResponseEntity.ok(resultado);
    }

    @PutMapping("/usuario")
    public ResponseEntity<String> actualizarUsuario(@RequestBody Usuario usuario){
        String resultado = usuarioServicio.actualizarUsuario(usuario);
        return ResponseEntity.ok(resultado);
    }

    @GetMapping("/usuario")
    public ResponseEntity<List<Usuario>> obtenerTodosUsuarios(){
        List<Usuario> usuarios = usuarioServicio.ontenerTodosUsuarios();
        return ResponseEntity.ok(usuarios);
    }


}

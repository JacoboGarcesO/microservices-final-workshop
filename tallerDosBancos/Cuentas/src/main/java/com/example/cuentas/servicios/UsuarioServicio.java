package com.example.cuentas.servicios;

import com.example.cuentas.Entidades.Usuario;
import com.example.cuentas.Repositorios.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioServicio {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    public String crearUsuario(Usuario usuario){
        String resultado = "Usuario ya existe";
        if (usuarioRepositorio.findByCedula(usuario.getCedula()) == null){
            usuarioRepositorio.save(usuario);
            resultado = "Usuario creado exitosamente";
        }
        return  resultado;
    }

    public String actualizarUsuario(Usuario usuario){
        String resultado = "Usuario no existe";
        Usuario usuarioBd = usuarioRepositorio.findByCedula(usuario.getCedula());
        if (usuarioBd != null){
            usuarioBd.setPrimerNombre(usuario.getPrimerNombre());
            usuarioBd.setSegundoNombre(usuario.getSegundoNombre());
            usuarioBd.setPrimerApellido(usuario.getPrimerApellido());
            usuarioBd.setSegundoApellido(usuario.getSegundoApellido());
            usuarioBd.setEdad(usuario.getEdad());
            usuarioRepositorio.save(usuarioBd);
            resultado = "Usuario actualizado exitosamente";
        }
        return  resultado;
    }

    public List<Usuario> ontenerTodosUsuarios(){
        return usuarioRepositorio.findAll();
    }

    public Usuario obtenerUsuarioPorCedula(String cedula){
        return usuarioRepositorio.findByCedula(cedula);
    }

}

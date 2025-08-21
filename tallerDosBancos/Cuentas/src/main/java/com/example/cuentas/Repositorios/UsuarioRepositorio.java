package com.example.cuentas.Repositorios;

import com.example.cuentas.Entidades.Usuario;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepositorio extends MongoRepository<Usuario, String> {
    Usuario findByCedula(String cedula);
}

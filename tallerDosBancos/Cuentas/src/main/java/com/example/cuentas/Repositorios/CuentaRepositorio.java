package com.example.cuentas.Repositorios;

import com.example.cuentas.Entidades.Cuenta;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CuentaRepositorio extends MongoRepository<Cuenta, String> {

}

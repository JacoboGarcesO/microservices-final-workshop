package com.example.cuentas.Repositorios;

import com.example.cuentas.Entidades.Cuenta;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CuentaRepositorio extends MongoRepository<Cuenta, String> {
    Cuenta findByCedulaAndTipoCuentaAndNit(String cedula, String tipoCuenta, String nit);
    Cuenta findByNumeroCuenta(String numeroCuenta);
}

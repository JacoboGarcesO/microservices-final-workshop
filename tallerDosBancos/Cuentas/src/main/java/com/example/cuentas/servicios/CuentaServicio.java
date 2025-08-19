package com.example.cuentas.servicios;

import com.example.cuentas.Entidades.Banco;
import com.example.cuentas.Entidades.Cuenta;
import com.example.cuentas.Repositorios.CuentaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
public class CuentaServicio {

    @Autowired
    private CuentaRepositorio cuentaRepositorio;
    @Autowired
    private RestTemplate restTemplate;

    public String crearCuenta(Cuenta cuenta){

        String respuesta = "Cuenta no creada";
        Boolean existeBanco = existeBanco();
        cuentaRepositorio.save(cuenta);
        return respuesta;
    }

    public Boolean existeBanco(){
        Boolean existBanco = false;
        String url = "http://localhost:8080/bancos";
        ResponseEntity<Banco> response = restTemplate.getForEntity(url, Banco.class);
        System.out.println(response.getBody());
        return existBanco;
    }




}

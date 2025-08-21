package com.example.cuentas.servicios;

import com.example.cuentas.Entidades.Banco;
import com.example.cuentas.Entidades.Cuenta;
import com.example.cuentas.Entidades.Usuario;
import com.example.cuentas.Repositorios.CuentaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;


@Service
public class CuentaServicio {

    @Autowired
    private CuentaRepositorio cuentaRepositorio;
    @Autowired
    private UsuarioServicio usuarioServicio;
    @Autowired
    private RestTemplate restTemplate;

    public String crearCuenta(Cuenta cuenta){
        String respuesta = "Cuenta no creada, el banco o el usuario no existe";
        Boolean existeBanco = existeBanco(cuenta.getNit());
        Boolean existeUsuario = existeUsuario(cuenta.getCedula());
        if(existeBanco && existeUsuario){
            cuentaRepositorio.save(cuenta);
            respuesta = "Cuenta creada correctamente";
        }
        return respuesta;
    }

    public String actualizarCuenta(Cuenta cuenta){
        String respuesta = "Cuenta no actualizada, el banco o el usuario no existe";
        Boolean existeBanco = existeBanco(cuenta.getNit());
        Boolean existeUsuario = existeUsuario(cuenta.getCedula());
        if(existeBanco && existeUsuario){
            Cuenta cuentaBd = cuentaRepositorio.findByCedulaAndTipoCuentaAndNit(cuenta.getCedula(), cuenta.getTipoCuenta(), cuenta.getNit());
            if(cuentaBd != null){
                cuentaBd.setSaldo(cuenta.getSaldo());
                cuentaRepositorio.save(cuentaBd);
                respuesta = "Cuenta actualizada correctamente";
            }
        }
        return respuesta;
    }

    public List<Cuenta> obtenerCuentas(){
        return cuentaRepositorio.findAll();
    }

    public Cuenta obtenerCuentaPorNumero(String numeroCuenta){
        return cuentaRepositorio.findByNumeroCuenta(numeroCuenta);
    }

    public String eliminarCuenta(Cuenta cuenta){
        String respuesta = "Cuenta no eliminada, el banco o el usuario no existe";
        Boolean existeBanco = existeBanco(cuenta.getNit());
        Boolean existeUsuario = existeUsuario(cuenta.getCedula());
        if(existeBanco && existeUsuario){
            Cuenta cuentaBd = cuentaRepositorio.findByCedulaAndTipoCuentaAndNit(cuenta.getCedula(), cuenta.getTipoCuenta(), cuenta.getNit());
            if(cuentaBd != null){
                cuentaRepositorio.delete(cuentaBd);
                respuesta = "Cuenta eliminada correctamente";
            }
        }
        return respuesta;
    }


    public Boolean existeBanco(String nitBanco){
        Boolean existBanco = false;
        String url = "http://localhost:8084/bancos/"+nitBanco;
        ResponseEntity<Banco> response = restTemplate.getForEntity(url, Banco.class);
        if(response.getBody() != null){
            existBanco = true;
        }
        return existBanco;
    }

    public Boolean existeUsuario(String cedulaUsuario){
        Boolean existUsuario = false;
        Usuario usuarioBd = usuarioServicio.obtenerUsuarioPorCedula(cedulaUsuario);
        if( usuarioBd != null){
            existUsuario = true;
        }
        return existUsuario;
    }




}

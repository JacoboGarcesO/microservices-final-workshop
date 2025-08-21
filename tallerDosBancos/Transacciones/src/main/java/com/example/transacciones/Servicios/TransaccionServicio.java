package com.example.transacciones.Servicios;

import com.example.transacciones.Entidades.Cuenta;
import com.example.transacciones.Entidades.Transaccion;
import com.example.transacciones.Repositorios.TransaccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TransaccionServicio {

    @Autowired
    private TransaccionRepository transaccionRepository;
    @Autowired
    private RestTemplate restTemplate;

    private String urlCuenta = "http://localhost:8084/cuenta/";

    public String depositoEntreCuentas(Transaccion transaccion){
        String respuesta = "Transaccion realizada con exito";

        if(transaccion.getNitBancoUno().equals(transaccion.getNitBancoDos())){
            Cuenta cuentaRetiro = obtieneCuenta(transaccion.getNumeroCuentaUno());
            Cuenta cuentaDeposito = obtieneCuenta(transaccion.getNumeroCuentaDos());

            if(cuentaRetiro.getSaldo() < transaccion.getMonto()){
                respuesta = "Saldo negativo";
            }else{
                cuentaRetiro.setSaldo(cuentaRetiro.getSaldo() - transaccion.getMonto());
                cuentaDeposito.setSaldo(cuentaDeposito.getSaldo() + transaccion.getMonto());
                actualizarSaldoCuenta(cuentaRetiro);
                actualizarSaldoCuenta(cuentaDeposito);
                respuesta = "Transaccion realizada con exito";
            }
        }
        return respuesta;
    }

    public Cuenta obtieneCuenta(String numeroCuenta){
        String url = urlCuenta+numeroCuenta;
        ResponseEntity<Cuenta> response = restTemplate.getForEntity(url, Cuenta.class);
        Cuenta cuenta = response.getBody();
        return cuenta;
    }

    public void actualizarSaldoCuenta(Cuenta cuenta){
        String urlRetiro = urlCuenta+ cuenta.getNumeroCuenta();
        restTemplate.put(urlRetiro, cuenta);
    }

}

package com.example.transacciones.Entidades;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "cuentas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaccion {

    private String id;
    private String nitBancoUno;
    private String nitBancoDos;
    private String tipoTransaccion;
    private String numeroCuentaUno;
    private String numeroCuentaDos;
    private Double monto;
}

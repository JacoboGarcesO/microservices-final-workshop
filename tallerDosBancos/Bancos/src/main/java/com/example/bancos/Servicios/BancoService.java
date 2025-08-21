package com.example.bancos.Servicios;

import com.example.bancos.Entidades.Banco;
import com.example.bancos.Repositorios.BancoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BancoService {

    @Autowired
    private BancoRepository bancoRepository;

    public String guardarBanco(Banco banco) {
        String resultado = "El banco con nit: " + banco.getNit()+ " ya existe";
        Banco existeBanco = bancoRepository.findByNit(banco.getNit());
        if (existeBanco == null) {
            bancoRepository.save(banco);
            resultado = "Banco guardado correctamente";
        }
        return resultado;
    }

    public List<Banco> obtenerTodosBancos() {
        return bancoRepository.findAll();
    }

    public String actualizarBanco(Banco banco) {
        String resultado = "No se encontro el banco con el nit: " + banco.getNit();
        Banco existeBanco = bancoRepository.findByNit(banco.getNit());
        if (existeBanco != null) {
            existeBanco.setNombre(banco.getNombre());
            existeBanco.setDireccion(banco.getDireccion());
            bancoRepository.save(existeBanco);
            resultado = "Banco actualizado correctamente";
        }
        return resultado;
    }

    public Banco obtenerBancoPorNit(String nit) {
        Banco banco = bancoRepository.findByNit(nit);
        return banco;
    }
}

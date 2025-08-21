package com.example.bancos.Repositorios;

import com.example.bancos.Entidades.Banco;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BancoRepository extends MongoRepository<Banco, String> {
    Banco findByNit(String nit);
}

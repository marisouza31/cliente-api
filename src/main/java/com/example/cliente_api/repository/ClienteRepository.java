package com.example.cliente_api.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.cliente_api.model.Cliente;

public interface ClienteRepository extends MongoRepository<Cliente, String> {
}

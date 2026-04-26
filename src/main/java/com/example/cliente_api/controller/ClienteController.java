package com.example.cliente_api.controller;

import com.example.cliente_api.model.Cliente;
import com.example.cliente_api.repository.ClienteRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteRepository repository;

    public ClienteController(ClienteRepository repository){
        this.repository = repository;
    }

    @PostMapping
    public Cliente criar(@RequestBody Cliente cliente){
        return repository.save(cliente);
    }

    @GetMapping
    public List<Cliente> listar(){
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Cliente buscar(@PathVariable String id){
        return repository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Cliente atualizar(@PathVariable String id, @RequestBody Cliente cliente){
        cliente.setId(id);
        return  repository.save(cliente);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable String id){
        repository.deleteById(id);
    }
}

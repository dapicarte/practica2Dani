package com.practica2.practica2Dani.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practica2.practica2Dani.model.Cliente;
import com.practica2.practica2Dani.service.ClienteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/v1/clientes")
public class ClienteController {
    @Autowired
    private ClienteService clienteServ;

    @GetMapping
    public ResponseEntity<?> getCliente(){
        List<Cliente> lista = clienteServ.readAll();
        if(lista.isEmpty()){
            return ResponseEntity
            .status(404)
            .body("No hay clientes ingresados");
        }
        return ResponseEntity.ok(lista);
    }

    @PostMapping
    public ResponseEntity<?> postClientes(@Valid @RequestBody Cliente cliente){
        Cliente c = clienteServ.create(cliente);
        if(c!=null){
            return ResponseEntity.status(HttpStatus.CREATED).body("Cliente creado");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No se ha creado el cliente");
    }  

    @DeleteMapping("eliminar/{nombre}")
    public String deleteCliente(@PathVariable String nombre){
        return clienteServ.delete(nombre);
    }
}

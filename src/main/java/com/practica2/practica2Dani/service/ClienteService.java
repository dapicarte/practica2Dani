package com.practica2.practica2Dani.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practica2.practica2Dani.model.Cliente;
import com.practica2.practica2Dani.repository.ClienteRepository;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository clienteRepo;

    public Cliente create(Cliente cliente){
        return clienteRepo.agregar(cliente);
    }

    public List<Cliente> readAll(){
        return clienteRepo.leerTodo();
    }

    public String delete(String nombre){
        if(clienteRepo.eliminar(nombre)){
            return "Cliente eliminado";
        }
        return "No se puede eliminar";
    }
}

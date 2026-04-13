package com.practica2.practica2Dani.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.practica2.practica2Dani.model.Cliente;

@Repository
public class ClienteRepository {
    private List<Cliente> listaClientes = new ArrayList<>();
    
    public Cliente agregar(Cliente cliente){
        listaClientes.add(cliente);
        return cliente;
    }

    public List<Cliente> leerTodo(){
        return listaClientes;
    }

    public boolean eliminar(String nombre){
        return listaClientes.removeIf(b->b.getNombre().equals(nombre));
    }
}

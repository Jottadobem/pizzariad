package com.itb.inf2dm.pizzariad.controller;

import com.itb.inf2dm.pizzariad.model.entity.Categoria;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;


import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/categoria")
public class CategoriaController {

    List<Categoria> categorias = new ArrayList<Categoria>();

    @GetMapping
    public List<Categoria> findAll(){

        Categoria c1 = new Categoria();
        c1.setNome("Salgada");
        c1.setDescricao("Pizzas salgadas");


        Categoria c2 = new Categoria();
        c2.setNome("Doce");
        c2.setDescricao("Pizzas doces");

        // Listar

        categorias.add(c1);
        categorias.add(c2);
        return categorias;

    }

}

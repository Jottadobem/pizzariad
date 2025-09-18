package com.itb.inf2dm.pizzariad.controller;

import com.itb.inf2dm.pizzariad.model.entity.Produto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;


import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/produto")
public class ProdutoController {

    List<Produto> produtos = new ArrayList<Produto>();

    @GetMapping
    public List<Produto> findAll() {

        Produto p1 = new Produto();
        p1.setNome("Pizza de Calabresa");
        p1.setDescricao("Pizza de Calabresa com bastante cebola");
        p1.setValorVenda(49.90);

        // Crie mais um produto e adicione à Lista de Produtos

        Produto p2 = new Produto();
        p2.setNome("Pizza de Mussarela");
        p2.setDescricao("Pizza de Mussarela com massa grossa e bem recheada");
        p2.setValorVenda(49.90);

        // Adicionando o produto à lista

        produtos.add(p1);
        produtos.add(p2);
        return produtos;

    }

}

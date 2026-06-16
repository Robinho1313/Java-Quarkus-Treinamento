package com.rob.resource;

import com.rob.resource.produto.Produto;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/")
public class GreetingResource {

    private String nome;
    private String cpf;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {

        Produto produto1 = new Produto("Notebook", 3500.00);
        Produto produto2 = new Produto("Smartphone", 1500.00);

        produto1.exebirProduto();
        System.out.println();
        produto2.exebirProduto();

        this.exibirDados("Robson Borges", "99425300100");

        return "Hello, " + this.nome + "! Seu CPF é: " + this.cpf;
    }

    public void exibirDados(String nome, String cpf) {
        setNome(nome);
        setCpf(cpf);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}

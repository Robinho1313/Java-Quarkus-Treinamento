package com.rob.resource.produto;

public class Main {

    public static void main(String[] args) {
        Produto produto1 = new Produto("Notebook", 3500.00);
        Produto produto2 = new Produto("Smartphone", 1500.00);

        produto1.exebirProduto();
        System.out.println();
        produto2.exebirProduto();
    }
}

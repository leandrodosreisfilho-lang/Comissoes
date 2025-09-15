package br.senai.sp.jandira.ds1t.comissoes.model;

import java.util.Scanner;

public class Vendedor {

    String nomeVendedor;
    double totalVendas;
    double percentualComissoes;
    double valorComissao;

    public void coletarDados(){
        Scanner leitor = new Scanner(System.in);

        //obtendo os dados dos vendedores

        System.out.println("** CALCULADORA DE COMISSOES **");
        System.out.println("-----------------");

        //obtendo nome do vendedor
        System.out.print("Nome do vendedor: ");
        nomeVendedor = leitor.nextLine();

        //obtendo total de vendas
        System.out.print("total de vendas do(a) " + nomeVendedor + ":");
        totalVendas = leitor.nextDouble();

        calcularComissao();
        exibirDados();
    }

    public void calcularComissao(){
        if (totalVendas < 20000){
            percentualComissoes = 5;
        } else {
            percentualComissoes = 10;
        }
        valorComissao = totalVendas * percentualComissoes / 100;

    }

    public void exibirDados(){
        System.out.println("----------------");
        System.out.println("NOME DO VENDEDOR " + nomeVendedor);
        System.out.println("TOTAL DE VENDAS " + totalVendas);
        System.out.println("PERCENTUAL DE COMISSÃO " + percentualComissoes + "%");
        System.out.println("VALOR DA COMISSÃO: R$" + valorComissao);
    }
}

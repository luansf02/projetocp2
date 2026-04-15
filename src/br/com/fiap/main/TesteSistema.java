package br.com.fiap.main;

import br.com.fiap.entites.Cliente;
import br.com.fiap.entites.Endereco;
import br.com.fiap.entites.Produto;

import javax.swing.*;

public class TesteSistema {
    //String
    static String texto(String j){
        return JOptionPane.showInputDialog(j);
    }

    //int
    static int inteiro(String j){
        return Integer.parseInt(JOptionPane.showInputDialog(j));
    }

    //double
    static double real(String j){
        return Double.parseDouble(JOptionPane.showInputDialog(j));
    }


    //psvm
    public static void main(String[] args) {
        //instanciar objetos
        //(String nome, String cpf, int idade, double altura)
        Cliente objCliente = new Cliente(
           texto("Informações do cliente"),
           texto("CPF"),
           inteiro("Idade"),
           real ("Altura")
        );

        //(String logradouro, int numero, String complemento, String cep, String bairro, String cidade, String estado)
        Endereco objEndcliente = new Endereco(
           texto("Endereço do cliente"),
           inteiro("Número"),
           texto("Complemento"),
           texto("CEP"),
           texto("Bairro"),
           texto("Cidade"),
           texto("Estado")
        );


        //IMPORTANTE
        objCliente.setEndereco(objEndcliente);


        //(int codigo, String tipo, String marca, double preco)
        Produto objProduto = new Produto(
           inteiro("Código"),
           texto("Tipo"),
           texto("Marca"),
           real("Preço")
        );

        //saidas sout
        System.out.println(
                objCliente + "" + objProduto
        );

    }
}

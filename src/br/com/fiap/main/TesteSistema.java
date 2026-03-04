package br.com.fiap.main;

import br.com.fiap.entities.Cliente;
import br.com.fiap.entities.Produto;

import javax.swing.*;

public class TesteSistema {

    static int lerinteiro(String i) {
        return Integer.parseInt(JOptionPane.showInputDialog(i));
    }

    static double lerDouble(String d) {
        return Double.parseDouble(JOptionPane.showInputDialog(d));
    }

    static String lerString(String s){
        return JOptionPane.showInputDialog(s);
    }

    public static void main(String[] args) {
        Cliente cliente = new Cliente();
        Produto produto = new Produto();

        //Entradas do Cliente
        cliente.setNome(lerString("Informe o nome do cliente: "));
        cliente.setAltura(lerDouble("Informe a altura: "));
        cliente.setIdade(lerinteiro("Informe a idade: "));
        cliente.setCpf(lerString("Informe o CPF: "));
        cliente.exibirDadosCliente();

        produto.setCodigo(lerinteiro("Informe o codigo do produto: "));
        produto.setMarca(lerString("Informe a marca do produto: "));
        produto.setPreco(lerDouble("Informe o valor do produto: "));
        produto.setTipo(lerString("Informe o tipo do produto: "));

        produto.retornarDadosProduto();
    }
}

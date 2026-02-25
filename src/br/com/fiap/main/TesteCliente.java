package br.com.fiap.main;

import br.com.fiap.entities.Cliente;

import javax.swing.*;

public class TesteCliente {
    public static void main(String[] args) {
        Cliente cliente = new Cliente();
        cliente.setNome(JOptionPane.showInputDialog("Informe o nome do cliente: "));
        cliente.setAltura(Double.parseDouble(JOptionPane.showInputDialog("Informe a altura: ")));
        cliente.setIdade(Integer.parseInt(JOptionPane.showInputDialog("Informe a idade: ")));
        cliente.setCpf(JOptionPane.showInputDialog("Informe o CPF: "));
        cliente.exibirDadosCliente();
    }
}

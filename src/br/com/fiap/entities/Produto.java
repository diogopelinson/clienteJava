package br.com.fiap.entities;

public class Produto {
    private int codigo;
    private String tipo;
    private String marca;
    private double preco;

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void retornarDadosProduto(){
        System.out.println("Codigo_" + getCodigo());
        System.out.println("Tipo: " + getTipo());
        System.out.println("Marca: " + getMarca());
        System.out.println("Preco: " + getPreco());
    }

    @Override
    public String toString() {
        return "Produtos{" +
                "codigo=" + this.codigo +
                ", tipo='" + this.tipo + '\'' +
                ", marca='" + this.marca + '\'' +
                ", preco=" + this.preco +
                '}';
    }
}

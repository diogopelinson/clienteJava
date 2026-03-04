package br.com.fiap.entities;

public class Cliente {
    private String nome;
    private String cpf;
    private int idade;
    private double altura;
    private Endereco endereco;

    //Getter Setter - Nome
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getNome() {
        return nome;
    }

    //Getter Setter - CPF
    public void setCpf(String cpf){
        this.cpf = cpf;
    }
    public String getCpf(){
        return cpf;
    }

    //Getter Setter - Idade
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public int getIdade() {
        return idade;
    }

    //Getter Setter - Altura
    public void setAltura(double altura) {
        this.altura = altura;
    }
    public double getAltura() {
        return altura;
    }

    //Metodo
    public void exibirDadosCliente(){
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf() );
        System.out.println("Idade: " + getIdade());
        System.out.println("Altura: " + getAltura());
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                ", idade=" + idade +
                ", altura=" + altura +
                '}';
    }
}

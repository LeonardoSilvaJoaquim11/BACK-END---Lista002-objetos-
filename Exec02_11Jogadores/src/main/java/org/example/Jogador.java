package org.example;

public class Jogador {
    //Atributos
    private String nome;
    private String sobrenome;
    private String clube;
    private String posicao;
    private Short idade;


    //construtor
    Jogador(String nome, String sobrenome, String clube, String posicao, Short idade) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.clube = clube;
        this.posicao = posicao;
        this.idade = idade;
    }

    //getters
    public String getNome() {
        return this.nome;
    }

    //setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    //tem q fzr os outros setters e getters, botao direito ajuda (generate


    public String getSobrenome() {
        return sobrenome;
    }

    public String getClube() {
        return clube;
    }

    public String getPosicao() {
        return posicao;
    }

    public Short getIdade() {
        return idade;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public void setClube(String clube) {
        this.clube = clube;
    }

    public void setPosicao(String posicao) {
        this.posicao = posicao;
    }

    public void setIdade(Short idade) {
        if (idade >= 16) {
            this.idade = idade;
        }
    }


    //Método
    void exibeJogador(){
        System.out.println(
                this.nome + " " + this.sobrenome + " é um futebolista brasileiro de " + this.idade + " anos que atua como " + this.posicao + " no " + this.clube +"."
        );
    }
}

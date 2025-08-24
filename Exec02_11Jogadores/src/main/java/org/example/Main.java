package org.example;

import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String[] nomes = {"Will", "Alexandre", "juninho", "aloisio", "felipao", "armandinho"};
        String[] sobrenomes = {"Wilson", "Alexander", "david", "abraham", "mahrez", "arnold"};
        String[] clubes = {"Watford", "Arsenal", "brusque", "CSA", "paysandu"};
        String[] posicoes = {"goleiro", "lateral", "lateral", "zagueiro", "zagueiro", "volante", "volante", "meia", "atacante", "atacante", "atacante"};

        Random random = new Random();

        Jogador[] jogadores = new Jogador[posicoes.length];

        Integer indiceClube = random.nextInt(clubes.length);

        for (int i = 0; i < jogadores.length; i++) {
            Integer indiceNome = random.nextInt(nomes.length);
            Integer indiceSobrenome = random.nextInt(sobrenomes.length);
            String nome = nomes[indiceNome];
            String sobrenome = sobrenomes[indiceSobrenome];
            String clube = clubes[indiceClube];
            String posicao = posicoes[i];
            Short idade = (short) (random.nextInt(16, 55));

            jogadores[i] = new Jogador(nome, sobrenome, clube, posicao, idade);
        }

        System.out.println("=== Escalação Gerada ===");
        for (Jogador jogador : jogadores) {
            jogador.exibeJogador();

        }


    }
}

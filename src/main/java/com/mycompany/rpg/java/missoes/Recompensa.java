
package com.mycompany.rpg.java.missoes;

import com.mycompany.rpg.java.entidades.personagens.Personagem;

import java.util.Random;

public class Recompensa {

    private final Random random = new Random();

    // Recompensa de uma batalha livre
    public void darRecompensa(Personagem jogador) {

        int moedasGanhas = random.nextInt(50) + 50;

        System.out.println("\nRECOMPENSA DA VITÓRIA:");

        entregarMoedas(jogador, moedasGanhas);
    }

    // Recompensa pela conclusão de uma missão
    public void darRecompensaMissao(
            String nomeMissao, Personagem jogador) {

        // Entre 100 e 199 moedas
        int moedasGanhas = random.nextInt(100) + 100;

        System.out.println(
                "\nRECOMPENSA DA MISSÃO \""
                + nomeMissao + "\":");

        entregarMoedas(jogador, moedasGanhas);
    }

    // Entrega as moedas ao personagem
    private void entregarMoedas(
            Personagem jogador, int quantidade) {

        jogador.adicionarMoedas(quantidade);

        System.out.println(
                "+ " + quantidade + " moedas!");

        System.out.println(
                "Total de moedas: " + jogador.getMoedas());
    }
}

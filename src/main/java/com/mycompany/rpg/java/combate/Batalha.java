
package com.mycompany.rpg.java.combate;

import com.mycompany.rpg.java.entidades.personagens.Personagem;
import com.mycompany.rpg.java.entidades.inimigos.Inimigo;
import com.mycompany.rpg.java.missoes.Recompensa;

import java.util.List;
import java.util.Scanner;

public class Batalha {

    private final Turno turnoController;
    private final Recompensa recompensaController;

    public Batalha(Scanner scanner) {

        turnoController = new Turno(scanner);
        recompensaController = new Recompensa();
    }

    // Batalha livre contra um único inimigo
    public boolean iniciarBatalha(
            Personagem jogador, Inimigo inimigo) {

        return iniciarBatalha(
                jogador, List.of(inimigo), true);
    }

    // Batalha livre contra múltiplos inimigos
    public boolean iniciarBatalha(
            Personagem jogador, List<Inimigo> inimigos) {

        return iniciarBatalha(jogador, inimigos, true);
    }

    // Batalha com controle da entrega de recompensa
    public boolean iniciarBatalha(
            Personagem jogador,
            List<Inimigo> inimigos,
            boolean concederRecompensa) {

        List<Inimigo> participantes =
                List.copyOf(inimigos);

        // Validação dos participantes
        if (jogador.getVida() <= 0
                || participantes.isEmpty()
                || participantes.stream()
                        .anyMatch(i -> i.getVida() <= 0)
                || participantes.stream()
                        .distinct().count()
                        != participantes.size()) {

            throw new IllegalArgumentException(
                    "Participantes inválidos para a batalha.");
        }

        int numeroTurno = 1;

        while (jogador.getVida() > 0
                && existemVivos(participantes)) {

            System.out.println(
                    "\n==================================");

            System.out.println(
                    "TURNO " + numeroTurno++);

            System.out.println(
                    "==================================");

            exibirStatus(jogador, participantes);

            // Turno do jogador
            boolean executouAcao =
                    turnoController.executarTurnoJogador(
                            jogador, participantes);

            if (!executouAcao) {

                System.out.println(
                        "Batalha interrompida.");

                return false;
            }

            // Verifica se todos os inimigos foram derrotados
            if (!existemVivos(participantes)) {
                break;
            }

            // Turno dos inimigos
            System.out.println("\n--- Vez dos inimigos ---");

            for (Inimigo inimigo : participantes) {

                if (jogador.getVida() <= 0) {
                    break;
                }

                if (inimigo.getVida() > 0) {

                    turnoController.executarTurnoInimigo(
                            inimigo, jogador);
                }
            }
        }

        // Vitória
        if (jogador.getVida() > 0) {

            System.out.println("\nVitória!");

            if (concederRecompensa) {

                recompensaController.darRecompensa(jogador);
            }

            return true;
        }

        // Derrota
        System.out.println("\nDerrota! Game Over.");

        return false;
    }

    // Exibe o estado dos participantes
    private void exibirStatus(
            Personagem jogador, List<Inimigo> inimigos) {

        System.out.println(
                jogador.getNome() + ": "
                + jogador.getVida() + "/"
                + jogador.getVidaMaxima() + " HP");

        System.out.println("\nInimigos:");

        for (Inimigo inimigo : inimigos) {

            System.out.println(
                    inimigo.getNome() + ": "
                    + inimigo.getVida() + " HP");
        }
    }

    // Verifica se ainda existem inimigos vivos
    private boolean existemVivos(List<Inimigo> inimigos) {

        return inimigos.stream()
                .anyMatch(i -> i.getVida() > 0);
    }
}

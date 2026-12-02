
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

    // ==================================================
    // BATALHA CONTRA UM INIMIGO
    // ==================================================

    public boolean iniciarBatalha(
            Personagem jogador, Inimigo inimigo) {

        return iniciarBatalha(
                jogador, List.of(inimigo), true);
    }

    // ==================================================
    // BATALHA CONTRA MÚLTIPLOS INIMIGOS
    // ==================================================

    public boolean iniciarBatalha(
            Personagem jogador, List<Inimigo> inimigos) {

        return iniciarBatalha(
                jogador, inimigos, true);
    }

    // ==================================================
    // BATALHA COM CONTROLE DE RECOMPENSA
    // ==================================================

    public boolean iniciarBatalha(
            Personagem jogador,
            List<Inimigo> inimigos,
            boolean concederRecompensa) {

        List<Inimigo> participantes =
                List.copyOf(inimigos);

        validarParticipantes(jogador, participantes);

        int numeroTurno = 1;

        while (jogador.estaVivo()
                && existemVivos(participantes)) {

            System.out.println(
                    "\n==================================");

            System.out.println(
                    "           TURNO " + numeroTurno++);

            System.out.println(
                    "==================================");

            exibirStatus(jogador, participantes);

            // ==========================================
            // TURNO DO JOGADOR
            // ==========================================

            boolean executouAcao =
                    turnoController.executarTurnoJogador(
                            jogador, participantes);

            if (!executouAcao) {

                System.out.println(
                        "Batalha interrompida.");

                return false;
            }

            // Se todos foram derrotados, termina a batalha
            if (!existemVivos(participantes)) {

                break;
            }

            // ==========================================
            // TURNO DOS INIMIGOS
            // ==========================================

            System.out.println(
                    "\n--- Vez dos inimigos ---");

            for (Inimigo inimigo : participantes) {

                if (!jogador.estaVivo()) {

                    break;
                }

                if (inimigo.estaVivo()) {

                    turnoController.executarTurnoInimigo(
                            inimigo,
                            jogador,
                            participantes);
                }
            }
        }

        // ==============================================
        // VITÓRIA
        // ==============================================

        if (jogador.estaVivo()) {

            System.out.println("\nVitória!");

            System.out.println(
                    "Vida restante: "
                    + jogador.getVida()
                    + "/" + jogador.getVidaMaxima());

            System.out.println(
                    "Mana restante: "
                    + jogador.getMana()
                    + "/" + jogador.getManaMaxima());

            if (concederRecompensa) {

                recompensaController.darRecompensa(jogador);
            }

            return true;
        }

        // ==============================================
        // DERROTA
        // ==============================================

        System.out.println("\nDerrota! Game Over.");

        return false;
    }

    // ==================================================
    // VALIDAÇÃO DOS PARTICIPANTES
    // ==================================================

    private void validarParticipantes(
            Personagem jogador, List<Inimigo> inimigos) {

        if (jogador == null
                || !jogador.estaVivo()
                || inimigos.isEmpty()
                || inimigos.stream()
                        .anyMatch(i -> !i.estaVivo())
                || inimigos.stream()
                        .distinct().count()
                        != inimigos.size()) {

            throw new IllegalArgumentException(
                    "Participantes inválidos para a batalha.");
        }
    }

    // ==================================================
    // EXIBIÇÃO DE STATUS
    // ==================================================

    private void exibirStatus(
            Personagem jogador,
            List<Inimigo> inimigos) {

        System.out.println(
                "\nJogador: " + jogador.getNome());

        System.out.println(
                "Classe: "
                + jogador.getClass().getSimpleName());

        System.out.println(
                "Vida: " + jogador.getVida()
                + "/" + jogador.getVidaMaxima());

        System.out.println(
                "Mana: " + jogador.getMana()
                + "/" + jogador.getManaMaxima());

        System.out.println(
                "Dano total: " + jogador.getDanoTotal());

        System.out.println(
                "Defesa: " + jogador.getDefesa());

        System.out.println("\nInimigos:");

        for (Inimigo inimigo : inimigos) {

            String status;

            if (!inimigo.estaVivo()) {

                status = " [DERROTADO]";

            } else if (inimigo.getProtegido()) {

                status = " [PROTEGIDO]";

            } else {

                status = "";
            }

            System.out.println(
                    "- " + inimigo.getNome()
                    + ": " + inimigo.getVida()
                    + "/" + inimigo.getVidaMaxima()
                    + " HP" + status);
        }
    }

    // ==================================================
    // VERIFICAÇÃO DOS INIMIGOS VIVOS
    // ==================================================

    private boolean existemVivos(List<Inimigo> inimigos) {

        return inimigos.stream()
                .anyMatch(Inimigo::estaVivo);
    }
}

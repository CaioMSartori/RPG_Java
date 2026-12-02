
package com.mycompany.rpg.java.combate;

import com.mycompany.rpg.java.entidades.personagens.Personagem;
import com.mycompany.rpg.java.entidades.inimigos.Inimigo;

import com.mycompany.rpg.java.itens.Item;
import com.mycompany.rpg.java.itens.Pc;
import com.mycompany.rpg.java.itens.Pd;
import com.mycompany.rpg.java.itens.Pm;

import java.util.List;
import java.util.Scanner;

public class Turno {

    private final Scanner scanner;

    public Turno(Scanner scanner) {

        this.scanner = scanner;
    }

    // ==================================================
    // TURNO DO JOGADOR
    // ==================================================

    public boolean executarTurnoJogador(
            Personagem jogador, List<Inimigo> inimigos) {

        if (!jogador.estaVivo()) {
            return false;
        }

        while (true) {

            exibirMenuAcoes(jogador);

            int opcao = lerOpcao(1, 5);

            if (opcao == -1) {
                return false;
            }

            switch (opcao) {

                // ATAQUE BÁSICO
                case 1 -> {

                    Inimigo alvo = escolherAlvo(inimigos);

                    if (alvo == null) {
                        return false;
                    }

                    jogador.Bater(alvo);

                    return true;
                }

                // HABILIDADE ESPECIAL
                case 2 -> {

                    if (!jogador.possuiHabilidadeAtiva()) {

                        System.out.println(
                                "Nenhuma habilidade disponível.");

                        continue;
                    }

                    if (jogador.getMana()
                            < jogador.getCustoHabilidade()) {

                        System.out.println(
                                "Mana insuficiente!");

                        continue;
                    }

                    Inimigo alvo = escolherAlvo(inimigos);

                    if (alvo == null) {
                        return false;
                    }

                    if (jogador.usarHabilidade(alvo)) {

                        return true;
                    }
                }

                // POÇÃO DE CURA
                case 3 -> {

                    if (usarPocao(jogador, Pc.class)) {

                        return true;
                    }
                }

                // POÇÃO DE DANO
                case 4 -> {

                    Item pocao = buscarPocao(
                            jogador, Pd.class);

                    if (pocao == null) {

                        System.out.println(
                                "Você não possui poções de dano.");

                        continue;
                    }

                    Inimigo alvo = escolherAlvo(inimigos);

                    if (alvo == null) {
                        return false;
                    }

                    if (jogador.usar(pocao, alvo)) {

                        return true;
                    }
                }

                // POÇÃO DE MANA
                case 5 -> {

                    if (usarPocao(jogador, Pm.class)) {

                        return true;
                    }
                }
            }
        }
    }

    // ==================================================
    // MENU DE AÇÕES
    // ==================================================

    private void exibirMenuAcoes(Personagem jogador) {

        System.out.println("\n--- Suas ações ---");

        System.out.println(
                "Mana: " + jogador.getMana()
                + "/" + jogador.getManaMaxima());

        System.out.println("1. Ataque básico");

        if (jogador.possuiHabilidadeAtiva()) {

            System.out.println(
                    "2. "
                    + jogador.getNomeHabilidadeAtiva()
                    + " ("
                    + jogador.getCustoHabilidade()
                    + " MP)");

            System.out.println(
                    "   "
                    + jogador.getDescricaoHabilidadeAtiva());

        } else {

            System.out.println(
                    "2. Habilidade especial indisponível");
        }

        System.out.println(
                "3. Usar poção de cura ("
                + contarItens(jogador, Pc.class)
                + " disponíveis)");

        System.out.println(
                "4. Usar poção de dano ("
                + contarItens(jogador, Pd.class)
                + " disponíveis)");

        System.out.println(
                "5. Usar poção de mana ("
                + contarItens(jogador, Pm.class)
                + " disponíveis)");
    }

    // ==================================================
    // TURNO DO INIMIGO
    // ==================================================

    public void executarTurnoInimigo(
            Inimigo inimigo,
            Personagem jogador,
            List<Inimigo> aliados) {

        inimigo.executarAcao(jogador, aliados);
    }

    // Compatibilidade com chamadas anteriores
    public void executarTurnoInimigo(
            Inimigo inimigo, Personagem jogador) {

        executarTurnoInimigo(
                inimigo, jogador, List.of(inimigo));
    }

    // ==================================================
    // UTILIZAÇÃO DE POÇÕES
    // ==================================================

    private boolean usarPocao(
            Personagem jogador,
            Class<? extends Item> tipo) {

        Item pocao = buscarPocao(jogador, tipo);

        if (pocao == null) {

            System.out.println(
                    "Você não possui essa poção.");

            return false;
        }

        return jogador.usar(pocao);
    }

    private Item buscarPocao(
            Personagem jogador,
            Class<? extends Item> tipo) {

        for (Item item :
                jogador.getInventario().getItens()) {

            if (tipo.isInstance(item)) {

                return item;
            }
        }

        return null;
    }

    private int contarItens(
            Personagem jogador,
            Class<? extends Item> tipo) {

        int quantidade = 0;

        for (Item item :
                jogador.getInventario().getItens()) {

            if (tipo.isInstance(item)) {

                quantidade++;
            }
        }

        return quantidade;
    }

    // ==================================================
    // SELEÇÃO DE ALVO
    // ==================================================

    private Inimigo escolherAlvo(List<Inimigo> inimigos) {

        List<Inimigo> vivos = inimigos.stream()
                .filter(Inimigo::estaVivo)
                .toList();

        if (vivos.isEmpty()) {
            return null;
        }

        if (vivos.size() == 1) {
            return vivos.get(0);
        }

        System.out.println("\nEscolha o alvo:");

        for (int i = 0; i < vivos.size(); i++) {

            Inimigo inimigo = vivos.get(i);

            String protecao = inimigo.getProtegido()
                    ? " [PROTEGIDO]"
                    : "";

            System.out.println(
                    (i + 1) + ". "
                    + inimigo.getNome()
                    + " (" + inimigo.getVida()
                    + "/" + inimigo.getVidaMaxima()
                    + " HP)" + protecao);
        }

        int opcao = lerOpcao(1, vivos.size());

        return opcao == -1
                ? null
                : vivos.get(opcao - 1);
    }

    // ==================================================
    // VALIDAÇÃO DA ENTRADA
    // ==================================================

    private int lerOpcao(int minimo, int maximo) {

        while (true) {

            System.out.print("Escolha: ");

            if (!scanner.hasNextLine()) {

                return -1;
            }

            String entrada = scanner.nextLine().trim();

            try {

                int opcao = Integer.parseInt(entrada);

                if (opcao >= minimo && opcao <= maximo) {

                    return opcao;
                }

            } catch (NumberFormatException e) {

                // Entrada não numérica.
            }

            System.out.println(
                    "Opção inválida. Tente novamente.");
        }
    }
}

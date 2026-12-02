
package com.mycompany.rpg.java.missoes;

import com.mycompany.rpg.java.combate.Batalha;
import com.mycompany.rpg.java.entidades.personagens.Personagem;
import com.mycompany.rpg.java.entidades.inimigos.Inimigo;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Missao {

    // Estados possíveis da missão
    public enum Estado {
        PENDENTE,
        EM_ANDAMENTO,
        CONCLUIDA,
        FRACASSADA
    }

    private final String nome;
    private final String descricao;

    private Estado estado = Estado.PENDENTE;

    // Inimigos associados à missão
    private final List<Inimigo> inimigos = new ArrayList<>();

    // Controladores
    private final Batalha batalha;
    private final Recompensa recompensa = new Recompensa();

    // Construtor
    public Missao(String nome, String descricao, Batalha batalha) {

        this.nome = nome;
        this.descricao = descricao;
        this.batalha = Objects.requireNonNull(batalha);
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public Estado getEstado() {
        return estado;
    }

    public List<Inimigo> getInimigos() {
        return List.copyOf(inimigos);
    }

    // Adiciona um inimigo à missão
    public void adicionarInimigo(Inimigo inimigo) {

        if (estado != Estado.PENDENTE) {

            System.out.println(
                    "Não é possível modificar uma missão já iniciada.");

            return;
        }

        if (inimigo == null
                || inimigo.getVida() <= 0
                || inimigos.contains(inimigo)) {

            throw new IllegalArgumentException(
                    "Inimigo inválido para a missão.");
        }

        inimigos.add(inimigo);
    }

    // Exibe as informações da missão
    public void exibirInformacoes() {

        System.out.println("\n=== " + nome + " ===");

        System.out.println("Descrição: " + descricao);
        System.out.println("Estado: " + estado);

        System.out.println("\nInimigos:");

        for (Inimigo inimigo : inimigos) {

            System.out.println(
                    "- " + inimigo.getNome());
        }
    }

    // Inicia a missão com o personagem existente
    public boolean iniciar(Personagem jogador) {

        Objects.requireNonNull(jogador);

        // Impede a repetição de missões concluídas
        if (estado == Estado.CONCLUIDA) {

            System.out.println(
                    "A missão \"" + nome
                    + "\" já foi concluída.");

            return false;
        }

        // Impede a repetição de missões fracassadas
        if (estado == Estado.FRACASSADA) {

            System.out.println(
                    "A missão \"" + nome
                    + "\" já foi encerrada com fracasso.");

            return false;
        }

        // Impede a execução simultânea da mesma missão
        if (estado == Estado.EM_ANDAMENTO) {

            System.out.println(
                    "Esta missão já está em andamento.");

            return false;
        }

        // Verifica se o jogador está vivo
        if (jogador.getVida() <= 0) {

            System.out.println(
                    "O personagem não pode iniciar a missão.");

            return false;
        }

        // Impede missões sem inimigos
        if (inimigos.isEmpty()) {

            System.out.println(
                    "Esta missão não possui inimigos.");

            return false;
        }

        estado = Estado.EM_ANDAMENTO;

        System.out.println("\n==================================");
        System.out.println("MISSÃO: " + nome);
        System.out.println("==================================");

        System.out.println(descricao);

        // Enfrenta os inimigos sequencialmente
        for (int i = 0; i < inimigos.size(); i++) {

            Inimigo inimigo = inimigos.get(i);

            System.out.println(
                    "\nCombate " + (i + 1)
                    + "/" + inimigos.size());

            System.out.println(
                    "Inimigo: " + inimigo.getNome());

            // A recompensa será entregue somente
            // quando a missão inteira for concluída
            boolean venceu = batalha.iniciarBatalha(
                    jogador, List.of(inimigo), false);

            if (!venceu) {

                estado = Estado.FRACASSADA;

                System.out.println(
                        "\nMissão \"" + nome
                        + "\" fracassada.");

                return false;
            }

            System.out.println(
                    "Vida restante: "
                    + jogador.getVida()
                    + "/" + jogador.getVidaMaxima());
        }

        // Todos os inimigos foram derrotados
        estado = Estado.CONCLUIDA;

        System.out.println(
                "\nMissão \"" + nome
                + "\" concluída com sucesso!");

        recompensa.darRecompensaMissao(nome, jogador);

        return true;
    }
}

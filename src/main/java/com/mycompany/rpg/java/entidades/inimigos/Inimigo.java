
package com.mycompany.rpg.java.entidades.inimigos;

import com.mycompany.rpg.java.entidades.personagens.Personagem;

import java.util.List;
import java.util.Random;

public class Inimigo {

    private final String nome;
    private int vida;
    private final int vidaMaxima;
    private final int dano;

    private boolean estaProtegido = false;

    private final Random random = new Random();

    // Construtor
    public Inimigo(String nome, int vida, int dano) {

        this.nome = nome;
        this.vida = vida;
        this.vidaMaxima = vida;
        this.dano = dano;
    }

    // ==================================================
    // GETTERS
    // ==================================================

    public String getNome() {
        return nome;
    }

    public int getVida() {
        return vida;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getDano() {
        return dano;
    }

    public int getDefesa() {
        return 0;
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public boolean getProtegido() {
        return estaProtegido;
    }

    // ==================================================
    // PROTEÇÃO
    // ==================================================

    public void setProtegidoverdadeiro() {

        if (estaVivo()) {

            estaProtegido = true;

            System.out.println(
                    nome + " está protegido!");
        }
    }

    // ==================================================
    // ATAQUE BÁSICO
    // ==================================================

    public void Bater(Personagem alvo) {

        if (!podeAtacar(alvo)) {
            return;
        }

        System.out.println(
                nome + " atacou " + alvo.getNome() + "!");

        alvo.TomarPorrada(dano);
    }

    protected boolean podeAtacar(Personagem alvo) {

        return estaVivo()
                && alvo != null
                && alvo.estaVivo();
    }

    // ==================================================
    // RECEBIMENTO DE DANO
    // ==================================================

    public void TomarPorrada(int dano) {

        if (!estaVivo() || dano <= 0) {
            return;
        }

        // A proteção bloqueia somente um ataque
        if (estaProtegido) {

            System.out.println(
                    nome + " bloqueou o ataque!");

            estaProtegido = false;

            return;
        }

        // Aplica a defesa do inimigo
        int danoReal = Math.max(1, dano - getDefesa());

        // Aplica a habilidade passiva defensiva
        danoReal = Math.max(
                0, modificarDanoRecebido(danoReal));

        vida = Math.max(0, vida - danoReal);

        System.out.println(
                nome + " recebeu "
                + danoReal + " de dano.");

        if (vida == 0) {

            System.out.println(nome + " morreu!");

        } else {

            System.out.println(
                    nome + " possui "
                    + vida + "/" + vidaMaxima + " HP.");
        }
    }

    // Permite implementar passivas defensivas
    protected int modificarDanoRecebido(int dano) {

        return dano;
    }

    // ==================================================
    // RECUPERAÇÃO DE VIDA
    // ==================================================

    public void curar(int quantidade) {

        if (!estaVivo() || quantidade <= 0) {
            return;
        }

        int recuperado = Math.min(
                quantidade, vidaMaxima - vida);

        vida += recuperado;

        System.out.println(
                nome + " recuperou "
                + recuperado + " HP.");

        System.out.println(
                "Vida: " + vida + "/" + vidaMaxima);
    }

    // ==================================================
    // HABILIDADES
    // ==================================================

    public String getDescricaoHabilidadePassiva() {

        return "Nenhuma habilidade passiva.";
    }

    public String getDescricaoHabilidadeAtiva() {

        return "Nenhuma habilidade ativa.";
    }

    // Método auxiliar para sorteios de probabilidade
    protected boolean sortearChance(int porcentagem) {

        return random.nextInt(100) < porcentagem;
    }

    // Por padrão, inimigos não possuem habilidades ativas
    protected boolean usarHabilidadeAtiva(
            Personagem jogador, List<Inimigo> aliados) {

        return false;
    }

    // ==================================================
    // EXECUÇÃO DO TURNO
    // ==================================================

    public final void executarAcao(
            Personagem jogador, List<Inimigo> aliados) {

        if (!podeAtacar(jogador)) {
            return;
        }

        // Tenta utilizar uma habilidade ativa
        boolean usouHabilidade =
                usarHabilidadeAtiva(jogador, aliados);

        // Caso não use uma habilidade, ataca normalmente
        if (!usouHabilidade) {

            Bater(jogador);
        }
    }
}

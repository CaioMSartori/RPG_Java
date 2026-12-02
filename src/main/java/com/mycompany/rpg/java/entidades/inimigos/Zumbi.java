
package com.mycompany.rpg.java.entidades.inimigos;

import com.mycompany.rpg.java.entidades.personagens.Personagem;

import java.util.List;

public class Zumbi extends Inimigo {

    public Zumbi(String nome) {

        super(nome, 300, 35);
    }

    // ==================================================
    // HABILIDADE PASSIVA
    // ==================================================

    @Override
    public String getDescricaoHabilidadePassiva() {

        return "Corpo deteriorado: reduz em 10% "
                + "o dano recebido.";
    }

    @Override
    protected int modificarDanoRecebido(int dano) {

        return Math.max(
                1, (int) Math.round(dano * 0.9));
    }

    // ==================================================
    // HABILIDADE ATIVA: REGENERAÇÃO
    // ==================================================

    @Override
    public String getDescricaoHabilidadeAtiva() {

        return "Regeneração: recupera 20% da vida máxima "
                + "com 30% de chance quando possui "
                + "metade da vida ou menos.";
    }

    @Override
    protected boolean usarHabilidadeAtiva(
            Personagem jogador, List<Inimigo> aliados) {

        if (getVida() <= getVidaMaxima() * 0.5
                && sortearChance(30)) {

            regenerar();

            return true;
        }

        return false;
    }

    public void regenerar() {

        if (!estaVivo()) {
            return;
        }

        int quantidade =
                (int) Math.round(getVidaMaxima() * 0.2);

        System.out.println(
                getNome() + " utilizou Regeneração!");

        curar(quantidade);
    }
}

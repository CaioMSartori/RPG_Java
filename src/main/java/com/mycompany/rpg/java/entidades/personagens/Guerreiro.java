
package com.mycompany.rpg.java.entidades.personagens;

import com.mycompany.rpg.java.entidades.inimigos.Inimigo;

public class Guerreiro extends Personagem {

    public Guerreiro(String nome) {

        super(nome, 250, 100, 100);
    }

    // ==================================================
    // HABILIDADE PASSIVA: RESISTÊNCIA
    // ==================================================

    @Override
    public String getDescricaoHabilidadePassiva() {

        return "Resistência: reduz em 20% o dano recebido "
                + "após a defesa da armadura.";
    }

    @Override
    protected int modificarDanoRecebido(int dano) {

        int danoReduzido = Math.max(
                1, (int) Math.round(dano * 0.8));

        if (danoReduzido < dano) {

            System.out.println(
                    getNome()
                    + " ativou Resistência!");
        }

        return danoReduzido;
    }

    // ==================================================
    // HABILIDADE ATIVA: GOLPE PODEROSO
    // ==================================================

    @Override
    public String getNomeHabilidadeAtiva() {

        return "Golpe poderoso";
    }

    @Override
    public String getDescricaoHabilidadeAtiva() {

        return "Causa 180% do dano normal.";
    }

    @Override
    public int getCustoHabilidade() {

        return 20;
    }

    @Override
    protected void executarHabilidadeAtiva(Inimigo alvo) {

        int danoEspecial =
                (int) Math.round(getDanoTotal() * 1.8);

        alvo.TomarPorrada(danoEspecial);
    }
}


package com.mycompany.rpg.java.entidades.personagens;

import com.mycompany.rpg.java.entidades.inimigos.Inimigo;

import java.util.Random;

public class Mago extends Personagem {

    private final Random random = new Random();

    public Mago(String nome) {

        super(nome, 150, 160, 160);
    }

    // ==================================================
    // HABILIDADE PASSIVA: PODER ARCANO
    // ==================================================

    @Override
    public String getDescricaoHabilidadePassiva() {

        return "Poder arcano: 25% de chance de causar "
                + "o dobro do dano em ataques básicos.";
    }

    @Override
    public void Bater(Inimigo alvo) {

        if (!podeAtacar(alvo)) {
            return;
        }

        int danoAtaque = getDanoTotal();

        System.out.println(
                getNome() + " lançou um feitiço em "
                + alvo.getNome() + "!");

        // 25% de chance de ataque crítico
        if (random.nextInt(100) < 25) {

            danoAtaque *= 2;

            System.out.println(
                    "Poder arcano ativado! Ataque crítico!");
        }

        alvo.TomarPorrada(danoAtaque);
    }

    // ==================================================
    // HABILIDADE ATIVA: BOLA DE FOGO
    // ==================================================

    @Override
    public String getNomeHabilidadeAtiva() {

        return "Bola de fogo";
    }

    @Override
    public String getDescricaoHabilidadeAtiva() {

        return "Causa 250% do dano normal.";
    }

    @Override
    public int getCustoHabilidade() {

        return 40;
    }

    @Override
    protected void executarHabilidadeAtiva(Inimigo alvo) {

        int danoEspecial =
                (int) Math.round(getDanoTotal() * 2.5);

        System.out.println(
                alvo.getNome()
                + " foi atingido por uma bola de fogo!");

        alvo.TomarPorrada(danoEspecial);
    }
}

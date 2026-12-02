
package com.mycompany.rpg.java.entidades.personagens;

import com.mycompany.rpg.java.entidades.inimigos.Inimigo;

public class Barbaro extends Personagem {

    public Barbaro(String nome) {

        super(nome, 300, 120, 80);
    }

    // ==================================================
    // HABILIDADE PASSIVA: FÚRIA
    // ==================================================

    @Override
    public String getDescricaoHabilidadePassiva() {

        return "Fúria: aumenta o dano em 50% quando "
                + "a vida está em 30% ou menos.";
    }

    public boolean estaEmFuria() {

        return estaVivo()
                && getVida() <= getVidaMaxima() * 0.3;
    }

    @Override
    public int getDanoTotal() {

        int danoNormal = super.getDanoTotal();

        if (estaEmFuria()) {

            return (int) Math.round(danoNormal * 1.5);
        }

        return danoNormal;
    }

    @Override
    public void Bater(Inimigo alvo) {

        if (!podeAtacar(alvo)) {
            return;
        }

        if (estaEmFuria()) {

            System.out.println(
                    getNome() + " está em estado de fúria!");
        }

        super.Bater(alvo);
    }

    // ==================================================
    // HABILIDADE ATIVA: ATAQUE BRUTAL
    // ==================================================

    @Override
    public String getNomeHabilidadeAtiva() {

        return "Ataque brutal";
    }

    @Override
    public String getDescricaoHabilidadeAtiva() {

        return "Causa 200% do dano atual, "
                + "incluindo o bônus de Fúria.";
    }

    @Override
    public int getCustoHabilidade() {

        return 30;
    }

    @Override
    protected void executarHabilidadeAtiva(Inimigo alvo) {

        if (estaEmFuria()) {

            System.out.println(
                    "A Fúria fortaleceu o ataque brutal!");
        }

        int danoEspecial = getDanoTotal() * 2;

        alvo.TomarPorrada(danoEspecial);
    }
}

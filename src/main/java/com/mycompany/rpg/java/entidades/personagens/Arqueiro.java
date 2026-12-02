
package com.mycompany.rpg.java.entidades.personagens;

import com.mycompany.rpg.java.entidades.inimigos.Inimigo;

import java.util.Random;

public class Arqueiro extends Personagem {

    private final Random random = new Random();

    public Arqueiro(String nome) {

        super(nome, 180, 130, 100);
    }

    // ==================================================
    // ATAQUE BÁSICO
    // ==================================================

    @Override
    public void Bater(Inimigo alvo) {

        if (!podeAtacar(alvo)) {
            return;
        }

        System.out.println(
                getNome() + " disparou uma flecha em "
                + alvo.getNome() + "!");

        alvo.TomarPorrada(getDanoTotal());
    }

    // ==================================================
    // HABILIDADE PASSIVA: ESQUIVA
    // ==================================================

    @Override
    public String getDescricaoHabilidadePassiva() {

        return "Esquiva: 20% de chance de evitar "
                + "completamente um ataque inimigo.";
    }

    @Override
    protected int modificarDanoRecebido(int dano) {

        if (random.nextInt(100) < 20) {

            System.out.println(
                    getNome() + " desviou do ataque!");

            return 0;
        }

        return dano;
    }

    // ==================================================
    // HABILIDADE ATIVA: DISPARO DUPLO
    // ==================================================

    @Override
    public String getNomeHabilidadeAtiva() {

        return "Disparo duplo";
    }

    @Override
    public String getDescricaoHabilidadeAtiva() {

        return "Dispara duas flechas, cada uma causando "
                + "80% do dano normal.";
    }

    @Override
    public int getCustoHabilidade() {

        return 25;
    }

    @Override
    protected void executarHabilidadeAtiva(Inimigo alvo) {

        int danoFlecha =
                (int) Math.round(getDanoTotal() * 0.8);

        for (int i = 1; i <= 2; i++) {

            if (!alvo.estaVivo()) {
                break;
            }

            System.out.println(
                    "Flecha " + i + " atingiu "
                    + alvo.getNome() + "!");

            alvo.TomarPorrada(danoFlecha);
        }
    }
}

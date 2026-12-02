
package com.mycompany.rpg.java.entidades.inimigos;

import com.mycompany.rpg.java.entidades.personagens.Personagem;

import java.util.List;
import java.util.Random;

public class Boss extends Inimigo {

    private final int defesa;
    private final String tipoBoss;
    private final String descricaoEspecial;

    public Boss(
            String nome,
            int vida,
            int dano,
            int defesa,
            String tipoBoss,
            String descricaoEspecial) {

        super(nome, vida, dano);

        this.defesa = defesa;
        this.tipoBoss = tipoBoss;
        this.descricaoEspecial = descricaoEspecial;
    }

    // ==================================================
    // GETTERS
    // ==================================================

    public String getTipoBoss() {

        return tipoBoss;
    }

    @Override
    public int getDefesa() {

        return defesa;
    }

    // ==================================================
    // HABILIDADE PASSIVA: DEFESA
    // ==================================================

    @Override
    public String getDescricaoHabilidadePassiva() {

        return "Resistência elemental: possui "
                + defesa + " pontos de defesa.";
    }

    // ==================================================
    // ATAQUE BÁSICO
    // ==================================================

    @Override
    public void Bater(Personagem alvo) {

        if (!podeAtacar(alvo)) {
            return;
        }

        System.out.println(
                getNome() + " atacou "
                + alvo.getNome() + "!");

        alvo.TomarPorrada(getDano());
    }

    // ==================================================
    // HABILIDADE ATIVA: ATAQUE ELEMENTAL
    // ==================================================

    @Override
    public String getDescricaoHabilidadeAtiva() {

        return "Ataque elemental de " + tipoBoss
                + ": 35% de chance de causar "
                + "200% do dano normal.";
    }

    @Override
    protected boolean usarHabilidadeAtiva(
            Personagem jogador, List<Inimigo> aliados) {

        if (sortearChance(35)) {

            ataqueEspecial(jogador);

            return true;
        }

        return false;
    }

    public void ataqueEspecial(Personagem alvo) {

        if (!podeAtacar(alvo)) {
            return;
        }

        System.out.println(
                getNome() + " utilizou um ataque especial!");

        System.out.println(
                getNome() + " " + descricaoEspecial);

        alvo.TomarPorrada(getDano() * 2);
    }

    // ==================================================
    // CRIAÇÃO DOS BOSSES
    // ==================================================

    public static Boss sortearBoss() {

        return criarBoss(new Random().nextInt(7));
    }

    public static Boss criarBoss(int indice) {

        return switch (indice) {

            case 0 -> new Boss(
                    "Dragão de Fogo",
                    500,
                    80,
                    25,
                    "Fogo",
                    "lançou uma explosão de chamas!"
            );

            case 1 -> new Boss(
                    "Golem de Gelo",
                    600,
                    55,
                    40,
                    "Gelo",
                    "liberou uma rajada congelante!"
            );

            case 2 -> new Boss(
                    "Titã Elétrico",
                    450,
                    90,
                    15,
                    "Elétrico",
                    "descarregou um raio poderoso!"
            );

            case 3 -> new Boss(
                    "Cobra Venenosa",
                    400,
                    65,
                    20,
                    "Veneno",
                    "liberou uma nuvem de gás tóxico!"
            );

            case 4 -> new Boss(
                    "Golem de Terra",
                    700,
                    45,
                    50,
                    "Terra",
                    "causou um terremoto!"
            );

            case 5 -> new Boss(
                    "Fênix do Vento",
                    420,
                    85,
                    15,
                    "Ar",
                    "criou uma tempestade de lâminas!"
            );

            case 6 -> new Boss(
                    "Sombra Eterna",
                    650,
                    75,
                    35,
                    "Escuro",
                    "lançou uma explosão de energia sombria!"
            );

            default -> throw new IllegalArgumentException(
                    "Índice de Boss inválido: " + indice);
        };
    }
}

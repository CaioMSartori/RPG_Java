
package com.mycompany.rpg.java.entidades.inimigos;

import com.mycompany.rpg.java.entidades.personagens.Personagem;

import java.util.List;

public class Esqueleto extends Inimigo {

    private final int defesa = 15;

    public Esqueleto(String nome) {

        super(nome, 250, 50);
    }

    // ==================================================
    // HABILIDADE PASSIVA
    // ==================================================

    @Override
    public String getDescricaoHabilidadePassiva() {

        return "Ossos resistentes: possui 15 pontos "
                + "adicionais de defesa.";
    }

    @Override
    public int getDefesa() {

        return defesa;
    }

    // ==================================================
    // ATAQUE BÁSICO
    // ==================================================

    public void Flecha(Personagem alvo) {

        if (!podeAtacar(alvo)) {
            return;
        }

        System.out.println(
                getNome() + " disparou uma flecha em "
                + alvo.getNome() + "!");

        alvo.TomarPorrada(getDano());
    }

    @Override
    public void Bater(Personagem alvo) {

        Flecha(alvo);
    }

    // ==================================================
    // HABILIDADE ATIVA: FLECHA PERFURANTE
    // ==================================================

    @Override
    public String getDescricaoHabilidadeAtiva() {

        return "Flecha perfurante: 30% de chance de "
                + "disparar uma flecha com 180% do dano.";
    }

    @Override
    protected boolean usarHabilidadeAtiva(
            Personagem jogador, List<Inimigo> aliados) {

        if (sortearChance(30)) {

            flechaPerfurante(jogador);

            return true;
        }

        return false;
    }

    public void flechaPerfurante(Personagem alvo) {

        if (!podeAtacar(alvo)) {
            return;
        }

        int danoEspecial =
                (int) Math.round(getDano() * 1.8);

        System.out.println(
                getNome() + " utilizou Flecha perfurante!");

        alvo.TomarPorrada(danoEspecial);
    }
}


package com.mycompany.rpg.java.entidades.inimigos;

import com.mycompany.rpg.java.entidades.personagens.Personagem;

import java.util.List;

public class Goblin extends Inimigo {

    public Goblin(String nome) {

        super(nome, 180, 75);
    }

    // ==================================================
    // HABILIDADE PASSIVA: ATAQUE CRÍTICO
    // ==================================================

    @Override
    public String getDescricaoHabilidadePassiva() {

        return "Ataque crítico: possui 25% de chance "
                + "de causar o dobro do dano.";
    }

    @Override
    public void Bater(Personagem alvo) {

        if (!podeAtacar(alvo)) {
            return;
        }

        int danoAtaque = getDano();

        System.out.println(
                getNome() + " atacou "
                + alvo.getNome() + "!");

        if (sortearChance(25)) {

            danoAtaque *= 2;

            System.out.println(
                    getNome() + " realizou um ataque crítico!");
        }

        alvo.TomarPorrada(danoAtaque);
    }

    // ==================================================
    // HABILIDADE ATIVA: PROTEÇÃO
    // ==================================================

    @Override
    public String getDescricaoHabilidadeAtiva() {

        return "Proteção: possui 30% de chance de proteger "
                + "um aliado contra o próximo ataque.";
    }

    @Override
    protected boolean usarHabilidadeAtiva(
            Personagem jogador, List<Inimigo> aliados) {

        Inimigo alvo = escolherAliado(aliados);

        // Caso não existam aliados, ataca normalmente
        if (alvo == null) {
            return false;
        }

        if (sortearChance(30)) {

            ProtegerInimigo(alvo);

            return true;
        }

        return false;
    }

    // Método originalmente desenvolvido pelo aluno
    public void ProtegerInimigo(Inimigo alvo) {

        if (!estaVivo()
                || alvo == null
                || alvo == this
                || !alvo.estaVivo()
                || alvo.getProtegido()) {

            return;
        }

        System.out.println(
                getNome() + " protegeu "
                + alvo.getNome() + "!");

        alvo.setProtegidoverdadeiro();
    }

    // Escolhe o aliado mais ferido proporcionalmente
    private Inimigo escolherAliado(List<Inimigo> aliados) {

        Inimigo escolhido = null;

        double menorProporcao = Double.POSITIVE_INFINITY;

        for (Inimigo aliado : aliados) {

            if (aliado == this
                    || !aliado.estaVivo()
                    || aliado.getProtegido()) {

                continue;
            }

            double proporcao =
                    (double) aliado.getVida()
                    / aliado.getVidaMaxima();

            if (proporcao < menorProporcao) {

                menorProporcao = proporcao;

                escolhido = aliado;
            }
        }

        return escolhido;
    }
}

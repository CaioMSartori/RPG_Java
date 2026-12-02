
package com.mycompany.rpg.java.entidades.inimigos;

import com.mycompany.rpg.java.entidades.personagens.Personagem;

public class Esqueleto extends Inimigo {

    public Esqueleto(String nome) {

        super(nome, 250, 50);
    }

    // Ataque de flecha
    public void Flecha(Personagem alvo) {

        if (getVida() > 0 && alvo.getVida() > 0) {

            System.out.println(
                    getNome() + " disparou uma flecha em "
                    + alvo.getNome() + "!");

            alvo.TomarPorrada(getDano());
        }
    }

    // O ataque padrão do esqueleto utiliza flechas
    @Override
    public void Bater(Personagem alvo) {

        Flecha(alvo);
    }
}

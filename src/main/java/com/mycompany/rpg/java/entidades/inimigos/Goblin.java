
package com.mycompany.rpg.java.entidades.inimigos;

public class Goblin extends Inimigo {

    public Goblin(String nome) {

        super(nome, 250, 50);
    }

    // Protege um inimigo aliado
    public void ProtegerInimigo(Inimigo alvo) {

        if (alvo == null
                || alvo == this
                || getVida() <= 0
                || alvo.getVida() <= 0
                || alvo.getProtegido()) {

            return;
        }

        System.out.println(
                getNome() + " protegeu "
                + alvo.getNome() + "!");

        alvo.setProtegidoverdadeiro();
    }
}

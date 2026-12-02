
package com.mycompany.rpg.java.entidades.inimigos;

import com.mycompany.rpg.java.entidades.personagens.Personagem;

public class Inimigo {

    private String nome;
    private int vida;
    private int dano;

    private boolean estaProtegido = false;

    // Construtor
    public Inimigo(String nome, int vida, int dano) {

        this.nome = nome;
        this.vida = vida;
        this.dano = dano;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public int getVida() {
        return vida;
    }

    public int getDano() {
        return dano;
    }

    public boolean getProtegido() {
        return estaProtegido;
    }

    // Ativa a proteção do inimigo
    public void setProtegidoverdadeiro() {

        if (vida > 0) {

            estaProtegido = true;

            System.out.println(
                    nome + " está protegido!");
        }
    }

    // Ataca um personagem
    public void Bater(Personagem alvo) {

        if (vida > 0 && alvo.getVida() > 0) {

            System.out.println(
                    nome + " atacou "
                    + alvo.getNome() + "!");

            alvo.TomarPorrada(dano);
        }
    }

    // Recebe dano
    public void TomarPorrada(int dano) {

        if (vida <= 0 || dano <= 0) {
            return;
        }

        // A proteção bloqueia apenas um ataque
        if (estaProtegido) {

            System.out.println(
                    nome + " bloqueou o ataque!");

            estaProtegido = false;

            return;
        }

        vida = Math.max(0, vida - dano);

        if (vida == 0) {

            System.out.println(
                    nome + " morreu!");

        } else {

            System.out.println(
                    nome + " possui "
                    + vida + " de vida.");
        }
    }
}


package com.mycompany.rpg.java.entidades.inimigos;

import com.mycompany.rpg.java.entidades.personagens.Personagem;

    private boolean EstaProtegido;

public class Inimigo {

    String nome;
    int vida;
    int dano;
    boolean EstaProtegido = false;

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

    // Ataca um personagem
    public void Bater(Personagem alvo) {

        if (vida > 0 && alvo.getVida() > 0) {

            System.out.println(
                    nome + " atacou " + alvo.getNome() + "!");

            alvo.TomarPorrada(dano);
        }
    }

    // Recebe dano
    public void TomarPorrada(int dano) {

        if(EstaProtegido == false){ 
        
        vida = vida - dano;

        if (vida <= 0) {

            vida = 0;

            System.out.println(nome + " morreu!");

        } else {

            System.out.println(
                    nome + " possui " + vida + " de vida.");
        }
    }else{
            System.out.println("Personagem esta protegido");
            
        }
    }
        

        void setProtegidoverdadeiro() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }

public void setProtegidoverdadeiro() {
    
    this.EstaProtegido = true;
    
    
  
}



public boolean getProtegido() {
    
    return EstaProtegido;
    
}






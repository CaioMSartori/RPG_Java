package com.mycompany.rpg.java.entidades.inimigos;

import com.mycompany.rpg.java.entidades.personagens.Barbaro;

public class Goblin extends Inimigo {

    public Goblin(String nome) {
        super(nome, 250, 50); // chama o construtor do Inimigo
    }
    
    public void ProtegerInimigo (Inimigo alvo) {
        alvo.setProtegidoverdadeiro();
        
}
    
    
    

    
    

package com.mycompany.rpg.java.entidades.inimigos;

import com.mycompany.rpg.java.entidades.personagens.Barbaro;

public class Esqueleto extends Inimigo {

    public Esqueleto(String nome) {
        super(nome, 250, 50); // chama o construtor do Inimigo
        
          
    }
    
    public void Flecha (Barbaro alvo) {
        
        vida = vida - dano;
        
        
        if (vida <= 0) {
            
            vida = 0;
            System.out.println(nome + " morreu!");

        } else {

            System.out.println(
                    nome + " possui " + vida + " de vida.");
        }
    }
}

public void ProtegidopeloGoblin (Zumbi alvo) {
    boolean vivo = false;
    
    
    boolean protegido = vivo;
    
}
    
    
    
    
    

            
            
            
        
        
        
    
    
    

    
    



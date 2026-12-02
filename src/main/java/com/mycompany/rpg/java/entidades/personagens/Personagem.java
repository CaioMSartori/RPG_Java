
package com.mycompany.rpg.java.entidades.personagens;

import com.mycompany.rpg.java.entidades.inimigos.Inimigo;
import com.mycompany.rpg.java.itens.*;

public class Personagem {

    // Atributos do personagem
    private final String nome;
    private int vida;
    private int vidaMaxima;
    private int dano;
    private int moedas;

    // Sistema de mana
    private int mana;
    private int manaMaxima;

    // Inventário e equipamentos
    private final Inventario inventario;
    private Arma arma;
    private Armadura armadura;

    // Construtor original
    public Personagem(String nome, int vida, int dano) {

        this(nome, vida, dano, 100);
    }

    // Construtor com quantidade de mana personalizada
    public Personagem(
            String nome, int vida, int dano, int mana) {

        this.nome = nome;
        this.vida = vida;
        this.vidaMaxima = vida;
        this.dano = dano;

        this.mana = mana;
        this.manaMaxima = mana;

        this.inventario = new Inventario(10);
    }

    // ==================================================
    // GETTERS
    // ==================================================

    public String getNome() {
        return nome;
    }

    public int getVida() {
        return vida;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getDano() {
        return dano;
    }

    public int getMoedas() {
        return moedas;
    }

    public int getMana() {
        return mana;
    }

    public int getManaMaxima() {
        return manaMaxima;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public Arma getArma() {
        return arma;
    }

    public Armadura getArmadura() {
        return armadura;
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    // ==================================================
    // SISTEMA DE MOEDAS
    // ==================================================

    public void adicionarMoedas(int quantidade) {

        if (quantidade < 0) {

            throw new IllegalArgumentException(
                    "Quantidade negativa.");
        }

        moedas = Math.addExact(moedas, quantidade);
    }

    public boolean gastarMoedas(int quantidade) {

        if (quantidade < 0 || quantidade > moedas) {
            return false;
        }

        moedas -= quantidade;

        return true;
    }

    // ==================================================
    // ATRIBUTOS DE COMBATE
    // ==================================================

    public int getDanoTotal() {

        if (arma != null) {
            return dano + arma.getDano();
        }

        return dano;
    }

    public int getDefesa() {

        if (armadura != null) {
            return armadura.getDefesa();
        }

        return 0;
    }

    // ==================================================
    // ATAQUE BÁSICO
    // ==================================================

    public void Bater(Inimigo alvo) {

        if (!podeAtacar(alvo)) {
            return;
        }

        System.out.println(
                nome + " atacou " + alvo.getNome() + "!");

        alvo.TomarPorrada(getDanoTotal());
    }

    protected boolean podeAtacar(Inimigo alvo) {

        return estaVivo()
                && alvo != null
                && alvo.estaVivo();
    }

    // ==================================================
    // RECEBIMENTO DE DANO
    // ==================================================

    public void TomarPorrada(int dano) {

        if (!estaVivo() || dano <= 0) {
            return;
        }

        // A armadura reduz o dano recebido
        int danoReal = Math.max(1, dano - getDefesa());

        // Aplica uma possível habilidade passiva defensiva
        danoReal = Math.max(
                0, modificarDanoRecebido(danoReal));

        vida = Math.max(0, vida - danoReal);

        System.out.println(
                nome + " recebeu "
                + danoReal + " de dano.");

        if (vida == 0) {

            System.out.println(nome + " morreu!");

        } else {

            System.out.println(
                    nome + " possui "
                    + vida + "/" + vidaMaxima + " HP.");
        }
    }

    // Pode ser sobrescrito por subclasses defensivas
    protected int modificarDanoRecebido(int dano) {

        return dano;
    }

    // ==================================================
    // RECUPERAÇÃO DE VIDA
    // ==================================================

    public void curar(int quantidade) {

        if (!estaVivo() || quantidade <= 0) {
            return;
        }

        int recuperado = Math.min(
                quantidade, vidaMaxima - vida);

        vida += recuperado;

        System.out.println(
                nome + " recuperou "
                + recuperado + " HP.");

        System.out.println(
                "Vida: " + vida + "/" + vidaMaxima);
    }

    // ==================================================
    // SISTEMA DE MANA
    // ==================================================

    public boolean gastarMana(int quantidade) {

        if (!estaVivo()
                || quantidade < 0
                || quantidade > mana) {

            return false;
        }

        mana -= quantidade;

        return true;
    }

    public void recuperarMana(int quantidade) {

        if (!estaVivo() || quantidade <= 0) {
            return;
        }

        int recuperado = Math.min(
                quantidade, manaMaxima - mana);

        mana += recuperado;

        System.out.println(
                nome + " recuperou "
                + recuperado + " de mana.");

        System.out.println(
                "Mana: " + mana + "/" + manaMaxima);
    }

    // ==================================================
    // HABILIDADES
    // ==================================================

    public String getNomeHabilidadeAtiva() {

        return "Nenhuma";
    }

    public String getDescricaoHabilidadeAtiva() {

        return "Este personagem não possui habilidade ativa.";
    }

    public String getDescricaoHabilidadePassiva() {

        return "Este personagem não possui habilidade passiva.";
    }

    public int getCustoHabilidade() {

        return 0;
    }

    // Indica se a classe possui uma habilidade disponível
    public boolean possuiHabilidadeAtiva() {

        return getCustoHabilidade() > 0;
    }

    // Controla a utilização de habilidades especiais
    public final boolean usarHabilidade(Inimigo alvo) {

        if (!podeAtacar(alvo)) {
            return false;
        }

        if (!possuiHabilidadeAtiva()) {

            System.out.println(
                    "Nenhuma habilidade ativa disponível.");

            return false;
        }

        if (!gastarMana(getCustoHabilidade())) {

            System.out.println(
                    "Mana insuficiente!");

            return false;
        }

        System.out.println(
                nome + " utilizou "
                + getNomeHabilidadeAtiva() + "!");

        executarHabilidadeAtiva(alvo);

        System.out.println(
                "Mana restante: "
                + mana + "/" + manaMaxima);

        return true;
    }

    // Cada subclasse implementará seu próprio efeito
    protected void executarHabilidadeAtiva(Inimigo alvo) {

        // Personagem genérico não possui habilidade ativa.
    }

    // ==================================================
    // UTILIZAÇÃO DE ITENS SEM ALVO
    // ==================================================

    public boolean usar(Item item) {

        if (!estaVivo()
                || item == null
                || !inventario.contem(item)) {

            System.out.println(
                    "Não foi possível utilizar o item.");

            return false;
        }

        // Poção de cura
        if (item instanceof Pc pocao) {

            if (vida == vidaMaxima) {

                System.out.println(
                        "Sua vida já está cheia.");

                return false;
            }

            curar(pocao.getCura());

            inventario.remover(item);

            return true;
        }

        // Poção de mana
        if (item instanceof Pm pocao) {

            if (mana == manaMaxima) {

                System.out.println(
                        "Sua mana já está cheia.");

                return false;
            }

            recuperarMana(pocao.getMana());

            inventario.remover(item);

            return true;
        }

        // Equipar arma
        if (item instanceof Arma novaArma) {

            inventario.remover(item);

            if (arma != null) {

                inventario.adicionar(arma);
            }

            arma = novaArma;

            System.out.println(
                    nome + " equipou "
                    + arma.getNome() + ".");

            return true;
        }

        // Equipar armadura
        if (item instanceof Armadura novaArmadura) {

            inventario.remover(item);

            if (armadura != null) {

                inventario.adicionar(armadura);
            }

            armadura = novaArmadura;

            System.out.println(
                    nome + " vestiu "
                    + armadura.getNome() + ".");

            return true;
        }

        System.out.println(
                item.getNome()
                + " não pode ser utilizado desta maneira.");

        return false;
    }

    // ==================================================
    // UTILIZAÇÃO DE ITENS COM ALVO
    // ==================================================

    public boolean usar(Item item, Inimigo alvo) {

        if (item instanceof Pd pocao) {

            if (!inventario.contem(item)
                    || !podeAtacar(alvo)) {

                return false;
            }

            System.out.println(
                    nome + " jogou " + item.getNome()
                    + " em " + alvo.getNome() + "!");

            alvo.TomarPorrada(pocao.getDano());

            inventario.remover(item);

            return true;
        }

        return usar(item);
    }
}

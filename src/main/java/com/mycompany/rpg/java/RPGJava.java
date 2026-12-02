
package com.mycompany.rpg.java;

import com.mycompany.rpg.java.combate.Batalha;
import com.mycompany.rpg.java.missoes.Missao;

import com.mycompany.rpg.java.entidades.personagens.Personagem;
import com.mycompany.rpg.java.entidades.personagens.Guerreiro;
import com.mycompany.rpg.java.entidades.personagens.Barbaro;
import com.mycompany.rpg.java.entidades.personagens.Mago;
import com.mycompany.rpg.java.entidades.personagens.Arqueiro;

import com.mycompany.rpg.java.entidades.inimigos.Inimigo;
import com.mycompany.rpg.java.entidades.inimigos.Zumbi;
import com.mycompany.rpg.java.entidades.inimigos.Esqueleto;
import com.mycompany.rpg.java.entidades.inimigos.Goblin;
import com.mycompany.rpg.java.entidades.inimigos.Boss;

import com.mycompany.rpg.java.itens.Item;
import com.mycompany.rpg.java.itens.Arco;
import com.mycompany.rpg.java.itens.Clava;
import com.mycompany.rpg.java.itens.Lança;
import com.mycompany.rpg.java.itens.Vara;
import com.mycompany.rpg.java.itens.Ac;
import com.mycompany.rpg.java.itens.Pc;
import com.mycompany.rpg.java.itens.Pd;

import com.mycompany.rpg.java.loja.Loja;

import java.util.List;
import java.util.Scanner;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.concurrent.CountDownLatch;
import javax.swing.SwingUtilities;
import javax.swing.JFrame;

public class RPGJava {

    private final Scanner scanner;
    private final Batalha batalha;

    private Personagem jogador;

    // Missões pertencentes à aventura atual
    private List<Missao> missoes;

    // Construtor
    public RPGJava(Scanner scanner) {

        this.scanner = scanner;
        this.batalha = new Batalha(scanner);
    }

    // Ponto de entrada do programa
    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            RPGJava jogo = new RPGJava(scanner);

            jogo.iniciar();
        }
    }

    // ==================================================
    // INICIALIZAÇÃO DO JOGO
    // ==================================================

    public void iniciar() {

        boolean executando = true;

        while (executando) {

            exibirMenuInicial();

            int opcao = lerOpcao(1, 2);

            switch (opcao) {

                case 1 -> novoJogo();

                case 2, -1 -> executando = false;
            }
        }

        System.out.println("\nObrigado por jogar!");
    }

    private void exibirMenuInicial() {

        System.out.println("\n==================================");
        System.out.println("              JAVA RPG");
        System.out.println("==================================");

        System.out.println("1. Novo jogo");
        System.out.println("2. Sair");
    }

    // ==================================================
    // CRIAÇÃO DE UM NOVO JOGO
    // ==================================================

    private void novoJogo() {

        jogador = criarPersonagem();

        if (jogador == null) {
            return;
        }

        fornecerItensIniciais();

        // Inicializa as missões uma única vez
        criarMissoes();

        System.out.println("\nSua aventura começou!");

        System.out.println(
                "Bem-vindo, " + jogador.getNome() + "!");

        menuAventura();
    }

    // ==================================================
    // CRIAÇÃO DO PERSONAGEM
    // ==================================================

    private Personagem criarPersonagem() {

        String nome;

        do {

            System.out.print(
                    "\nDigite o nome do personagem: ");

            if (!scanner.hasNextLine()) {
                return null;
            }

            nome = scanner.nextLine().trim();

            if (nome.isEmpty()) {

                System.out.println(
                        "O nome não pode estar vazio.");
            }

        } while (nome.isEmpty());

        System.out.println("\n=== ESCOLHA SUA CLASSE ===");

        System.out.println("1. Guerreiro");
        System.out.println("2. Bárbaro");
        System.out.println("3. Mago");
        System.out.println("4. Arqueiro");

        int opcao = lerOpcao(1, 4);

        return switch (opcao) {

            case 1 -> new Guerreiro(nome);

            case 2 -> new Barbaro(nome);

            case 3 -> new Mago(nome);

            case 4 -> new Arqueiro(nome);

            default -> null;
        };
    }

    // ==================================================
    // EQUIPAMENTOS E ITENS INICIAIS
    // ==================================================

    private void fornecerItensIniciais() {

        Item armaInicial;

        if (jogador instanceof Guerreiro) {

            armaInicial = new Lança();

        } else if (jogador instanceof Barbaro) {

            armaInicial = new Clava();

        } else if (jogador instanceof Mago) {

            armaInicial = new Vara();

        } else {

            armaInicial = new Arco();
        }

        Item armaduraInicial = new Ac();

        jogador.getInventario().adicionar(armaInicial);
        jogador.getInventario().adicionar(armaduraInicial);

        jogador.usar(armaInicial);
        jogador.usar(armaduraInicial);

        jogador.getInventario().adicionar(new Pc());
        jogador.getInventario().adicionar(new Pc());
        jogador.getInventario().adicionar(new Pd());

        jogador.adicionarMoedas(100);

        System.out.println("\n=== ITENS INICIAIS ===");

        System.out.println(
                "Arma: " + armaInicial.getNome());

        System.out.println(
                "Armadura: " + armaduraInicial.getNome());

        System.out.println("2 poções de cura");
        System.out.println("1 poção de dano");
        System.out.println("100 moedas");
    }

    // ==================================================
    // CRIAÇÃO DAS MISSÕES
    // ==================================================

    private void criarMissoes() {

        // Missão introdutória
        Missao m1 = new Missao(
                "Cemitério Abandonado",
                "Elimine as criaturas que habitam o cemitério.",
                batalha
        );

        m1.adicionarInimigo(new Zumbi("Zumbi"));
        m1.adicionarInimigo(new Esqueleto("Esqueleto"));

        // Primeira missão criada pelo aluno
        Missao m2 = new Missao(
                "Caverna do Fogo",
                "O dragão e o titã despertam juntos.",
                batalha
        );

        m2.adicionarInimigo(Boss.criarBoss(0));
        m2.adicionarInimigo(Boss.criarBoss(2));

        // Segunda missão criada pelo aluno
        Missao m3 = new Missao(
                "Vale Congelado",
                "Guardiões de gelo, terra e vento "
                + "protegem a passagem.",
                batalha
        );

        m3.adicionarInimigo(Boss.criarBoss(1));
        m3.adicionarInimigo(Boss.criarBoss(4));
        m3.adicionarInimigo(Boss.criarBoss(5));

        // Terceira missão criada pelo aluno
        Missao m4 = new Missao(
                "Floresta Sombria",
                "A cobra e a sombra guardam o último caminho.",
                batalha
        );

        m4.adicionarInimigo(Boss.criarBoss(3));
        m4.adicionarInimigo(Boss.criarBoss(6));

        // Armazena as missões durante toda a aventura
        missoes = List.of(m1, m2, m3, m4);
    }

    // ==================================================
    // MENU PRINCIPAL DA AVENTURA
    // ==================================================

    private void menuAventura() {

        boolean aventurando = true;

        while (aventurando && jogador.getVida() > 0) {

            System.out.println("\n==================================");
            System.out.println("         MENU DA AVENTURA");
            System.out.println("==================================");

            System.out.println(
                    "Jogador: " + jogador.getNome());

            System.out.println(
                    "Vida: " + jogador.getVida()
                    + "/" + jogador.getVidaMaxima());

            System.out.println(
                    "Moedas: " + jogador.getMoedas());

            System.out.println(
                    "Missões concluídas: "
                    + contarMissoesConcluidas()
                    + "/" + missoes.size());

            System.out.println("\n1. Iniciar batalha livre");
            System.out.println("2. Consultar personagem");
            System.out.println("3. Consultar inventário");
            System.out.println("4. Usar ou equipar item");
            System.out.println("5. Visitar loja");
            System.out.println("6. Consultar missões");
            System.out.println("7. Voltar ao menu inicial");

            int opcao = lerOpcao(1, 7);

            switch (opcao) {

                case 1 -> menuBatalha();

                case 2 -> exibirPersonagem();

                case 3 -> exibirInventario();

                case 4 -> menuInventario();

                case 5 -> visitarLoja();

                case 6 -> consultarMissoes();

                case 7 -> {

                    System.out.println(
                            "O progresso atual será perdido.");

                    System.out.println("1. Confirmar");
                    System.out.println("2. Cancelar");

                    int confirmacao = lerOpcao(1, 2);

                    if (confirmacao == 1 || confirmacao == -1) {

                        aventurando = false;
                    }
                }

                case -1 -> aventurando = false;
            }
        }

        if (jogador.getVida() <= 0) {

            exibirGameOver();
        }
    }

    // ==================================================
    // MENU DE BATALHAS LIVRES
    // ==================================================

    private void menuBatalha() {

        System.out.println("\n=== ESCOLHA SUA BATALHA ===");

        System.out.println("1. Enfrentar um zumbi");
        System.out.println("2. Enfrentar dois zumbis");
        System.out.println("3. Enfrentar um esqueleto");
        System.out.println("4. Enfrentar um goblin");
        System.out.println("5. Enfrentar um grupo de inimigos");
        System.out.println("6. Enfrentar um chefe elemental");
        System.out.println("7. Voltar");

        int opcao = lerOpcao(1, 7);

        List<Inimigo> inimigos;

        switch (opcao) {

            case 1 -> inimigos = List.of(
                    new Zumbi("Zumbi")
            );

            case 2 -> inimigos = List.of(
                    new Zumbi("Zumbi 1"),
                    new Zumbi("Zumbi 2")
            );

            case 3 -> inimigos = List.of(
                    new Esqueleto("Esqueleto")
            );

            case 4 -> inimigos = List.of(
                    new Goblin("Goblin")
            );

            case 5 -> inimigos = List.of(
                    new Zumbi("Zumbi"),
                    new Esqueleto("Esqueleto"),
                    new Goblin("Goblin")
            );

            case 6 -> inimigos = List.of(
                    Boss.sortearBoss()
            );

            default -> {
                return;
            }
        }

        System.out.println("\n=== INICIANDO BATALHA ===");

        boolean venceu = batalha.iniciarBatalha(
                jogador, inimigos);

        if (venceu) {

            System.out.println(
                    "\nVocê sobreviveu à batalha!");

            System.out.println(
                    "Vida restante: " + jogador.getVida());

            System.out.println(
                    "Moedas acumuladas: " + jogador.getMoedas());
        }
    }

    // ==================================================
    // INFORMAÇÕES DO PERSONAGEM
    // ==================================================

    private void exibirPersonagem() {

        System.out.println("\n=== FICHA DO PERSONAGEM ===");

        System.out.println(
                "Nome: " + jogador.getNome());

        System.out.println(
                "Classe: "
                + jogador.getClass().getSimpleName());

        System.out.println(
                "Vida: " + jogador.getVida()
                + "/" + jogador.getVidaMaxima());

        System.out.println(
                "Dano base: " + jogador.getDano());

        System.out.println(
                "Dano total: " + jogador.getDanoTotal());

        System.out.println(
                "Defesa: " + jogador.getDefesa());

        System.out.println(
                "Moedas: " + jogador.getMoedas());

        System.out.println(
                "Missões concluídas: "
                + contarMissoesConcluidas()
                + "/" + missoes.size());

        System.out.println("\n=== EQUIPAMENTOS ===");

        if (jogador.getArma() != null) {

            System.out.println(
                    "Arma: " + jogador.getArma().getNome());

        } else {

            System.out.println("Arma: Nenhuma");
        }

        if (jogador.getArmadura() != null) {

            System.out.println(
                    "Armadura: "
                    + jogador.getArmadura().getNome());

        } else {

            System.out.println("Armadura: Nenhuma");
        }
    }

    // ==================================================
    // INVENTÁRIO
    // ==================================================

    private void exibirInventario() {

        System.out.println("\n=== INVENTÁRIO ===");

        jogador.getInventario().listar();
    }

    private void menuInventario() {

        List<Item> itens =
                jogador.getInventario().getItens();

        if (itens.isEmpty()) {

            System.out.println(
                    "\nSeu inventário está vazio.");

            return;
        }

        System.out.println("\n=== USAR OU EQUIPAR ITEM ===");

        for (int i = 0; i < itens.size(); i++) {

            System.out.println(
                    (i + 1) + ". "
                    + itens.get(i).getNome());
        }

        System.out.println("0. Voltar");

        int opcao = lerOpcao(0, itens.size());

        if (opcao <= 0) {
            return;
        }

        Item itemSelecionado = itens.get(opcao - 1);

        if (itemSelecionado instanceof Pd) {

            System.out.println(
                    "Este item só pode ser usado em batalha.");

            return;
        }

        if (itemSelecionado instanceof Pc
                && jogador.getVida()
                == jogador.getVidaMaxima()) {

            System.out.println(
                    "Sua vida já está cheia.");

            return;
        }

        jogador.usar(itemSelecionado);
    }

    // ==================================================
    // LOJA
    // ==================================================

    private void visitarLoja() {

        CountDownLatch fechamento =
                new CountDownLatch(1);

        try {

            SwingUtilities.invokeAndWait(() -> {

                Loja loja = new Loja(jogador);

                // Impede que o fechamento da loja
                // encerre todo o RPG
                loja.setDefaultCloseOperation(
                        JFrame.DISPOSE_ON_CLOSE);

                loja.addWindowListener(new WindowAdapter() {

                    @Override
                    public void windowClosed(WindowEvent e) {

                        fechamento.countDown();
                    }
                });

                loja.setVisible(true);
            });

            // Aguarda o fechamento da loja
            fechamento.await();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "A abertura da loja foi interrompida.");

        } catch (Exception e) {

            System.out.println(
                    "Não foi possível abrir a loja.");

            e.printStackTrace();
        }
    }

    // ==================================================
    // MENU DE MISSÕES
    // ==================================================

    private void consultarMissoes() {

        while (jogador.getVida() > 0) {

            System.out.println("\n===== MENU DE MISSÕES =====");

            for (int i = 0; i < missoes.size(); i++) {

                Missao missao = missoes.get(i);

                System.out.println(
                        (i + 1) + ". "
                        + missao.getNome()
                        + " [" + missao.getEstado() + "]");
            }

            System.out.println("0. Voltar");

            int opcao = lerOpcao(0, missoes.size());

            if (opcao <= 0) {
                return;
            }

            Missao missao = missoes.get(opcao - 1);

            // Mostra informações antes de iniciar
            missao.exibirInformacoes();

            if (missao.getEstado()
                    == Missao.Estado.CONCLUIDA) {

                System.out.println(
                        "Você já concluiu esta missão.");

                continue;
            }

            if (missao.getEstado()
                    == Missao.Estado.FRACASSADA) {

                System.out.println(
                        "Esta missão já foi encerrada.");

                continue;
            }

            System.out.println("\n1. Iniciar missão");
            System.out.println("2. Voltar");

            int confirmacao = lerOpcao(1, 2);

            if (confirmacao == -1) {
                return;
            }

            if (confirmacao == 1) {

                boolean venceu = missao.iniciar(jogador);

                System.out.println(
                        "Estado da missão: "
                        + missao.getEstado());

                if (jogador.getVida() <= 0) {
                    return;
                }

                if (venceu && todasMissoesConcluidas()) {

                    exibirCampanhaConcluida();

                    return;
                }
            }
        }
    }

    // Conta as missões concluídas
    private long contarMissoesConcluidas() {

        return missoes.stream()
                .filter(missao ->
                        missao.getEstado()
                        == Missao.Estado.CONCLUIDA)
                .count();
    }

    // Verifica se todas as missões foram concluídas
    private boolean todasMissoesConcluidas() {

        return !missoes.isEmpty()
                && contarMissoesConcluidas()
                == missoes.size();
    }

    // ==================================================
    // CONCLUSÃO DA CAMPANHA
    // ==================================================

    private void exibirCampanhaConcluida() {

        System.out.println("\n==================================");
        System.out.println("        CAMPANHA CONCLUÍDA!");
        System.out.println("==================================");

        System.out.println(
                "Parabéns, " + jogador.getNome() + "!");

        System.out.println(
                "Você concluiu todas as missões!");

        System.out.println(
                "Vida restante: " + jogador.getVida());

        System.out.println(
                "Moedas acumuladas: " + jogador.getMoedas());

        System.out.println(
                "Missões concluídas: "
                + contarMissoesConcluidas()
                + "/" + missoes.size());

        System.out.println(
                "\nVocê ainda pode participar de batalhas livres.");
    }

    // ==================================================
    // GAME OVER
    // ==================================================

    private void exibirGameOver() {

        System.out.println("\n==================================");
        System.out.println("             GAME OVER");
        System.out.println("==================================");

        System.out.println(
                jogador.getNome() + " foi derrotado.");

        System.out.println(
                "Moedas acumuladas: " + jogador.getMoedas());

        System.out.println(
                "Missões concluídas: "
                + contarMissoesConcluidas()
                + "/" + missoes.size());

        System.out.println(
                "Você retornará ao menu inicial.");
    }

    // ==================================================
    // VALIDAÇÃO DE ENTRADA
    // ==================================================

    private int lerOpcao(int minimo, int maximo) {

        while (true) {

            System.out.print("\nEscolha uma opção: ");

            if (!scanner.hasNextLine()) {
                return -1;
            }

            String entrada = scanner.nextLine().trim();

            try {

                int opcao = Integer.parseInt(entrada);

                if (opcao >= minimo && opcao <= maximo) {

                    return opcao;
                }

            } catch (NumberFormatException e) {

                // Entrada não numérica.
            }

            System.out.println(
                    "Opção inválida. Tente novamente.");
        }
    }
}

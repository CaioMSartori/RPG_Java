package com.mycompany.rpg.java.loja;

import com.mycompany.rpg.java.entidades.personagens.Personagem;
import com.mycompany.rpg.java.itens.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Objects;

public class Loja extends JFrame {

    // Personagem existente, recebido pelo construtor.
    // As moedas e o inventario sao dele: a loja nao tem saldo proprio.
    private final Personagem jogador;

    private DefaultListModel<Item> modeloLoja =
            new DefaultListModel<>();

    // Cada linha corresponde ao item de mesmo indice em
    // jogador.getInventario().getItens()
    private DefaultListModel<String> modeloInventario =
            new DefaultListModel<>();

    private JList<Item> listaLoja;
    private JList<String> listaInventario;

    private JLabel moedasLabel;
    private JLabel detalhesLabel;
    private JLabel mensagemLabel;

    public Loja(Personagem jogador) {

        this.jogador = Objects.requireNonNull(
                jogador,
                "A loja precisa de um personagem."
        );

        setTitle("Loja RPG");
        setSize(800, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ITENS DISPONÍVEIS
        modeloLoja.addElement(new Pc());
        modeloLoja.addElement(new Pm());
        modeloLoja.addElement(new Pd());

        // ARMAS (nome, preço, dano)
        modeloLoja.addElement(new Arma("Espada de Ferro", 120, 15));
        modeloLoja.addElement(new Arma("Machado de Guerra", 200, 25));

        // ARMADURAS (nome, preço, defesa)
        modeloLoja.addElement(new Armadura("Armadura de Couro", 100, 5));
        modeloLoja.addElement(new Armadura("Armadura de Ferro", 220, 12));

        // TÍTULO
        JLabel titulo = new JLabel(
                "LOJA DO AVENTUREIRO",
                JLabel.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 25));

        // MOEDAS (as do personagem)
        moedasLabel = new JLabel(
                "Moedas: " + jogador.getMoedas()
        );

        moedasLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        // LISTA DA LOJA
        listaLoja = new JList<>(modeloLoja);

        listaLoja.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        listaLoja.setFont(new Font("Arial", Font.PLAIN, 16));

        listaLoja.setCellRenderer((lista, item, indice, selecionado, foco) -> {

            JLabel label = new JLabel(
                    item.getNome() + " - " +
                    item.getPreco() + " moedas"
            );

            label.setOpaque(true);
            label.setBorder(
                    BorderFactory.createEmptyBorder(8, 8, 8, 8)
            );

            if (selecionado) {
                label.setBackground(Color.LIGHT_GRAY);
            } else {
                label.setBackground(Color.WHITE);
            }

            return label;
        });

        JScrollPane scrollLoja = new JScrollPane(listaLoja);

        // DETALHES DO ITEM
        detalhesLabel = new JLabel(
                "Escolha um item."
        );

        // BOTÃO COMPRAR
        JButton comprar = new JButton("COMPRAR ITEM");

        comprar.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        comprar.addActionListener(e -> comprarItem());

        // INVENTÁRIO
        listaInventario = new JList<>(modeloInventario);

        listaInventario.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollInventario =
                new JScrollPane(listaInventario);

        // BOTÃO VENDER
        JButton vender = new JButton("VENDER ITEM");

        vender.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        vender.addActionListener(e -> venderItem());

        // MENSAGEM
        mensagemLabel = new JLabel(
                "Bem-vindo à loja!"
        );

        // PAINEL DA LOJA
        JPanel painelLoja = new JPanel(new BorderLayout(10, 10));

        painelLoja.setBorder(
                BorderFactory.createTitledBorder("ITENS À VENDA")
        );

        painelLoja.add(scrollLoja, BorderLayout.CENTER);

        JPanel parteInferior = new JPanel(new GridLayout(2, 1, 5, 5));

        parteInferior.add(detalhesLabel);
        parteInferior.add(comprar);

        painelLoja.add(parteInferior, BorderLayout.SOUTH);

        // PAINEL DO INVENTÁRIO
        JPanel painelInventario = new JPanel(new BorderLayout(10, 10));

        painelInventario.setBorder(
                BorderFactory.createTitledBorder("ITEM COMPRADO / INVENTÁRIO")
        );

        painelInventario.add(
                scrollInventario,
                BorderLayout.CENTER
        );

        painelInventario.add(vender, BorderLayout.SOUTH);

        // SELEÇÃO DO ITEM
        listaLoja.addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                Item item = listaLoja.getSelectedValue();

                mostrarDetalhes(item);
            }
        });

        // PAINEL SUPERIOR
        JPanel superior = new JPanel(new GridLayout(2, 1));

        superior.add(titulo);
        superior.add(moedasLabel);

        // PAINEL CENTRAL
        JPanel centro = new JPanel(new GridLayout(1, 2, 15, 15));

        centro.add(painelLoja);
        centro.add(painelInventario);

        // TELA PRINCIPAL
        setLayout(new BorderLayout(10, 10));

        add(superior, BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
        add(mensagemLabel, BorderLayout.SOUTH);

        atualizarInventario();
    }

    // MOSTRAR DETALHES
    private void mostrarDetalhes(Item item) {

        if (item == null) {
            detalhesLabel.setText("Escolha um item.");
            return;
        }

        String detalhes = item.getNome();

        detalhes += " | Preço: " + item.getPreco();

        if (item instanceof Pc) {

            detalhes += " | Cura: " +
                    ((Pc) item).getCura();

        } else if (item instanceof Pm) {

            detalhes += " | Mana: " +
                    ((Pm) item).getMana();

        } else if (item instanceof Pd) {

            detalhes += " | Dano: " +
                    ((Pd) item).getDano();

        } else if (item instanceof Arma) {

            detalhes += " | Dano: " +
                    ((Arma) item).getDano();

        } else if (item instanceof Armadura) {

            detalhes += " | Defesa: " +
                    ((Armadura) item).getDefesa();
        }

        detalhesLabel.setText(detalhes);
    }

    // BOTÃO COMPRAR: compra o item selecionado na loja
    private void comprarItem() {

        comprar(listaLoja.getSelectedValue());
    }

    // BOTÃO VENDER: vende o item selecionado no inventário
    private void venderItem() {

        List<Item> itens = jogador.getInventario().getItens();

        int indice = listaInventario.getSelectedIndex();

        // Com o inventário vazio, a única linha da lista é o
        // aviso "Inventário vazio", que não corresponde a um item
        Item item = null;

        if (indice >= 0 && indice < itens.size()) {
            item = itens.get(indice);
        }

        vender(item);
    }

    // COMPRAR ITEM
    // Devolve true se a compra foi feita. A mensagem da tela já
    // explica o motivo quando devolve false.
    boolean comprar(Item item) {

        if (item == null) {

            mensagemLabel.setText(
                    "Selecione um item primeiro!"
            );

            return false;
        }

        if (!modeloLoja.contains(item)) {

            mensagemLabel.setText(
                    "Esse item não está à venda!"
            );

            return false;
        }

        if (jogador.getMoedas() < item.getPreco()) {

            mensagemLabel.setText(
                    "Você não possui moedas suficientes!"
            );

            return false;
        }

        if (jogador.getInventario().estaCheio()) {

            mensagemLabel.setText(
                    "Seu inventário está cheio!"
            );

            return false;
        }

        if (!jogador.gastarMoedas(item.getPreco())) {

            mensagemLabel.setText(
                    "Você não possui moedas suficientes!"
            );

            return false;
        }

        if (!jogador.getInventario().adicionar(item)) {

            // Não coube no inventário: devolve as moedas
            jogador.adicionarMoedas(item.getPreco());

            mensagemLabel.setText(
                    "Não foi possível guardar o item!"
            );

            return false;
        }

        modeloLoja.removeElement(item);

        atualizarMoedas();

        mensagemLabel.setText(
                "ITEM COMPRADO: " + item.getNome()
        );

        atualizarInventario();

        detalhesLabel.setText(
                "Compra realizada com sucesso!"
        );

        return true;
    }

    // VENDER ITEM
    // Devolve true se a venda foi feita. O item vendido volta
    // para a lista de itens à venda.
    boolean vender(Item item) {

        if (item == null) {

            mensagemLabel.setText(
                    "Selecione um item do inventário primeiro!"
            );

            return false;
        }

        if (!jogador.getInventario().remover(item)) {

            mensagemLabel.setText(
                    "Esse item não está no seu inventário!"
            );

            return false;
        }

        int valor = precoDeVenda(item);

        jogador.adicionarMoedas(valor);

        modeloLoja.addElement(item);

        atualizarMoedas();

        mensagemLabel.setText(
                "ITEM VENDIDO: " + item.getNome() +
                " (+" + valor + " moedas)"
        );

        atualizarInventario();

        detalhesLabel.setText(
                "Venda realizada com sucesso!"
        );

        return true;
    }

    // A loja paga metade do preço do item
    private int precoDeVenda(Item item) {

        return item.getPreco() / 2;
    }

    // ATUALIZAR MOEDAS
    private void atualizarMoedas() {

        moedasLabel.setText(
                "Moedas: " + jogador.getMoedas()
        );
    }

    // ATUALIZAR INVENTÁRIO
    private void atualizarInventario() {

        modeloInventario.clear();

        for (Item item :
                jogador.getInventario().getItens()) {

            modeloInventario.addElement(
                    item.getNome() + " - venda: " +
                    precoDeVenda(item) + " moedas"
            );
        }

        if (modeloInventario.isEmpty()) {

            modeloInventario.addElement(
                    "Inventário vazio"
            );
        }
    }
}
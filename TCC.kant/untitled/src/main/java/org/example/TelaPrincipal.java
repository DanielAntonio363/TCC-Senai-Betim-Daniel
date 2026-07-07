package org.example;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    private final Color FUNDO = new Color(240, 242, 245);
    private final Color AZUL = new Color(52, 152, 219);
    private final Color AZUL_ESCURO = new Color(41, 128, 185);
    private final Color BRANCO = Color.WHITE;

    public TelaPrincipal() {

        setTitle("Kantine - Gestão Enxuta");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(FUNDO);

        // Título
        JPanel topo = new JPanel();
        topo.setBackground(FUNDO);
        topo.setBorder(new EmptyBorder(25, 20, 20, 20));

        JLabel titulo = new JLabel("KANTINE");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 30));
        titulo.setForeground(new Color(44, 62, 80));

        JLabel subtitulo = new JLabel("Sistema de Gestão Enxuta");
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitulo.setForeground(Color.GRAY);

        topo.setLayout(new GridLayout(2,1));
        topo.add(titulo);
        topo.add(subtitulo);

        painel.add(topo, BorderLayout.NORTH);

        // Botões
        JPanel centro = new JPanel();
        centro.setBackground(FUNDO);
        centro.setBorder(new EmptyBorder(10,150,30,150));
        centro.setLayout(new GridLayout(5,1,0,15));

        JButton estoque = criarBotao("Controle de Estoque");
        JButton pcp = criarBotao("Planejamento (PCP)");
        JButton kanban = criarBotao("Kanban");
        JButton desperdicio = criarBotao("Controle de Desperdício");
        JButton pop = criarBotao("POP");

        centro.add(estoque);
        centro.add(pcp);
        centro.add(kanban);
        centro.add(desperdicio);
        centro.add(pop);

        painel.add(centro, BorderLayout.CENTER);

        JLabel rodape = new JLabel("Projeto Integrador - SENAI", SwingConstants.CENTER);
        rodape.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        rodape.setBorder(new EmptyBorder(10,10,20,10));
        painel.add(rodape, BorderLayout.SOUTH);

        // Ações
        estoque.addActionListener(e -> new TelaEstoque());
        pcp.addActionListener(e -> new TelaPCP());
        kanban.addActionListener(e -> new TelaKanban());
        desperdicio.addActionListener(e -> new TelaControledeDisperdicio());
        pop.addActionListener(e -> new TelaPOP());

        add(painel);

        setVisible(true);
    }

    private JButton criarBotao(String texto){

        JButton botao = new JButton(texto);

        botao.setFont(new Font("Segoe UI",Font.BOLD,15));
        botao.setBackground(AZUL);
        botao.setForeground(BRANCO);

        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createEmptyBorder(12,20,12,20));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

        botao.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent evt) {
                botao.setBackground(AZUL_ESCURO);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                botao.setBackground(AZUL);
            }

        });

        return botao;

    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TelaPrincipal::new);
    }

}

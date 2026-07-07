package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaPCP extends JFrame {

    public TelaPCP() {

        setTitle("Planejamento e Controle da Produção (PCP)");
        setSize(850,550);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new BorderLayout());


        JPanel formulario = new JPanel(new GridLayout(6,2,10,10));
        formulario.setBorder(BorderFactory.createTitledBorder("Planejamento Semanal"));

        JLabel lblDia = new JLabel("Dia da Semana:");
        JComboBox<String> cbDia = new JComboBox<>();

        cbDia.addItem("Segunda");
        cbDia.addItem("Terça");
        cbDia.addItem("Quarta");
        cbDia.addItem("Quinta");
        cbDia.addItem("Sexta");

        JLabel lblCardapio = new JLabel("Cardápio:");
        JTextField txtCardapio = new JTextField();

        JLabel lblPrevisto = new JLabel("Refeições Previstas:");
        JTextField txtPrevisto = new JTextField();

        JLabel lblProduzido = new JLabel("Refeições Produzidas:");
        JTextField txtProduzido = new JTextField();

        JLabel lblResponsavel = new JLabel("Responsável:");
        JTextField txtResponsavel = new JTextField();

        JLabel lblObservacao = new JLabel("Observação:");
        JTextField txtObservacao = new JTextField();

        formulario.add(lblDia);
        formulario.add(cbDia);

        formulario.add(lblCardapio);
        formulario.add(txtCardapio);

        formulario.add(lblPrevisto);
        formulario.add(txtPrevisto);

        formulario.add(lblProduzido);
        formulario.add(txtProduzido);

        formulario.add(lblResponsavel);
        formulario.add(txtResponsavel);

        formulario.add(lblObservacao);
        formulario.add(txtObservacao);

        painel.add(formulario, BorderLayout.NORTH);

        // Tabela
        String[] colunas = {
                "Dia",
                "Cardápio",
                "Previsto",
                "Produzido",
                "Responsável",
                "Observação"
        };

        DefaultTableModel modelo = new DefaultTableModel(colunas,0);

        JTable tabela = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tabela);

        painel.add(scroll, BorderLayout.CENTER);


        JPanel botoes = new JPanel();

        JButton btnAdicionar = new JButton("Adicionar");
        JButton btnExcluir = new JButton("Excluir");
        JButton btnLimpar = new JButton("Limpar");
        JButton btnFechar = new JButton("Fechar");

        botoes.add(btnAdicionar);
        botoes.add(btnExcluir);
        botoes.add(btnLimpar);
        botoes.add(btnFechar);

        painel.add(botoes, BorderLayout.SOUTH);


        btnAdicionar.addActionListener(e -> {

            modelo.addRow(new Object[]{
                    cbDia.getSelectedItem(),
                    txtCardapio.getText(),
                    txtPrevisto.getText(),
                    txtProduzido.getText(),
                    txtResponsavel.getText(),
                    txtObservacao.getText()
            });

            txtCardapio.setText("");
            txtPrevisto.setText("");
            txtProduzido.setText("");
            txtResponsavel.setText("");
            txtObservacao.setText("");

            txtCardapio.requestFocus();

        });


        btnExcluir.addActionListener(e -> {

            int linha = tabela.getSelectedRow();

            if(linha != -1){
                modelo.removeRow(linha);
            }else{
                JOptionPane.showMessageDialog(null,"Selecione um registro.");
            }

        });


        btnLimpar.addActionListener(e -> {

            txtCardapio.setText("");
            txtPrevisto.setText("");
            txtProduzido.setText("");
            txtResponsavel.setText("");
            txtObservacao.setText("");

        });


        btnFechar.addActionListener(e -> dispose());

        add(painel);

        setVisible(true);
    }
}
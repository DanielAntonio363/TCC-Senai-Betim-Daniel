package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaPOP extends JFrame {

    public TelaPOP() {

        setTitle("POP - Procedimento Operacional Padrão");
        setSize(850,500);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new BorderLayout());


        JPanel formulario = new JPanel(new GridLayout(3,2,10,10));
        formulario.setBorder(BorderFactory.createTitledBorder("Cadastro de POP"));

        JLabel lblProcedimento = new JLabel("Procedimento:");
        JTextField txtProcedimento = new JTextField();

        JLabel lblResponsavel = new JLabel("Responsável:");
        JTextField txtResponsavel = new JTextField();

        JLabel lblDescricao = new JLabel("Descrição:");
        JTextField txtDescricao = new JTextField();

        formulario.add(lblProcedimento);
        formulario.add(txtProcedimento);

        formulario.add(lblResponsavel);
        formulario.add(txtResponsavel);

        formulario.add(lblDescricao);
        formulario.add(txtDescricao);

        painel.add(formulario, BorderLayout.NORTH);


        String[] colunas = {
                "Procedimento",
                "Responsável",
                "Descrição"
        };

        DefaultTableModel modelo = new DefaultTableModel(colunas,0);

        JTable tabela = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tabela);

        painel.add(scroll, BorderLayout.CENTER);

        // Botões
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

        // Adicionar
        btnAdicionar.addActionListener(e -> {

            modelo.addRow(new Object[]{
                    txtProcedimento.getText(),
                    txtResponsavel.getText(),
                    txtDescricao.getText()
            });

            txtProcedimento.setText("");
            txtResponsavel.setText("");
            txtDescricao.setText("");

            txtProcedimento.requestFocus();

        });

        // Excluir
        btnExcluir.addActionListener(e -> {

            int linha = tabela.getSelectedRow();

            if (linha != -1) {
                modelo.removeRow(linha);
            } else {
                JOptionPane.showMessageDialog(null,
                        "Selecione um procedimento.");
            }

        });

        // Limpar
        btnLimpar.addActionListener(e -> {

            txtProcedimento.setText("");
            txtResponsavel.setText("");
            txtDescricao.setText("");

            txtProcedimento.requestFocus();

        });

        // Fechar
        btnFechar.addActionListener(e -> dispose());

        add(painel);

        setVisible(true);
    }
}

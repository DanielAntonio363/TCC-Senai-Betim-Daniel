package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaControledeDisperdicio extends JFrame {

    public TelaControledeDisperdicio() {

        setTitle("Controle de Desperdício");
        setSize(800,500);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new BorderLayout());

        // Formulário
        JPanel formulario = new JPanel(new GridLayout(3,2,10,10));
        formulario.setBorder(BorderFactory.createTitledBorder("Registro de Desperdício"));

        JLabel lblProduto = new JLabel("Produto:");
        JTextField txtProduto = new JTextField();

        JLabel lblQuantidade = new JLabel("Quantidade:");
        JTextField txtQuantidade = new JTextField();

        JLabel lblMotivo = new JLabel("Motivo:");
        JTextField txtMotivo = new JTextField();

        formulario.add(lblProduto);
        formulario.add(txtProduto);

        formulario.add(lblQuantidade);
        formulario.add(txtQuantidade);

        formulario.add(lblMotivo);
        formulario.add(txtMotivo);

        painel.add(formulario, BorderLayout.NORTH);

        // Tabela
        String[] colunas = {
                "Produto",
                "Quantidade",
                "Motivo"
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
                    txtProduto.getText(),
                    txtQuantidade.getText(),
                    txtMotivo.getText()
            });

            txtProduto.setText("");
            txtQuantidade.setText("");
            txtMotivo.setText("");

            txtProduto.requestFocus();

        });

        // Excluir
        btnExcluir.addActionListener(e -> {

            int linha = tabela.getSelectedRow();

            if(linha != -1){
                modelo.removeRow(linha);
            }else{
                JOptionPane.showMessageDialog(null,
                        "Selecione um registro.");
            }

        });

        // Limpar
        btnLimpar.addActionListener(e -> {

            txtProduto.setText("");
            txtQuantidade.setText("");
            txtMotivo.setText("");

            txtProduto.requestFocus();

        });

        // Fechar
        btnFechar.addActionListener(e -> dispose());

        add(painel);

        setVisible(true);
    }
}

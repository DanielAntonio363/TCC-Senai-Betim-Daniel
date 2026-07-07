package org.example.banco;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL = "jdbc:mysql://localhost:3306/Kantine";
    private static final String USUARIO = "root";
    private static final String SENHA = "root";

    public static Connection conectar() {

        try {

            Connection con = DriverManager.getConnection(URL, USUARIO, SENHA);
            System.out.println("Conectado com sucesso!");
            return con;

        } catch (SQLException e) {

            e.printStackTrace();
            return null;
        }

    }

}
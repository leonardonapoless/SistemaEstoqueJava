package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Conexao {
	// String para usar no PC da faculdade:
//	 private static String Url = "jdbc:sqlserver://10.109.8.9:1433;databaseName=DA123_Exerc_G11;user=DA123_Exerc_G11;password=;encrypt=false;trustServerCertificate=true;loginTimeout=30;";
	
	private static String Url = "jdbc:sqlserver://localhost:1433;databaseName=DA123_Exerc_G11;integratedSecurity=true;encrypt=false;trustServerCertificate=true;loginTimeout=30;";

	public static Connection conexao; // Conecta com o banco

	public static void conectar() { // Efetua a conexao
		try {
			// Conexao com o banco
			conexao = DriverManager.getConnection(Url);
			// JOptionPane.showMessageDialog(null, "Conexao realizada com sucesso!");
		} catch (SQLException ex) {
			ex.printStackTrace();
		}
	}

	public static void desconectar() { // Fecha a conexao
		try {
			conexao.close(); // Fechar conexao
			// JOptionPane.showMessageDialog(null, "Conexao fechada com sucesso!");
		} catch (SQLException ex) {
			// JOptionPane.showMessageDialog(null, "Erro ao fechar a conexao!\nERRO: " + ex.getMessage());
		}
	}
}

/*

DOCUMENTAÇÃO


A classe Conexao é responsável por gerenciar a conexão com o banco de dados SQL Server via JDBC.
Implementa métodos estáticos para estabelecer e encerrar a comunicação com a base de dados.

Estrutura e Métodos:
 - Atributos: 
 - Url (String): String de conexão contendo os parâmetros de localização (host e porta), nome do banco de dados, segurança integrada e tempos limite.
 - (Linha 26) conexao (Connection): Objeto que armazena a sessão ativa de conexão com o banco de dados.
 - Métodos: 
 - (Linha 16) conectar (): Estabelece a conexão com o banco de dados por meio do DriverManager utilizando a URL configurada. Em caso de falha, captura e imprime o rastreamento da pilha de erro (SQLException).
 - (Linha 26) desconectar (): Encerra a conexão ativa liberando os recursos associados. Trata eventuais exceções de encerramento de sessão.
*/




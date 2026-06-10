package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Produto;

public class ProdutoDAO {

	private Connection conn;

	public ProdutoDAO(Connection conn) {
		this.conn = conn;
	}

	public void inserir(Produto produto) throws SQLException {
		String sql = "INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES (?, ?, ?, ?, ?)";
		PreparedStatement stmt = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS);
		stmt.setString(1, produto.getNomeProduto());
		stmt.setInt(2, produto.getIdFornecedor());
		stmt.setInt(3, produto.getQuantAtual());
		stmt.setFloat(4, produto.getVlrUnitario());
		stmt.setInt(5, produto.getIdCat());
		stmt.executeUpdate();

		ResultSet rs = stmt.getGeneratedKeys();
		if (rs.next()) {
			produto.setIdProduto(rs.getInt(1));
		}
		rs.close();
		stmt.close();
	}

	public void atualizar(Produto produto) throws SQLException {
		String sql = "UPDATE PRODUTOS SET nome = ?, quant_atual = ?, vlr_unitario = ? WHERE id_produto = ?";
		PreparedStatement stmt = conn.prepareStatement(sql);
		stmt.setString(1, produto.getNomeProduto());
		stmt.setInt(2, produto.getQuantAtual());
		stmt.setFloat(3, produto.getVlrUnitario());
		stmt.setInt(4, produto.getIdProduto());
		stmt.executeUpdate();
		stmt.close();
	}

	public List<Produto> listar() throws SQLException {
		List<Produto> lista = new ArrayList<>();
		String sql = "SELECT * FROM PRODUTOS ORDER BY id_produto ASC";
		PreparedStatement stmt = conn.prepareStatement(sql);
		ResultSet rs = stmt.executeQuery();

		while (rs.next()) {
			Produto p = new Produto(
					rs.getInt("id_produto"),
					rs.getString("nome"),
					rs.getInt("id_fornecedor"),
					rs.getInt("quant_atual"),
					rs.getFloat("vlr_unitario"),
					rs.getInt("id_categoria")
			);
			lista.add(p);
		}
		rs.close();
		stmt.close();
		return lista;
	}

	public void deletar(int idProduto) throws SQLException {
		String sql = "DELETE FROM PRODUTOS WHERE id_produto = ?";
		PreparedStatement stmt = conn.prepareStatement(sql);
		stmt.setInt(1, idProduto);
		stmt.executeUpdate();
		stmt.close();
	}
}

/*

DOCUMENTAÇÃO


A classe ProdutoDAO gerencia o acesso aos dados da tabela PRODUTOS no banco de dados.

Atributos:
 - (Linha 15) conn : Connection - Referência para a conexão ativa com o banco de dados.

Métodos:
 - ProdutoDAO(Connection (Linha 15) conn ): Construtor da classe que inicializa a conexão ativa.
 - (Linha 19) inserir (Produto Produto): Insere um novo produto na tabela PRODUTOS, recuperando o identificador gerado automaticamente e atualizando o correspondente objeto.
 - (Linha 37) atualizar (Produto Produto): Atualiza os dados de nome, quantidade atual e valor unitário de um produto existente no banco de dados com base em seu identificador.
 - (Linha 48) listar (): Consulta e retorna uma lista contendo todos os produtos cadastrados, ordenados crescentemente pelo identificador.
 - (Linha 70) deletar (int (Linha 70) idProduto ): Remove do banco de dados o registro do produto correspondente ao identificador informado.
*/





package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Categoria;

public class categoriaDAO {
	private Connection conn;

	public categoriaDAO(Connection conn) {
		this.conn = conn;
	}

	public void inserir(Categoria categoria) throws SQLException {
		String sql = "INSERT INTO CATEGORIA (CATEGORIA) Values(?)";

		PreparedStatement stmt = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS);
		stmt.setString(1, categoria.getNomeCategoria());
		
		stmt.executeUpdate();
		
		ResultSet rs = stmt.getGeneratedKeys();
		if (rs.next()) {
			categoria.setId_Categoria(rs.getInt(1));
		}
		rs.close();
		stmt.close();
	}

    public List<Categoria> listarTodos() throws SQLException {
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT * FROM CATEGORIA ORDER BY ID_CATEGORIA ASC";
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();
        
        while (rs.next()) {
            Categoria c = new Categoria(rs.getInt("ID_CATEGORIA"), rs.getString("CATEGORIA"));
            lista.add(c);
        }
        
        rs.close();
        stmt.close();
        return lista;
    }

    public void atualizar(Categoria categoria) throws SQLException {
        String sql = "UPDATE CATEGORIA SET CATEGORIA = ? WHERE ID_CATEGORIA = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, categoria.getNomeCategoria());
        stmt.setInt(2, categoria.getId_Categoria());
        stmt.executeUpdate();
        stmt.close();
    }

    public void deletar(int idCategoria) throws SQLException {
        String sql = "DELETE FROM CATEGORIA WHERE ID_CATEGORIA = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, idCategoria);
        stmt.executeUpdate();
        stmt.close();
    }
}

/*

DOCUMENTAÇÃO


A classe categoriaDAO gerencia o acesso aos dados da tabela CATEGORIA no banco de dados.

Atributos:
 - (Linha 15) conn : Connection - Referência para a conexão ativa com o banco de dados.

Métodos:
 - (Linha 15) categoriaDAO (Connection (Linha 15) conn ): Construtor da classe que inicializa a conexão ativa.
 - (Linha 19) inserir (Categoria Categoria): Realiza a inserção de um novo registro na tabela CATEGORIA, recuperando o identificador gerado automaticamente e atualizando o objeto correspondente.
 - (Linha 35) listarTodos (): Retorna uma lista de objetos Categoria com todos os registros ordenados de forma crescente por identificador.
 - (Linha 51) atualizar (Categoria Categoria): Atualiza os dados de uma categoria com base em seu identificador.
 - (Linha 60) deletar (int (Linha 60) idCategoria ): Exclui um registro da tabela CATEGORIA a partir do identificador informado.
*/




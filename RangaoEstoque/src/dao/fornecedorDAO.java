package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Fornecedor;

public class fornecedorDAO {

	private Connection conn;

	public fornecedorDAO(Connection conn) {
		this.conn = conn;
	}

	public void inserir(Fornecedor fornecedor) throws SQLException {
		String sql = "INSERT INTO fornecedor (fornecedor) Values(?)";

		PreparedStatement stmt = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS);
		stmt.setString(1, fornecedor.getNomeFornecedor());

		stmt.executeUpdate();

		java.sql.ResultSet rs = stmt.getGeneratedKeys();
		if (rs.next()) {
			fornecedor.setId_Fornecedor(rs.getInt(1));
		}
		rs.close();
		stmt.close();
	}

    public List<Fornecedor> listarTodos() throws SQLException {
        List<Fornecedor> lista = new ArrayList<>();
        String sql = "SELECT * FROM FORNECEDOR ORDER BY ID_FORNECEDOR ASC";
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();
        
        while (rs.next()) {
            Fornecedor f = new Fornecedor(rs.getString("FORNECEDOR"));
            f.setId_Fornecedor(rs.getInt("ID_FORNECEDOR"));
            lista.add(f);
        }
        
        rs.close();
        stmt.close();
        return lista;
    }

    public void atualizar(Fornecedor fornecedor) throws SQLException {
        String sql = "UPDATE FORNECEDOR SET FORNECEDOR = ? WHERE ID_FORNECEDOR = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, fornecedor.getNomeFornecedor());
        stmt.setInt(2, fornecedor.getId_Fornecedor());
        stmt.executeUpdate();
        stmt.close();
    }

    public void deletar(int idFornecedor) throws SQLException {
        String sql = "DELETE FROM FORNECEDOR WHERE ID_FORNECEDOR = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, idFornecedor);
        stmt.executeUpdate();
        stmt.close();
    }
}

/*

DOCUMENTAÇÃO


A classe fornecedorDAO gerencia o acesso aos dados da tabela FORNECEDOR no banco de dados.

Atributos:
 - (Linha 15) conn : Connection - Referência para a conexão ativa com o banco de dados.

Métodos:
 - (Linha 15) fornecedorDAO (Connection (Linha 15) conn ): Construtor da classe que inicializa a conexão ativa.
 - (Linha 19) inserir (Fornecedor Fornecedor): Insere um novo fornecedor na tabela FORNECEDOR, recuperando o identificador gerado automaticamente e atualizando o correspondente objeto.
 - (Linha 35) listarTodos (): Consulta e retorna uma lista de todos os fornecedores cadastrados, ordenados crescentemente pelo identificador.
 - (Linha 52) atualizar (Fornecedor Fornecedor): Atualiza o nome de um fornecedor existente no banco de dados com base em seu identificador.
 - (Linha 61) deletar (int (Linha 61) idFornecedor ): Exclui do banco de dados o registro do fornecedor correspondente ao identificador informado.
*/





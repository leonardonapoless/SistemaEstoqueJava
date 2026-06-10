package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Pedido;

public class pedidoDAO {

    private Connection conn;

    public pedidoDAO(Connection conn) {
        this.conn = conn;
    }

    public Pedido inserir(Pedido pedido) throws SQLException {
        String sql = "INSERT INTO PEDIDOS (status_pedido, data_pedido) VALUES (?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        
        stmt.setString(1, pedido.getStatus_Pedido());
        stmt.setDate(2, pedido.getData_Pedido());
        stmt.executeUpdate();
        
        ResultSet rs = stmt.getGeneratedKeys();
        if (rs.next()) {
            pedido.setId_Pedidos(rs.getInt(1));
        }
        rs.close();
        stmt.close();
        
        return pedido; 
    }

    public List<Pedido> listarTodos() throws SQLException {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM PEDIDOS ORDER BY id_pedido ASC";
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();
        
        while (rs.next()) {
            Pedido p = new Pedido(
                rs.getInt("id_pedido"),
                rs.getString("status_pedido"),
                rs.getDate("data_pedido")
            );
            lista.add(p);
        }
        
        rs.close();
        stmt.close();
        return lista;
    }

    public void atualizar(Pedido pedido) throws SQLException {
        String sql = "UPDATE PEDIDOS SET status_pedido = ?, data_pedido = ? WHERE id_pedido = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, pedido.getStatus_Pedido());
        stmt.setDate(2, pedido.getData_Pedido());
        stmt.setInt(3, pedido.getId_Pedidos());
        stmt.executeUpdate();
        stmt.close();
    }

    public void deletar(int idPedido) throws SQLException {
        // Verifica se o pedido é pendente antes de excluir
        String sqlCheck = "SELECT status_pedido FROM PEDIDOS WHERE id_pedido = ?";
        PreparedStatement stmtCheck = conn.prepareStatement(sqlCheck);
        stmtCheck.setInt(1, idPedido);
        ResultSet rsCheck = stmtCheck.executeQuery();
        
        if (rsCheck.next()) {
            String status = rsCheck.getString("status_pedido").trim();
            boolean isPendente = "pendente".equalsIgnoreCase(status)
                              || "P".equalsIgnoreCase(status)
                              || "A".equalsIgnoreCase(status);
            if (!isPendente) {
                rsCheck.close();
                stmtCheck.close();
                throw new SQLException("Apenas pedidos com status 'pendente' podem ser excluídos.");
            }
        }
        rsCheck.close();
        stmtCheck.close();

        // Deleta os detalhes do pedido primeiro (FK)
        String sqlDetalhes = "DELETE FROM DETALHE_PEDIDO WHERE id_pedido = ?";
        PreparedStatement stmtDetalhes = conn.prepareStatement(sqlDetalhes);
        stmtDetalhes.setInt(1, idPedido);
        stmtDetalhes.executeUpdate();
        stmtDetalhes.close();

        // Agora deleta o pedido em si
        String sql = "DELETE FROM PEDIDOS WHERE id_pedido = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, idPedido);
        stmt.executeUpdate();
        stmt.close();
    }
}

/*

DOCUMENTAÇÃO


A classe pedidoDAO gerencia o acesso aos dados da tabela PEDIDOS no banco de dados.

Atributos:
 - (Linha 16) conn : Connection - Referência para a conexão ativa com o banco de dados.

Métodos:
 - (Linha 16) pedidoDAO (Connection (Linha 16) conn ): Construtor da classe que inicializa a conexão ativa.
 - (Linha 20) inserir (Pedido Pedido): Insere um novo pedido na tabela PEDIDOS, atualizando o objeto com o identificador gerado e retornando o objeto correspondente.
 - (Linha 38) listarTodos (): Consulta e retorna uma lista de todos os pedidos cadastrados, ordenados crescentemente pelo identificador.
 - (Linha 58) atualizar (Pedido Pedido): Atualiza o status e a data de um pedido existente com base em seu identificador.
 - (Linha 68) deletar (int (Linha 68) idPedido ): Realiza a exclusão de um pedido. O método verifica previamente se o status do pedido permite a exclusão (pendente, 'P' ou 'A'). Caso permitido, remove primeiro os registros dependentes na tabela DETALHE_PEDIDO (chave estrangeira) e em seguida o registro correspondente na tabela PEDIDOS.
*/




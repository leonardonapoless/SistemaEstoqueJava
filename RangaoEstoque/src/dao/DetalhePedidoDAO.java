package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import model.DetalhePedido;

public class DetalhePedidoDAO {

    private Connection conn;

    public DetalhePedidoDAO(Connection conn) {
        this.conn = conn;
    }

    public void inserir(DetalhePedido detalhe) throws SQLException {
        String sql = "INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (?, ?, ?, ?)";

        PreparedStatement stmt = conn.prepareStatement(sql);
        
        stmt.setInt(1, detalhe.getId_Pedidos());
        stmt.setInt(2, detalhe.getId_ProdutoDT());
        stmt.setInt(3, detalhe.getQuant_pedido());
        stmt.setDouble(4, detalhe.getPrec_atual());

        stmt.executeUpdate();
        stmt.close();
    }

    public java.util.List<DetalhePedido> listarPorPedido(int idPedido) throws SQLException {
        java.util.List<DetalhePedido> lista = new java.util.ArrayList<>();
        String sql = "SELECT * FROM DETALHE_PEDIDO WHERE id_pedido = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, idPedido);
        java.sql.ResultSet rs = stmt.executeQuery();
        
        while (rs.next()) {
            DetalhePedido dp = new DetalhePedido(
                rs.getInt("id_pedido"),
                "A", 
                null,
                rs.getInt("id_produto"),
                rs.getInt("id_pedido"),
                rs.getInt("quant_pedido"),
                rs.getDouble("prec_atual"),
                0
            );
            lista.add(dp);
        }
        
        rs.close();
        stmt.close();
        return lista;
    }
}

/*

DOCUMENTAÇÃO


A classe DetalhePedidoDAO gerencia o acesso aos dados da tabela DETALHE_PEDIDO no banco de dados.

Atributos:
 - (Linha 12) conn : Connection - Referência para a conexão ativa com o banco de dados.

Métodos:
 - DetalhePedidoDAO(Connection (Linha 12) conn ): Construtor da classe que inicializa a conexão ativa.
 - (Linha 16) inserir (DetalhePedido (Linha 16) detalhe ): Insere um novo registro de item na tabela DETALHE_PEDIDO associado a um pedido.
 - (Linha 30) listarPorPedido (int (Linha 30) idPedido ): Consulta e retorna uma lista contendo os itens associados a um identificador de pedido específico.
*/




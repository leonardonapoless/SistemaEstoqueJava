package controller;

import view.suporte.*;

import dao.DetalhePedidoDAO;
import javafx.scene.control.Alert;

import model.Conexao;
import model.DetalhePedido;

public class DetalhePedidoController {

    private DetalhePedidoDAO dao;
    private DetalhePedido detalhePedido;

    public DetalhePedidoController(DetalhePedido detalhePedido) {
        this.detalhePedido = detalhePedido;
    }

    public void salvarDetalhePedido() {
        try {
            Conexao.conectar();
            dao = new DetalhePedidoDAO(Conexao.conexao);
            dao.inserir(detalhePedido);
        } catch (Exception e) {
            // e.printStackTrace();
            Alert alert = AlertUtils.criarAlerta(Alert.AlertType.ERROR);
            alert.setContentText("Erro ao salvar detalhe do pedido: " + e.getMessage());
            alert.show();
        } finally {
            Conexao.desconectar();
        }
    }
}

/*

DOCUMENTAÇÃO


A classe DetalhePedidoController é responsável pelo controle lógico e
persistência dos itens que compõem um pedido (detalhes do pedido).

Estrutura e Atributos:
 - (Linha 13) dao : Instância de DetalhePedidoDAO que realiza as operações no banco de dados.
 - (Linha 16) detalhePedido : Objeto do modelo DetalhePedido a ser persistido.

Métodos principais:
 - DetalhePedidoController(DetalhePedido DetalhePedido): Construtor que recebe a instância de DetalhePedido para manipulação.
 - (Linha 20) salvarDetalhePedido (): Gerencia a conexão com o banco de dados e executa a inserção do item do pedido. Se ocorrer um erro durante a inserção, exibe um alerta de erro na interface do usuário. Garante o fechamento da conexão no bloco finally.
*/





package controller;

import view.suporte.*;

import dao.pedidoDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;

import model.Conexao;
import model.Pedido;

public class pedidoController {
	private pedidoDAO dao;
	private Pedido pedido;
	
	public pedidoController(Pedido pedido) {
		this.pedido = pedido;
	}

	@FXML
	public void salvarPedido() {
		try {
			Conexao.conectar();
			dao = new pedidoDAO(Conexao.conexao);
			dao.inserir(pedido);
		} catch (Exception e) {
			// e.printStackTrace();
		} finally {
			Conexao.desconectar();
		}
	}
	

}

/*

DOCUMENTAÇÃO


A classe pedidoController gerencia a persistência de registros da entidade
Pedido, atuando como elo entre as ações da interface e a camada de acesso a dados.

Estrutura e Atributos:
 - (Linha 13) dao : Instância de pedidoDAO para comunicação com a base de dados.
 - (Linha 16) pedido : Objeto do modelo Pedido correspondente aos dados que serão inseridos.

Métodos principais:
 - (Linha 16) pedidoController (Pedido Pedido): Construtor que recebe a entidade Pedido a ser manipulada.
 - (Linha 21) salvarPedido (): Estabelece a conexão com o banco de dados, cria o objeto de acesso a dados (DAO), realiza a inserção do pedido no banco de dados e encerra a conexão no bloco finally.
*/






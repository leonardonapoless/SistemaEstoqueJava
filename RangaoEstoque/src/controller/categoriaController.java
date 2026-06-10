package controller;

import view.suporte.*;

import dao.categoriaDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;

import model.Conexao;
import model.Categoria;

public class categoriaController {
		private categoriaDAO dao;
		private Categoria categoria;

		public categoriaController(Categoria categoria) {
			this.categoria = categoria;
		}

		@FXML
		public void salvarcategoria() {
			try {
				Conexao.conectar();
				dao = new categoriaDAO(Conexao.conexao);
				dao.inserir(categoria);
				Alert alert = AlertUtils.criarAlerta(Alert.AlertType.INFORMATION);
				alert.setContentText("Categoria adicionada com sucesso!");
				alert.show();
			} catch (Exception e) {
				// e.printStackTrace();
			} finally {
				Conexao.desconectar();
			}
	}
}

/*

DOCUMENTAÇÃO


A classe categoriaController atua como controladora da interface gráfica de
cadastro de categorias. Ela estabelece a ligação entre a camada de apresentação
e a persistência dos dados de categoria.

Estrutura e Atributos:
 - (Linha 13) dao : Instância de categoriaDAO para persistência de dados.
 - (Linha 16) categoria : Objeto da classe Categoria associado ao controlador.

Métodos principais:
 - (Linha 16) categoriaController (Categoria Categoria): Construtor que recebe a entidade Categoria que será manipulada.
 - (Linha 21) salvarcategoria (): Abre conexão com o banco de dados, invoca a inserção da categoria por meio do DAO correspondente, exibe uma mensagem de confirmação ao usuário e assegura o fechamento da conexão no bloco finally.
*/




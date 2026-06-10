package controller;

import view.suporte.*;

import dao.fornecedorDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;

import model.Conexao;
import model.Fornecedor;

public class fornecedorController {
	private fornecedorDAO dao;
	private Fornecedor fornecedor;

	public fornecedorController(Fornecedor fornecedor) {
		this.fornecedor = fornecedor;
	}

	@FXML
	public void salvarFornecedor() {
		try {
			Conexao.conectar();
			dao = new fornecedorDAO(Conexao.conexao);
			dao.inserir(fornecedor);
			Alert alert = AlertUtils.criarAlerta(Alert.AlertType.INFORMATION);
			alert.setContentText("Fornecedor adicionado com sucesso!");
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


A classe fornecedorController atua como controladora da interface gráfica de
cadastro de fornecedores, realizando a ponte entre a camada visual e a
camada de acesso aos dados.

Estrutura e Atributos:
 - (Linha 13) dao : Instância de fornecedorDAO para operações de persistência.
 - (Linha 16) fornecedor : Objeto do modelo Fornecedor contendo os dados a serem cadastrados.

Métodos principais:
 - (Linha 16) fornecedorController (Fornecedor Fornecedor): Construtor que inicializa o controlador com o objeto do modelo Fornecedor correspondente.
 - (Linha 21) salvarFornecedor (): Efetua a conexão com o banco de dados, instancia o objeto de acesso aos dados (DAO), realiza a inserção do fornecedor no banco de dados, exibe um alerta informativo de sucesso e garante o encerramento da conexão no bloco finally.
*/





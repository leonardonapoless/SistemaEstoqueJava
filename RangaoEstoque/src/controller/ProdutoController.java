package controller;

import view.suporte.*;

import java.util.ArrayList;
import java.util.List;
import dao.ProdutoDAO;
import javafx.scene.control.Alert;

import model.Conexao;
import model.Produto;

public class ProdutoController {

    private ProdutoDAO dao;
    private Produto produto;

    // construtor vazio para listar
    public ProdutoController() {
    }

    // construtor com produto para salvar/editar
    public ProdutoController(Produto produto) {
        this.produto = produto;
    }

    public void salvar() {
        try {
            Conexao.conectar();
            dao = new ProdutoDAO(Conexao.conexao);
            dao.inserir(produto);
            Alert alert = AlertUtils.criarAlerta(Alert.AlertType.INFORMATION);
            alert.setContentText("Produto adicionado com sucesso!");
            alert.show();
        } catch (Exception e) {
            // e.printStackTrace();
        } finally {
            Conexao.desconectar();
        }
    }

    public void atualizar() {
        try {
            Conexao.conectar();
            dao = new ProdutoDAO(Conexao.conexao);
            dao.atualizar(produto);
            Alert alert = AlertUtils.criarAlerta(Alert.AlertType.INFORMATION);
            alert.setContentText("Produto atualizado com sucesso!");
            alert.show();
        } catch (Exception e) {
            // e.printStackTrace();
        } finally {
            Conexao.desconectar();
        }
    }

    public List<Produto> listar() {
        List<Produto> lista = new ArrayList<>();
        try {
            Conexao.conectar();
            dao = new ProdutoDAO(Conexao.conexao);
            lista = dao.listar();
        } catch (Exception e) {
            // e.printStackTrace();
        } finally {
            Conexao.desconectar();
        }
        return lista;
    }
}

/*

DOCUMENTAÇÃO


A classe ProdutoController é responsável pelo controle lógico, validação
e persistência dos dados associados à entidade Produto, gerenciando as operações
de cadastro, atualização e listagem.

Estrutura e Atributos:
 - (Linha 15) dao : Instância de ProdutoDAO para realizar operações no banco de dados.
 - (Linha 57) produto : Objeto do modelo Produto manipulado pelo controlador.

Métodos principais:
 - ProdutoController(): Construtor padrão utilizado para operações que não requerem uma instância prévia do modelo (por exemplo, listagem).
 - ProdutoController(Produto Produto): Construtor que associa um objeto Produto ao controlador para inserção ou atualização.
 - (Linha 27) salvar (): Realiza a conexão com o banco de dados, insere um novo produto via DAO, exibe uma mensagem informativa de sucesso e fecha a conexão no bloco finally.
 - (Linha 42) atualizar (): Realiza a conexão com o banco de dados, atualiza os dados de um produto existente via DAO, exibe uma mensagem informativa de sucesso e fecha a conexão no bloco finally.
 - (Linha 57) listar (): Retorna uma lista de todos os produtos cadastrados no banco de dados, gerenciando de forma segura a abertura e o fechamento da conexão de dados.
*/






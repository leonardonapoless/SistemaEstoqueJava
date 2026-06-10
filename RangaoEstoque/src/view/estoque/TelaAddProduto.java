package view.estoque;
import view.Principal;
import view.sistema.*;

import view.suporte.*;

import controller.ProdutoController;
import dao.categoriaDAO;
import dao.fornecedorDAO;
import java.sql.SQLException;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import model.Categoria;
import model.Conexao;
import model.Fornecedor;
import model.Produto;

public class TelaAddProduto {

    private TextField tfAddProduto;
    private ComboBox<Fornecedor> cbFornecedor;
    private TextField tfQuantidade;
    private TextField tfValorUnitario;
    private ComboBox<Categoria> cbCategoria;

    public Scene getScene() {
        VBox root = new VBox(30);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #121212;");

        Label lblTitulo = new Label("PRODUTO");
        lblTitulo.setFont(Font.font("Segoe UI", 18));
        lblTitulo.setTextFill(Color.web("#888888"));

        VBox form = new VBox(15);
        form.setMaxWidth(300);
        form.setAlignment(Pos.CENTER);
        
        tfAddProduto = new TextField();
        tfAddProduto.setPromptText("NOME DO PRODUTO");
        tfAddProduto.setPrefHeight(35);
        tfAddProduto.setStyle(getEstiloCampo());

        cbFornecedor = new ComboBox<>();
        cbFornecedor.setPromptText("SELECIONE O FORNECEDOR");
        cbFornecedor.setPrefWidth(300);
        cbFornecedor.setPrefHeight(35);
        cbFornecedor.setOnMouseEntered(e -> AnimacaoUtils.hoverIn(cbFornecedor));
        cbFornecedor.setOnMouseExited(e -> AnimacaoUtils.hoverOut(cbFornecedor));
        
        tfQuantidade = new TextField();
        tfQuantidade.setPromptText("QUANTIDADE INICIAL");
        tfQuantidade.setPrefHeight(35);
        tfQuantidade.setStyle(getEstiloCampo());

        tfValorUnitario = new TextField();
        tfValorUnitario.setPromptText("VALOR UNITARIO (R$)");
        tfValorUnitario.setPrefHeight(35);
        tfValorUnitario.setStyle(getEstiloCampo());
        
        cbCategoria = new ComboBox<>();
        cbCategoria.setPromptText("SELECIONE A CATEGORIA");
        cbCategoria.setPrefWidth(300);
        cbCategoria.setPrefHeight(35);
        cbCategoria.setOnMouseEntered(e -> AnimacaoUtils.hoverIn(cbCategoria));
        cbCategoria.setOnMouseExited(e -> AnimacaoUtils.hoverOut(cbCategoria));
        
        carregarListas();

        Button btnAdicionar = new Button("ADICIONAR");
        btnAdicionar.setMaxWidth(Double.MAX_VALUE);
        btnAdicionar.setPrefHeight(35);
        btnAdicionar.getStyleClass().add("btn-default");
        btnAdicionar.setOnMouseEntered(e -> AnimacaoUtils.hoverIn(btnAdicionar));
        btnAdicionar.setOnMouseExited(e -> AnimacaoUtils.hoverOut(btnAdicionar));
        btnAdicionar.setOnAction(e -> handleAdicionarProduto(form));

        Button btnVoltar = new Button("VOLTAR");
        btnVoltar.setMaxWidth(Double.MAX_VALUE);
        btnVoltar.setPrefHeight(35);
        btnVoltar.getStyleClass().add("btn-default");
        btnVoltar.setOnMouseEntered(e -> AnimacaoUtils.hoverIn(btnVoltar));
        btnVoltar.setOnMouseExited(e -> AnimacaoUtils.hoverOut(btnVoltar));
        btnVoltar.setOnAction(e -> Principal.mudarTela(new TelaMenuAdd().getScene()));

        form.getChildren().addAll(tfAddProduto, cbFornecedor, tfQuantidade, tfValorUnitario, cbCategoria, btnAdicionar, btnVoltar);
        root.getChildren().addAll(lblTitulo, form);

        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(getClass().getResource("/view/styles.css").toExternalForm());
        return scene;
    }
    
    private void carregarListas() {
        try {
            Conexao.conectar();
            fornecedorDAO fDao = new fornecedorDAO(Conexao.conexao);
            categoriaDAO cDao = new categoriaDAO(Conexao.conexao);
            
            cbFornecedor.getItems().addAll(fDao.listarTodos());
            cbCategoria.getItems().addAll(cDao.listarTodos());
        } catch (SQLException ex) {
            ex.printStackTrace();
        } finally {
            Conexao.desconectar();
        }
    }
    
    private String getEstiloCampo() {
        return "";
    }

    private void handleAdicionarProduto(VBox form) {
        try {
            if (!tfAddProduto.getText().trim().isEmpty() &&
                cbFornecedor.getValue() != null &&
                !tfQuantidade.getText().trim().isEmpty() &&
                !tfValorUnitario.getText().trim().isEmpty() &&
                cbCategoria.getValue() != null) {
                
                String nome = tfAddProduto.getText().trim();
                int idFornecedor = cbFornecedor.getValue().getId_Fornecedor();
                int quantidade = Integer.parseInt(tfQuantidade.getText().trim());
                float valorUnitario = Float.parseFloat(tfValorUnitario.getText().trim());
                int idCategoria = cbCategoria.getValue().getId_Categoria();
                
                Produto p = new Produto(0, nome, idFornecedor, quantidade, valorUnitario, idCategoria);
                ProdutoController controller = new ProdutoController(p);
                controller.salvar();

                tfAddProduto.clear();
                tfQuantidade.clear();
                tfValorUnitario.clear();
                cbFornecedor.setValue(null);
                cbCategoria.setValue(null);
            } else {
                AnimacaoUtils.shakeError(form);
                Alert alert = AlertUtils.criarAlerta(Alert.AlertType.WARNING);
                alert.setContentText("Por favor, preencha todos os campos e selecione os itens!");
                alert.show();
            }
        } catch (NumberFormatException ex) {
            AnimacaoUtils.shakeError(form);
            Alert alert = AlertUtils.criarAlerta(Alert.AlertType.ERROR);
            alert.setContentText("Por favor, digite números válidos para quantidade e valor!");
            alert.show();
        }
    }
}
/*

DOCUMENTAÇÃO


A classe TelaAddProduto é responsável por renderizar a interface gráfica
para cadastro de novos produtos no sistema de estoque.

Estrutura e Atributos:
 - (Linha 131) tfAddProduto / (Linha 133) tfQuantidade / (Linha 134) tfValorUnitario : Campos de entrada de texto para
  nome do produto, quantidade inicial e valor unitário, respectivamente.
 - (Linha 132) cbFornecedor / (Linha 135) cbCategoria : Componentes visuais ComboBox tipados para seleção
  do fornecedor e da categoria vinculados ao produto.

Métodos Principais:
 - (Linha 35) getScene (): Inicializa e configura os componentes visuais do JavaFX, vinculando
  efeitos de animação de foco e ações para os botões.
 - (Linha 104) carregarListas (): Recupera todos os registros de fornecedores e categorias
  ativos no banco de dados e os insere como opções de seleção nos ComboBoxes correspondentes.
 - (Linha 119) getEstiloCampo (): Método auxiliar destinado a retornar a folha de estilo em comum
  para os campos de texto.
 - (Linha 123) handleAdicionarProduto (VBox): Executa a validação de presença e de tipo numérico
  dos dados inseridos. Havendo sucesso, instancia um modelo Produto e delega a
  persistência para ProdutoController. Em caso de falha de preenchimento ou formato,
  exibe alertas informativos e executa animações de erro na interface gráfica.
*/





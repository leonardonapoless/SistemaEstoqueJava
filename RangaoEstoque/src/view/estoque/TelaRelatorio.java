package view.estoque;
import view.Principal;
import view.sistema.*;

import view.suporte.*;

import dao.ProdutoDAO;
import dao.fornecedorDAO;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import javafx.beans.property.SimpleStringProperty;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import model.Conexao;
import model.Produto;
import model.Fornecedor;

public class TelaRelatorio {

    private TableView<Produto> tabela;
    private ObservableList<Produto> dadosCompletos;
    private TextField txtBusca;
    private ComboBox<String> cbEstoque;
    private Map<Integer, String> mapaFornecedores = new HashMap<>();

    public Scene getScene() {
        VBox root = new VBox(20);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #121212;");

        Label lblTitulo = new Label("RELATÓRIO DE INVENTÁRIO");
        lblTitulo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        lblTitulo.setTextFill(Color.WHITE);

        // filtros
        HBox filterBox = new HBox(15);
        filterBox.setAlignment(Pos.CENTER);
        
        Label lblBusca = new Label("Buscar Nome:");
        lblBusca.setTextFill(Color.WHITE);
        lblBusca.setFont(Font.font("Segoe UI", 14));
        
        txtBusca = new TextField();
        txtBusca.setPromptText("Digite o nome...");
        txtBusca.textProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());

        Label lblEstoque = new Label("Nível de Estoque:");
        lblEstoque.setTextFill(Color.WHITE);
        lblEstoque.setFont(Font.font("Segoe UI", 14));
        
        cbEstoque = new ComboBox<>();
        cbEstoque.getItems().addAll("Todos", "Baixo Estoque (< 10)", "Adequado (>= 10)", "Esgotado (0)");
        cbEstoque.setValue("Todos");
        cbEstoque.setOnAction(e -> aplicarFiltros());

        filterBox.getChildren().addAll(lblBusca, txtBusca, lblEstoque, cbEstoque);

        // tabela
        tabela = new TableView<>();
        tabela.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Produto, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("idProduto"));
        colId.setPrefWidth(50);
        colId.setMaxWidth(80);

        TableColumn<Produto, String> colNome = new TableColumn<>("Nome do Produto");
        colNome.setCellValueFactory(new PropertyValueFactory<>("nomeProduto"));

        TableColumn<Produto, Integer> colQtd = new TableColumn<>("Quantidade");
        colQtd.setCellValueFactory(new PropertyValueFactory<>("quantAtual"));

        TableColumn<Produto, String> colFornecedor = new TableColumn<>("Fornecedor");
        colFornecedor.setCellValueFactory(cellData -> {
            int idFornecedor = cellData.getValue().getIdFornecedor();
            String nomeFornecedor = mapaFornecedores.getOrDefault(idFornecedor, "Desconhecido (" + idFornecedor + ")");
            return new SimpleStringProperty(nomeFornecedor);
        });

        TableColumn<Produto, Float> colPreco = new TableColumn<>("Valor Unitário (R$)");
        colPreco.setCellValueFactory(new PropertyValueFactory<>("vlrUnitario"));

        tabela.getColumns().add(colId);
        tabela.getColumns().add(colNome);
        tabela.getColumns().add(colFornecedor);
        tabela.getColumns().add(colQtd);
        tabela.getColumns().add(colPreco);
        tabela.setPrefHeight(350);
        
        carregarDadosBanco();

        Button btnVoltar = new Button("VOLTAR AO MENU");
        btnVoltar.setPrefHeight(40);
        btnVoltar.getStyleClass().add("btn-default");
        btnVoltar.setOnMouseEntered(e -> AnimacaoUtils.hoverIn(btnVoltar));
        btnVoltar.setOnMouseExited(e -> AnimacaoUtils.hoverOut(btnVoltar));
        btnVoltar.setOnAction(e -> Principal.mudarTela(new TelaMenu().getScene()));

        root.getChildren().addAll(lblTitulo, filterBox, tabela, btnVoltar);

        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(getClass().getResource("/view/styles.css").toExternalForm());
        return scene;
    }

    private void carregarDadosBanco() {
        try {
            Conexao.conectar();
            
            mapaFornecedores.clear();
            List<Fornecedor> fornecedores = new fornecedorDAO(Conexao.conexao).listarTodos();
            for (Fornecedor f : fornecedores) {
                mapaFornecedores.put(f.getId_Fornecedor(), f.getNomeFornecedor());
            }

            List<Produto> lista = new ProdutoDAO(Conexao.conexao).listar();
            dadosCompletos = FXCollections.observableArrayList(lista);
            tabela.setItems(dadosCompletos);
        } catch (SQLException e) {
            // // e.printStackTrace();
            dadosCompletos = FXCollections.observableArrayList();
        } finally {
            Conexao.desconectar();
        }
    }

    private void aplicarFiltros() {
        if (dadosCompletos == null) return;
        
        String textoBusca = txtBusca.getText().toLowerCase();
        String filtroEstoque = cbEstoque.getValue();
        
        ObservableList<Produto> dadosFiltrados = FXCollections.observableArrayList();
        
        for (Produto p : dadosCompletos) {
            boolean nomeMatch = p.getNomeProduto().toLowerCase().contains(textoBusca);
            
            boolean estoqueMatch = true;
            if ("Baixo Estoque (< 10)".equals(filtroEstoque)) {
                estoqueMatch = p.getQuantAtual() < 10 && p.getQuantAtual() > 0;
            } else if ("Adequado (>= 10)".equals(filtroEstoque)) {
                estoqueMatch = p.getQuantAtual() >= 10;
            } else if ("Esgotado (0)".equals(filtroEstoque)) {
                estoqueMatch = p.getQuantAtual() == 0;
            }
            
            if (nomeMatch && estoqueMatch) {
                dadosFiltrados.add(p);
            }
        }
        
        tabela.setItems(dadosFiltrados);
    }
}

/*

DOCUMENTAÇÃO


A classe TelaRelatorio provê a interface gráfica para visualização,
filtragem e análise do inventário de produtos em estoque.

Estrutura e Atributos:
 - (Linha 78) tabela : Componente TableView configurado para exibir os dados dos produtos.
 - (Linha 38) dadosCompletos : Lista observável (ObservableList) que mantém todos os produtos
  carregados em memória para otimização de buscas.
 - (Linha 148) txtBusca : Campo de texto destinado à filtragem por nome do produto.
 - (Linha 149) cbEstoque : Componente ComboBox contendo opções de filtros por faixa de quantidade.
 - (Linha 94) mapaFornecedores : Estrutura Map utilizada para associar o identificador numérico
  do fornecedor ao seu respectivo nome fantasia.

Métodos Principais:
 - (Linha 43) getScene (): Inicializa, estrutura e estiliza a interface gráfica do JavaFX,
  configurando as colunas da tabela e associando listeners reativos nos campos de filtro.
 - (Linha 124) carregarDadosBanco (): Conecta ao banco de dados para popular o mapa de fornecedores,
  recuperar os produtos cadastrados e inicializar a tabela com os dados obtidos.
 - (Linha 145) aplicarFiltros (): Varre a lista de produtos em memória (dadosCompletos) avaliando
  critérios cumulativos (busca fonética por nome e faixas de quantidade em estoque).
  Atualiza dinamicamente os registros exibidos na tabela com o resultado obtido.
*/




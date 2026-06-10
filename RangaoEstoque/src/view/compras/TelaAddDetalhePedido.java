package view.compras;
import view.Principal;
import view.sistema.*;

import view.suporte.*;

import controller.pedidoController;
import dao.ProdutoDAO;
import dao.fornecedorDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import model.Conexao;
import model.DetalhePedido;
import model.Fornecedor;
import model.Pedido;
import model.Produto;
import controller.DetalhePedidoController;

public class TelaAddDetalhePedido {

    private Pedido pedidoAtual;
    private ComboBox<Fornecedor> cbFornecedor;
    private ComboBox<Produto> cbProduto;
    private TextField tfQuantidade;
    private Map<Integer, List<DetalhePedido>> itensPorFornecedor;
    private VBox listaItensBox;
    private List<Produto> cacheProdutos;
    private float totalPedido;
    private Label lblTotalPedido;

    public TelaAddDetalhePedido(Pedido pedidoAtual) {
        this.pedidoAtual = pedidoAtual;
        this.itensPorFornecedor = new HashMap<>();
        this.cacheProdutos = new ArrayList<>();
        this.totalPedido = 0f;
    }

    public Scene getScene() {
        VBox root = new VBox(30);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #121212;");

        Label lblTituloEsq = new Label("ADICIONAR ITEM");
        lblTituloEsq.setFont(Font.font("Segoe UI", 18));
        lblTituloEsq.setTextFill(Color.web("#888888"));

        VBox leftCol = new VBox(25); 
        leftCol.setAlignment(Pos.TOP_LEFT);
        leftCol.setPrefWidth(300);
        leftCol.setPadding(new Insets(0, 20, 0, 0)); 

        cbFornecedor = new ComboBox<>();
        cbFornecedor.setPromptText("FORNECEDOR");
        cbFornecedor.setPrefWidth(300);
        cbFornecedor.setPrefHeight(35);
        cbFornecedor.setOnMouseEntered(e -> AnimacaoUtils.hoverIn(cbFornecedor));
        cbFornecedor.setOnMouseExited(e -> AnimacaoUtils.hoverOut(cbFornecedor));

        cbProduto = new ComboBox<>();
        cbProduto.setPromptText("PRODUTO");
        cbProduto.setPrefWidth(300);
        cbProduto.setPrefHeight(35);
        cbProduto.setOnMouseEntered(e -> AnimacaoUtils.hoverIn(cbProduto));
        cbProduto.setOnMouseExited(e -> AnimacaoUtils.hoverOut(cbProduto));
        
        carregarDadosIniciais();

        cbFornecedor.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                filtrarProdutos(newVal.getId_Fornecedor());
                if (!cbProduto.getItems().isEmpty()) {
                    cbProduto.getSelectionModel().selectFirst();
                }
            } else {
                cbProduto.getItems().clear();
            }
        });

        tfQuantidade = new TextField();
        tfQuantidade.setPromptText("QTD");
        tfQuantidade.setPrefWidth(300);
        tfQuantidade.setPrefHeight(35);
        Button btnAdicionar = new Button("ADICIONAR NA LISTA");
        btnAdicionar.setPrefWidth(300);
        btnAdicionar.setPrefHeight(35);
        btnAdicionar.getStyleClass().add("btn-default");
        btnAdicionar.setOnMouseEntered(e -> AnimacaoUtils.hoverIn(btnAdicionar));
        btnAdicionar.setOnMouseExited(e -> AnimacaoUtils.hoverOut(btnAdicionar));
        btnAdicionar.setOnAction(e -> handleAddDetalhe(leftCol));

        leftCol.getChildren().addAll(lblTituloEsq, cbFornecedor, cbProduto, tfQuantidade, btnAdicionar);

        VBox rightCol = new VBox(20);
        rightCol.setAlignment(Pos.TOP_CENTER);
        rightCol.setPrefWidth(550);

        Label lblTituloDir = new Label("ITENS DO NOVO PEDIDO");
        lblTituloDir.setFont(Font.font("Segoe UI", 18));
        lblTituloDir.setTextFill(Color.web("#888888"));

        listaItensBox = new VBox(10);
        listaItensBox.setAlignment(Pos.TOP_LEFT);
        listaItensBox.setPadding(new Insets(10));
        
        ScrollPane scrollPane = new ScrollPane(listaItensBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-padding: 10;");
        scrollPane.setPrefHeight(350);
        scrollPane.setPrefWidth(550);

        lblTotalPedido = new Label("Total do Pedido: R$ 0.00");
        lblTotalPedido.setFont(Font.font("Segoe UI", 18));
        lblTotalPedido.setTextFill(Color.WHITE);

        HBox botoesBox = new HBox(20);
        botoesBox.setAlignment(Pos.CENTER);

        Button btnSalvar = new Button("SALVAR PEDIDO");
        btnSalvar.setPrefHeight(40);
        btnSalvar.setPrefWidth(200);
        btnSalvar.getStyleClass().add("btn-default");
        btnSalvar.setOnMouseEntered(e -> AnimacaoUtils.hoverIn(btnSalvar));
        btnSalvar.setOnMouseExited(e -> AnimacaoUtils.hoverOut(btnSalvar));
        btnSalvar.setOnAction(e -> salvarPedidoNoBanco(botoesBox));

        Button btnCancelar = new Button("CANCELAR");
        btnCancelar.setPrefHeight(40);
        btnCancelar.setPrefWidth(200);
        btnCancelar.getStyleClass().add("btn-danger");
        btnCancelar.setOnMouseEntered(e -> AnimacaoUtils.hoverIn(btnCancelar));
        btnCancelar.setOnMouseExited(e -> AnimacaoUtils.hoverOut(btnCancelar));
        btnCancelar.setOnAction(e -> Principal.mudarTela(new TelaMenuAdd().getScene()));

        botoesBox.getChildren().addAll(btnSalvar, btnCancelar);
        rightCol.getChildren().addAll(lblTituloDir, scrollPane, lblTotalPedido, botoesBox);

        HBox mainLayout = new HBox(50); 
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.getChildren().addAll(leftCol, rightCol);

        root.getChildren().add(mainLayout);

        Scene scene = new Scene(root, 1000, 600);
        scene.getStylesheets().add(getClass().getResource("/view/styles.css").toExternalForm());
        return scene;
    }
    
    private void carregarDadosIniciais() {
        try {
            Conexao.conectar();
            
            fornecedorDAO fDao = new fornecedorDAO(Conexao.conexao);
            cbFornecedor.getItems().addAll(fDao.listarTodos());
            
            ProdutoDAO pDao = new ProdutoDAO(Conexao.conexao);
            List<Produto> todosProdutos = pDao.listar();
            cacheProdutos.addAll(todosProdutos);
            
        } catch (SQLException e) {
            // // e.printStackTrace();
        } finally {
            Conexao.desconectar();
        }
    }
    
    private void filtrarProdutos(int idFornecedor) {
        cbProduto.getItems().clear();
        for (Produto p : cacheProdutos) {
            if (p.getIdFornecedor() == idFornecedor) {
                cbProduto.getItems().add(p);
            }
        }
    }

    private void handleAddDetalhe(VBox form) {
        try {
            if (cbFornecedor.getValue() != null &&
                cbProduto.getValue() != null &&
                !tfQuantidade.getText().trim().isEmpty()) {

                int idProduto = cbProduto.getValue().getIdProduto();
                int quantidade = Integer.parseInt(tfQuantidade.getText().trim());
                float preco = cbProduto.getValue().getVlrUnitario();
                int idFornecedor = cbFornecedor.getValue().getId_Fornecedor();

                List<DetalhePedido> lista = itensPorFornecedor.getOrDefault(idFornecedor, new ArrayList<>());
                
                DetalhePedido existente = null;
                for (DetalhePedido dp : lista) {
                    if (dp.getId_ProdutoDT() == idProduto) {
                        existente = dp;
                        break;
                    }
                }
                
                if (existente != null) {
                    existente.setQuant_pedido(existente.getQuant_pedido() + quantidade);
                    atualizarItemNaInterface(existente);
                } else {
                    DetalhePedido dp = new DetalhePedido(0, pedidoAtual.getStatus_Pedido(), pedidoAtual.getData_Pedido(), idProduto, 0, quantidade, preco, idFornecedor);
                    lista.add(dp);
                    itensPorFornecedor.put(idFornecedor, lista);
                    String nomeProduto = cbProduto.getValue().getNomeProduto();
                    adicionarItemNaInterface(dp, idFornecedor, nomeProduto);
                }

                recalcularTotalPedido();

                cbProduto.setValue(null);
                tfQuantidade.clear();
            } else {
                AnimacaoUtils.shakeError(form);
                mostrarAviso("Preencha todos os campos e selecione um fornecedor e produto!", Alert.AlertType.WARNING);
            }
        } catch (NumberFormatException ex) {
            AnimacaoUtils.shakeError(form);
            mostrarAviso("Digite um número válido para a quantidade!", Alert.AlertType.ERROR);
        }
    }

    private void atualizarItemNaInterface(DetalhePedido dp) {
        Label lblQtd = (Label) listaItensBox.lookup("#lblQtd_" + dp.getId_ProdutoDT());
        if (lblQtd != null) {
            lblQtd.setText(dp.getQuant_pedido() + "x");
        }
        Label lblTotalItem = (Label) listaItensBox.lookup("#lblTotalItem_" + dp.getId_ProdutoDT());
        if (lblTotalItem != null) {
            float totalItem = (float) (dp.getQuant_pedido() * dp.getPrec_atual());
            lblTotalItem.setText("R$ " + String.format("%.2f", totalItem));
        }
        Button btnMenos = (Button) listaItensBox.lookup("#btnMenos_" + dp.getId_ProdutoDT());
        if (btnMenos != null) {
            btnMenos.setDisable(dp.getQuant_pedido() <= 1);
        }
    }

    private void recalcularTotalPedido() {
        totalPedido = 0f;
        for (List<DetalhePedido> lista : itensPorFornecedor.values()) {
            for (DetalhePedido dp : lista) {
                totalPedido += (float) (dp.getQuant_pedido() * dp.getPrec_atual());
            }
        }
        lblTotalPedido.setText("Total do Pedido: R$ " + String.format("%.2f", totalPedido));
    }

    private void adicionarItemNaInterface(DetalhePedido dp, int idFornecedor, String nomeProduto) {
        float totalItem = (float) (dp.getQuant_pedido() * dp.getPrec_atual());

        HBox itemBox = new HBox(15);
        itemBox.setId("item_" + dp.getId_ProdutoDT());
        itemBox.setAlignment(Pos.CENTER_LEFT);
        itemBox.getStyleClass().add("item-card");

        Label lblQtd = new Label(dp.getQuant_pedido() + "x");
        lblQtd.setId("lblQtd_" + dp.getId_ProdutoDT());
        lblQtd.setTextFill(Color.WHITE);
        lblQtd.setFont(Font.font("Segoe UI", javafx.scene.text.FontWeight.BOLD, 16));
        lblQtd.setPrefWidth(45);
        lblQtd.setMinWidth(javafx.scene.layout.Region.USE_PREF_SIZE);

        VBox infoBox = new VBox(2);
        infoBox.setAlignment(Pos.CENTER_LEFT);

        Label lblNome = new Label(nomeProduto);
        lblNome.setTextFill(Color.web("#ffffff"));
        lblNome.setFont(Font.font("Segoe UI", 15));

        Label lblPrecoUnitario = new Label("R$ " + String.format("%.2f", dp.getPrec_atual()) + " un");
        lblPrecoUnitario.setTextFill(Color.web("#888888"));
        lblPrecoUnitario.setFont(Font.font("Segoe UI", 12));

        infoBox.getChildren().addAll(lblNome, lblPrecoUnitario);

        javafx.scene.layout.Region spacer = new javafx.scene.layout.Region();
        javafx.scene.layout.HBox.setHgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

        Label lblTotalItem = new Label("R$ " + String.format("%.2f", totalItem));
        lblTotalItem.setId("lblTotalItem_" + dp.getId_ProdutoDT());
        lblTotalItem.setTextFill(Color.WHITE);
        lblTotalItem.setFont(Font.font("Segoe UI", javafx.scene.text.FontWeight.BOLD, 15));
        lblTotalItem.setPrefWidth(100);
        lblTotalItem.setMinWidth(javafx.scene.layout.Region.USE_PREF_SIZE);
        lblTotalItem.setAlignment(Pos.CENTER_RIGHT);

        HBox actionsBox = new HBox(5);
        actionsBox.setAlignment(Pos.CENTER);
        
        Button btnMenos = new Button("-");
        btnMenos.setId("btnMenos_" + dp.getId_ProdutoDT());
        btnMenos.getStyleClass().add("btn-icon");
        btnMenos.setDisable(dp.getQuant_pedido() <= 1);
        
        Button btnMais = new Button("+");
        btnMais.getStyleClass().add("btn-icon");

        Button btnRemover = new Button("X");
        btnRemover.getStyleClass().add("btn-danger-icon");

        btnMenos.setOnAction(e -> {
            if (dp.getQuant_pedido() > 1) {
                dp.setQuant_pedido(dp.getQuant_pedido() - 1);
                atualizarItemNaInterface(dp);
                recalcularTotalPedido();
            }
        });

        btnMais.setOnAction(e -> {
            dp.setQuant_pedido(dp.getQuant_pedido() + 1);
            atualizarItemNaInterface(dp);
            recalcularTotalPedido();
        });

        btnRemover.setOnAction(e -> {
            List<DetalhePedido> lista = itensPorFornecedor.get(idFornecedor);
            if(lista != null) {
                lista.remove(dp);
                if(lista.isEmpty()) itensPorFornecedor.remove(idFornecedor);
            }
            listaItensBox.getChildren().remove(itemBox);
            recalcularTotalPedido();
        });

        actionsBox.getChildren().addAll(btnMenos, btnMais, btnRemover);

        itemBox.getChildren().addAll(lblQtd, infoBox, spacer, lblTotalItem, actionsBox);
        listaItensBox.getChildren().add(itemBox);
    }

    private void salvarPedidoNoBanco(HBox botoes) {
        if (itensPorFornecedor.isEmpty()) {
            AnimacaoUtils.shakeError(botoes);
            mostrarAviso("Adicione pelo menos um item ao pedido!", Alert.AlertType.WARNING);
            return;
        }

        try {
            new pedidoController(pedidoAtual).salvarPedido(); 

            for (Map.Entry<Integer, List<DetalhePedido>> entry : itensPorFornecedor.entrySet()) {
                for (DetalhePedido dp : entry.getValue()) {
                    dp.setId_Pedidos(pedidoAtual.getId_Pedidos());
                    dp.setId_PedidosDT(pedidoAtual.getId_Pedidos());
                    new DetalhePedidoController(dp).salvarDetalhePedido();
                }
            }

            mostrarAviso("Pedido salvo com sucesso!", Alert.AlertType.INFORMATION);

            itensPorFornecedor.clear();
            listaItensBox.getChildren().clear();
            totalPedido = 0;
            lblTotalPedido.setText("Total do Pedido: R$ 0.00");
            cbFornecedor.setValue(null);
            cbProduto.setValue(null);
            tfQuantidade.clear();
            pedidoAtual = new Pedido(0, "A", new java.sql.Date(System.currentTimeMillis()));

        } catch (Exception ex) {
            ex.printStackTrace();
            mostrarAviso("Erro ao salvar no banco de dados.", Alert.AlertType.ERROR);
        }
    }

    private void mostrarAviso(String msg, Alert.AlertType tipo) {
        Alert alert = AlertUtils.criarAlerta(tipo);
        alert.setContentText(msg);
        alert.show();
    }
}

/*

DOCUMENTAÇÃO


A classe TelaAddDetalhePedido é responsável por fornecer a interface gráfica
para adição de itens (detalhes) a um pedido de compra no sistema.

Estrutura e Atributos:
 - (Linha 47) pedidoAtual : Referência ao objeto do pedido em criação.
 - (Linha 201) cbFornecedor / (Linha 220) cbProduto : Componentes de seleção para fornecedores e produtos.
 - (Linha 199) tfQuantidade : Entrada de texto para especificação da quantidade de itens.
 - (Linha 41) itensPorFornecedor : Estrutura Map utilizada para agrupar instâncias de DetalhePedido
  pelo identificador do fornecedor correspondente.
 - (Linha 43) cacheProdutos : Armazenamento local em memória de produtos para otimização de filtros.
 - (Linha 261) totalPedido / (Linha 261) lblTotalPedido : Variável e componente visual de exibição do valor acumulado.

Métodos Principais:
 - (Linha 54) getScene (): Inicializa, estiliza e retorna a cena do JavaFX contendo os painéis
  de entrada de dados e visualização do carrinho de compras.
 - (Linha 165) carregarDadosIniciais (): Consulta e popula as coleções locais de fornecedores
  e produtos a partir do banco de dados.
 - (Linha 183) filtrarProdutos (int): Filtra os produtos no cache de acordo com o identificador do
  fornecedor selecionado, atualizando o componente visual de seleção.
 - (Linha 192) handleAddDetalhe (VBox): Valida os dados inseridos e insere ou atualiza o item na
  estrutura temporária itensPorFornecedor.
 - (Linha 238) atualizarItemNaInterface (DetalhePedido): Localiza dinamicamente e atualiza
  os componentes visuais de um item específico na interface gráfica.
 - (Linha 254) recalcularTotalPedido (): Varre os itens adicionados para recalcular e atualizar
  o montante financeiro total do pedido.
 - (Linha 264) adicionarItemNaInterface (...): Instancia e renderiza os cartões dinâmicos de itens
  adicionados, vinculando eventos para incremento, decremento e exclusão lógica.
 - (Linha 347) salvarPedidoNoBanco (HBox): Persiste a entidade principal Pedido no banco de dados,
  obtém o identificador gerado e, em seguida, persiste as instâncias associadas de
  DetalhePedido, limpando os buffers em seguida.
 - (Linha 382) mostrarAviso (String, Alert.AlertType): Encapsula a criação e exibição de diálogos
  de alerta na interface de usuário.
*/




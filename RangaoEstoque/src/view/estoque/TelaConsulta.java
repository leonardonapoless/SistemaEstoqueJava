package view.estoque;
import view.Principal;
import view.sistema.*;

import view.suporte.*;

import dao.*;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.List;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import model.*;

public class TelaConsulta {

    private VBox listContainer;

    public Scene getScene() {
        VBox root = new VBox(20);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #121212;");

        HBox navBox = new HBox(15);
        navBox.setAlignment(Pos.CENTER);
        
        Button btnProduto = criarAba("PRODUTO");
        btnProduto.setOnAction(e -> carregarListaProdutos());

        Button btnPedido = criarAba("PEDIDO");
        btnPedido.setOnAction(e -> carregarListaPedidos());

        Button btnFornecedor = criarAba("FORNECEDOR");
        btnFornecedor.setOnAction(e -> carregarListaFornecedores());

        Button btnCategoria = criarAba("CATEGORIA");
        btnCategoria.setOnAction(e -> carregarListaCategorias());

        navBox.getChildren().addAll(btnProduto, btnPedido, btnFornecedor, btnCategoria);

        listContainer = new VBox(15); 
        listContainer.setAlignment(Pos.TOP_CENTER);
        listContainer.setPadding(new Insets(15));
        
        Label lblInicio = new Label("Selecione uma opção acima");
        lblInicio.setTextFill(Color.WHITE);
        lblInicio.setFont(Font.font("Segoe UI", javafx.scene.text.FontWeight.BOLD, 24));
        lblInicio.setPadding(new Insets(150, 0, 0, 0));
        listContainer.getChildren().add(lblInicio);
        
        ScrollPane scrollPane = new ScrollPane(listContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-padding: 10;");
        scrollPane.setPrefHeight(400);

        Button btnVoltar = new Button("VOLTAR AO MENU");
        btnVoltar.getStyleClass().add("btn-default");
        btnVoltar.setOnMouseEntered(e -> AnimacaoUtils.hoverIn(btnVoltar));
        btnVoltar.setOnMouseExited(e -> AnimacaoUtils.hoverOut(btnVoltar));
        btnVoltar.setOnAction(e -> Principal.mudarTela(new TelaMenu().getScene()));

        root.getChildren().addAll(navBox, scrollPane, btnVoltar);

        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(getClass().getResource("/view/styles.css").toExternalForm());
        return scene;
    }

    private Button criarAba(String texto) {
        Button btn = new Button(texto);
        btn.getStyleClass().add("btn-default");
        btn.setOnMouseEntered(e -> AnimacaoUtils.hoverIn(btn));
        btn.setOnMouseExited(e -> AnimacaoUtils.hoverOut(btn));
        return btn;
    }


    private Button criarBotaoIcone(String svgFileName, String tipoCor) {
        Button btn = new Button();
        javafx.scene.shape.SVGPath icone = new javafx.scene.shape.SVGPath();
        icone.setContent(lerSvg(svgFileName));
        icone.setFill(Color.WHITE);
        btn.setGraphic(icone);
        
        if (tipoCor.equals("danger")) {
            btn.getStyleClass().add("btn-danger");
            btn.setOnMouseEntered(e -> AnimacaoUtils.hoverIn(btn));
            btn.setOnMouseExited(e -> AnimacaoUtils.hoverOut(btn));
        } else if (tipoCor.equals("info")) {
            btn.setStyle("-fx-background-color: #555555; -fx-text-fill: white; -fx-cursor: hand; -fx-border-radius: 4px; -fx-background-radius: 4px;");
            btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #666666; -fx-text-fill: white; -fx-cursor: hand; -fx-border-radius: 4px; -fx-background-radius: 4px;"));
            btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: #555555; -fx-text-fill: white; -fx-cursor: hand; -fx-border-radius: 4px; -fx-background-radius: 4px;"));
        } else {
            btn.getStyleClass().add("btn-default");
            btn.setOnMouseEntered(e -> AnimacaoUtils.hoverIn(btn));
            btn.setOnMouseExited(e -> AnimacaoUtils.hoverOut(btn));
        }
        
        btn.setPrefSize(40, 40);
        btn.setMinSize(40, 40);
        return btn;
    }

    private String lerSvg(String filename) {
        try {
            java.io.InputStream is = getClass().getResourceAsStream("/view/icons/" + filename);
            if (is != null) {
                try (java.util.Scanner scanner = new java.util.Scanner(is, "UTF-8").useDelimiter("\\A")) {
                    String content = scanner.hasNext() ? scanner.next() : "";
                    java.util.regex.Matcher m = java.util.regex.Pattern.compile("d=\"([^\"]+)\"").matcher(content);
                    if (m.find()) {
                        return m.group(1);
                    }
                }
            }
        } catch (Exception e) {
            //e.printStackTrace();
        }
        return "";
    }

    private Label criarLabel(String texto) {
        Label lbl = new Label(texto);
        lbl.setTextFill(Color.WHITE);
        lbl.setFont(Font.font("Segoe UI", 14));
        return lbl;
    }

    // CATEGORIAS 
    private void carregarListaCategorias() {
        listContainer.getChildren().clear();
        try {
            Conexao.conectar();
            List<Categoria> lista = new categoriaDAO(Conexao.conexao).listarTodos();
            if (lista.isEmpty()) {
                listContainer.getChildren().add(criarLabel("Nenhuma categoria cadastrada."));
            } else {
                for (Categoria c : lista) {
                    VBox cardContainer = new VBox(10);
                    cardContainer.setStyle("-fx-background-color: #1a1a1a; -fx-background-radius: 8px; -fx-border-color: #333; -fx-border-radius: 8px; -fx-padding: 15px;");
                    
                    HBox row = new HBox(15);
                    row.setAlignment(Pos.CENTER_LEFT);
                    
                    Label lblInfo = criarLabel("Categoria #" + c.getId_Categoria() + "  |  Nome:");
                    lblInfo.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
                    
                    TextField tfNome = new TextField(c.getNomeCategoria());
                    tfNome.setPrefWidth(250);
                    
                    Button btnSalvar = criarBotaoIcone("refresh.svg", "default");
                    btnSalvar.setOnAction(e -> {
                        c.setNomeCategoria(tfNome.getText());
                        atualizarCategoria(c);
                    });

                    Button btnDeletar = criarBotaoIcone("trash.svg", "danger");
                    btnDeletar.setOnAction(e -> deletarCategoria(c.getId_Categoria()));
                    
                    javafx.scene.layout.Region spacer = new javafx.scene.layout.Region();
                    HBox.setHgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

                    row.getChildren().addAll(lblInfo, tfNome, spacer, btnSalvar, btnDeletar);
                    cardContainer.getChildren().add(row);
                    listContainer.getChildren().add(cardContainer);
                }
            }
        } catch (SQLException e) {
            //e.printStackTrace();
        } finally {
            Conexao.desconectar();
        }
    }

    private void atualizarCategoria(Categoria c) {
        try {
            Conexao.conectar();
            new categoriaDAO(Conexao.conexao).atualizar(c);
            mostrarAviso("Categoria atualizada!");
            carregarListaCategorias();
        } catch (SQLException e) {
            //e.printStackTrace();
        } finally {
            Conexao.desconectar();
        }
    }

    private void deletarCategoria(int id) {
        if (confirmarExclusao()) {
            boolean sucesso = false;
            try {
                Conexao.conectar();
                new categoriaDAO(Conexao.conexao).deletar(id);
                sucesso = true;
            } catch (SQLException e) {
                //e.printStackTrace();
                mostrarAviso("Erro ao deletar: pode haver produtos associados a esta categoria.");
            } finally {
                Conexao.desconectar();
            }
            if (sucesso) carregarListaCategorias();
        }
    }

    // FORNECEDORES
    private void carregarListaFornecedores() {
        listContainer.getChildren().clear();
        try {
            Conexao.conectar();
            List<Fornecedor> lista = new fornecedorDAO(Conexao.conexao).listarTodos();
            if (lista.isEmpty()) {
                listContainer.getChildren().add(criarLabel("Nenhum fornecedor cadastrado."));
            } else {
                for (Fornecedor f : lista) {
                    VBox cardContainer = new VBox(10);
                    cardContainer.setStyle("-fx-background-color: #1a1a1a; -fx-background-radius: 8px; -fx-border-color: #333; -fx-border-radius: 8px; -fx-padding: 15px;");
                    
                    HBox row = new HBox(15);
                    row.setAlignment(Pos.CENTER_LEFT);
                    
                    Label lblInfo = criarLabel("Fornecedor #" + f.getId_Fornecedor() + "  |  Nome:");
                    lblInfo.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
                    
                    TextField tfNome = new TextField(f.getNomeFornecedor());
                    tfNome.setPrefWidth(250);
                    
                    Button btnSalvar = criarBotaoIcone("refresh.svg", "default");
                    btnSalvar.setOnAction(e -> {
                        f.setNomeFornecedor(tfNome.getText());
                        atualizarFornecedor(f);
                    });

                    Button btnDeletar = criarBotaoIcone("trash.svg", "danger");
                    btnDeletar.setOnAction(e -> deletarFornecedor(f.getId_Fornecedor()));
                    
                    javafx.scene.layout.Region spacer = new javafx.scene.layout.Region();
                    HBox.setHgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

                    row.getChildren().addAll(lblInfo, tfNome, spacer, btnSalvar, btnDeletar);
                    cardContainer.getChildren().add(row);
                    listContainer.getChildren().add(cardContainer);
                }
            }
        } catch (SQLException e) {
            //e.printStackTrace();
        } finally {
            Conexao.desconectar();
        }
    }

    private void atualizarFornecedor(Fornecedor f) {
        try {
            Conexao.conectar();
            new fornecedorDAO(Conexao.conexao).atualizar(f);
            mostrarAviso("Fornecedor atualizado!");
            carregarListaFornecedores();
        } catch (SQLException e) {
            //e.printStackTrace();
        } finally {
            Conexao.desconectar();
        }
    }

    private void deletarFornecedor(int id) {
        if (confirmarExclusao()) {
            boolean sucesso = false;
            try {
                Conexao.conectar();
                new fornecedorDAO(Conexao.conexao).deletar(id);
                sucesso = true;
            } catch (SQLException e) {
                //e.printStackTrace();
                mostrarAviso("Erro ao deletar: pode haver produtos associados a este fornecedor.");
            } finally {
                Conexao.desconectar();
            }
            if (sucesso) carregarListaFornecedores();
        }
    }

    // PEDIDOS 
    private void carregarListaPedidos() {
        listContainer.getChildren().clear();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            Conexao.conectar();
            List<Pedido> lista = new pedidoDAO(Conexao.conexao).listarTodos();
            
            java.util.Map<Integer, String> mapaProdutos = new java.util.HashMap<>();
            List<Produto> produtos = new ProdutoDAO(Conexao.conexao).listar();
            for(Produto prod : produtos) {
                mapaProdutos.put(prod.getIdProduto(), prod.getNomeProduto());
            }

            if (lista.isEmpty()) {
                listContainer.getChildren().add(criarLabel("Nenhum pedido cadastrado."));
            } else {
                for (Pedido p : lista) {
                    VBox cardContainer = new VBox(10);
                    cardContainer.setStyle("-fx-background-color: #1a1a1a; -fx-background-radius: 8px; -fx-border-color: #333; -fx-border-radius: 8px; -fx-padding: 15px;");
                    
                    HBox row = new HBox(15);
                    row.setAlignment(Pos.CENTER_LEFT);
                    
                    String dataFormatada = p.getData_Pedido() != null ? sdf.format(p.getData_Pedido()) : "Sem data";
                    
                    Label lblInfo = criarLabel("Pedido #" + p.getId_Pedidos() + "  |  " + dataFormatada + "  |  Status:");
                    lblInfo.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
                    
                    ComboBox<String> cbStatus = new ComboBox<>();
                    cbStatus.getItems().addAll("pendente", "confirmado", "entregue");
                    String st = p.getStatus_Pedido();
                    if(st != null && (st.equalsIgnoreCase("pendente") || st.equalsIgnoreCase("A") || st.equalsIgnoreCase("P"))) cbStatus.setValue("pendente");
                    else if(st != null && (st.equalsIgnoreCase("confirmado") || st.equalsIgnoreCase("C"))) cbStatus.setValue("confirmado");
                    else if(st != null && (st.equalsIgnoreCase("entregue") || st.equalsIgnoreCase("E") || st.equalsIgnoreCase("F"))) cbStatus.setValue("entregue");
                    else cbStatus.setValue("pendente");
                    cbStatus.setPrefWidth(130);
                    
                    Button btnSalvar = criarBotaoIcone("refresh.svg", "default");
                    btnSalvar.setOnAction(e -> {
                        if(cbStatus.getValue() != null){
                            String v = cbStatus.getValue();
                            String oldStatus = p.getStatus_Pedido();
                            String newStatus = "A"; // pendente
                            if("confirmado".equals(v)) newStatus = "C";
                            else if("entregue".equals(v)) newStatus = "E";
                            
                            // regra de negocios: entregue aumenta o estoque
                            boolean isNewEntregue = "E".equals(newStatus);
                            boolean isOldEntregue = oldStatus != null && (oldStatus.equalsIgnoreCase("entregue") || oldStatus.equalsIgnoreCase("E") || oldStatus.equalsIgnoreCase("F"));
                            
                            if (isNewEntregue && !isOldEntregue) {
                                atualizarEstoqueDoPedido(p.getId_Pedidos(), true);
                            } else if (!isNewEntregue && isOldEntregue) {
                                atualizarEstoqueDoPedido(p.getId_Pedidos(), false);
                            }
                            
                            p.setStatus_Pedido(newStatus);
                            atualizarPedido(p);
                        }
                    });

                    Button btnDetalhes = criarBotaoIcone("list.svg", "info");
                    
                    javafx.scene.layout.Region spacer = new javafx.scene.layout.Region();
                    HBox.setHgrow(spacer, javafx.scene.layout.Priority.ALWAYS);
                    
                    // so mostra o botao de deletar em pedidos pendentes
                    boolean isPendente = "pendente".equals(cbStatus.getValue());
                    
                    if (isPendente) {
                        Button btnDeletar = criarBotaoIcone("trash.svg", "danger");
                        btnDeletar.setOnAction(e -> deletarPedido(p.getId_Pedidos()));
                        row.getChildren().addAll(lblInfo, cbStatus, spacer, btnDetalhes, btnSalvar, btnDeletar);
                    } else {
                        row.getChildren().addAll(lblInfo, cbStatus, spacer, btnDetalhes, btnSalvar);
                    }
                    
                    VBox detailsBox = new VBox(8);
                    detailsBox.setStyle("-fx-background-color: #222; -fx-padding: 15px; -fx-background-radius: 6px;");
                    detailsBox.setVisible(false);
                    detailsBox.setManaged(false);
                    
                    btnDetalhes.setOnAction(e -> {
                        boolean isVisible = detailsBox.isVisible();
                        detailsBox.setVisible(!isVisible);
                        detailsBox.setManaged(!isVisible);
                        
                        if (!isVisible) {
                            if (detailsBox.getChildren().isEmpty()) {
                                try {
                                    Conexao.conectar();
                                    List<DetalhePedido> detalhes = new DetalhePedidoDAO(Conexao.conexao).listarPorPedido(p.getId_Pedidos());
                                    if(detalhes.isEmpty()) {
                                        detailsBox.getChildren().add(criarLabel("Nenhum item registrado para este pedido."));
                                    } else {
                                        float totalGeral = 0;
                                        for(DetalhePedido dt : detalhes) {
                                            String nomeProd = mapaProdutos.getOrDefault(dt.getId_ProdutoDT(), "Produto ID " + dt.getId_ProdutoDT());
                                            float totalItem = (float) (dt.getQuant_pedido() * dt.getPrec_atual());
                                            totalGeral += totalItem;
                                            
                                            HBox itemBox = new HBox(15);
                                            itemBox.setAlignment(Pos.CENTER_LEFT);
                                            itemBox.setStyle("-fx-border-color: #333333; -fx-border-width: 0 0 1 0; -fx-padding: 8px 5px;");
                                            
                                            Label lblQtd = new Label(dt.getQuant_pedido() + "x");
                                            lblQtd.setTextFill(Color.WHITE);
                                            lblQtd.setFont(Font.font("Segoe UI", javafx.scene.text.FontWeight.BOLD, 15));
                                            lblQtd.setPrefWidth(45);
                                            lblQtd.setMinWidth(javafx.scene.layout.Region.USE_PREF_SIZE);

                                            VBox infoBox = new VBox(2);
                                            infoBox.setAlignment(Pos.CENTER_LEFT);
                                            
                                            Label lblNome = new Label(nomeProd);
                                            lblNome.setTextFill(Color.WHITE);
                                            lblNome.setFont(Font.font("Segoe UI", 14));
                                            
                                            Label lblPrecoUnitario = new Label("R$ " + String.format(java.util.Locale.US, "%.2f", dt.getPrec_atual()) + " un");
                                            lblPrecoUnitario.setTextFill(Color.web("#888888"));
                                            lblPrecoUnitario.setFont(Font.font("Segoe UI", 12));
                                            
                                            infoBox.getChildren().addAll(lblNome, lblPrecoUnitario);
                                            
                                            javafx.scene.layout.Region itemSpacer = new javafx.scene.layout.Region();
                                            HBox.setHgrow(itemSpacer, javafx.scene.layout.Priority.ALWAYS);
                                            
                                            Label lblTotalItem = new Label("R$ " + String.format(java.util.Locale.US, "%.2f", totalItem));
                                            lblTotalItem.setTextFill(Color.WHITE);
                                            lblTotalItem.setFont(Font.font("Segoe UI", javafx.scene.text.FontWeight.BOLD, 14));
                                            lblTotalItem.setMinWidth(javafx.scene.layout.Region.USE_PREF_SIZE);
                                            
                                            itemBox.getChildren().addAll(lblQtd, infoBox, itemSpacer, lblTotalItem);
                                            detailsBox.getChildren().add(itemBox);
                                        }
                                        
                                        HBox rodapeBox = new HBox();
                                        rodapeBox.setAlignment(Pos.CENTER_RIGHT);
                                        rodapeBox.setStyle("-fx-padding: 10px 5px 0 5px;");
                                        Label lblTotalGeral = new Label("Total do Pedido: R$ " + String.format(java.util.Locale.US, "%.2f", totalGeral));
                                        lblTotalGeral.setTextFill(Color.web("#2ecc71"));
                                        lblTotalGeral.setFont(Font.font("Segoe UI", javafx.scene.text.FontWeight.BOLD, 16));
                                        rodapeBox.getChildren().add(lblTotalGeral);
                                        detailsBox.getChildren().add(rodapeBox);
                                    }
                                } catch(SQLException ex) {
                                    ex.printStackTrace();
                                    detailsBox.getChildren().add(criarLabel("Erro ao carregar detalhes."));
                                } finally {
                                    Conexao.desconectar();
                                }
                            }
                        }
                    });
                    
                    cardContainer.getChildren().addAll(row, detailsBox);
                    listContainer.getChildren().add(cardContainer);
                }
            }
        } catch (SQLException e) {
            // // // e.printStackTrace();
        } finally {
            Conexao.desconectar();
        }
    }

    private void atualizarPedido(Pedido p) {
        try {
            Conexao.conectar();
            new pedidoDAO(Conexao.conexao).atualizar(p);
            mostrarAviso("Pedido atualizado!");
            carregarListaPedidos();
        } catch (SQLException e) {
            // // // e.printStackTrace();
        } finally {
            Conexao.desconectar();
        }
    }

    private void deletarPedido(int id) {
        if (confirmarExclusao()) {
            boolean sucesso = false;
            try {
                Conexao.conectar();
                new pedidoDAO(Conexao.conexao).deletar(id);
                sucesso = true;
            } catch (SQLException e) {
                // // // e.printStackTrace();
                mostrarAviso("Erro ao deletar: apenas pedidos pendentes podem ser excluídos.");
            } finally {
                Conexao.desconectar();
            }
            if (sucesso) carregarListaPedidos();
        }
    }

    private void atualizarEstoqueDoPedido(int idPedido, boolean adicionar) {
        try {
            Conexao.conectar();
            List<DetalhePedido> detalhes = new DetalhePedidoDAO(Conexao.conexao).listarPorPedido(idPedido);
            ProdutoDAO produtoDAO = new ProdutoDAO(Conexao.conexao);
            List<Produto> todosProdutos = produtoDAO.listar();
            
            for (DetalhePedido dp : detalhes) {
                for (Produto prod : todosProdutos) {
                    if (prod.getIdProduto() == dp.getId_ProdutoDT()) {
                        int novaQtd = adicionar 
                            ? prod.getQuantAtual() + dp.getQuant_pedido() 
                            : prod.getQuantAtual() - dp.getQuant_pedido();
                            
                        prod.setQuantAtual(Math.max(0, novaQtd));
                        produtoDAO.atualizar(prod);
                        break;
                    }
                }
            }
        } catch (SQLException e) {
            // e.printStackTrace();
            mostrarAviso("Erro ao atualizar o estoque dos produtos.");
        } finally {
            Conexao.desconectar();
        }
    }

    // PRODUTOS
    private void carregarListaProdutos() {
        listContainer.getChildren().clear();
        try {
            Conexao.conectar();
            List<Produto> lista = new ProdutoDAO(Conexao.conexao).listar();
            if (lista.isEmpty()) {
                listContainer.getChildren().add(criarLabel("Nenhum produto cadastrado."));
            } else {
                for (Produto p : lista) {
                    VBox cardContainer = new VBox(10);
                    cardContainer.setStyle("-fx-background-color: #1a1a1a; -fx-background-radius: 8px; -fx-border-color: #333; -fx-border-radius: 8px; -fx-padding: 15px;");
                    
                    HBox row = new HBox(10);
                    row.setAlignment(Pos.CENTER_LEFT);
                    
                    Label lblInfo = criarLabel("Produto #" + p.getIdProduto() + "  |  Nome:");
                    lblInfo.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
                    
                    TextField tfNome = new TextField(p.getNomeProduto());
                    tfNome.setPrefWidth(130);
                    
                    Label lblQtd = criarLabel("Qtd:");
                    lblQtd.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
                    TextField tfQtd = new TextField(String.valueOf(p.getQuantAtual()));
                    tfQtd.setPrefWidth(50);
                    tfQtd.setStyle("-fx-alignment: center;");

                    Label lblVlr = criarLabel("R$:");
                    lblVlr.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
                    TextField tfVlr = new TextField(String.format(java.util.Locale.US, "%.2f", p.getVlrUnitario()));
                    tfVlr.setPrefWidth(60);
                    tfVlr.setStyle("-fx-alignment: center;");
                    
                    Button btnSalvar = criarBotaoIcone("refresh.svg", "default");
                    btnSalvar.setOnAction(e -> {
                        try {
                            p.setNomeProduto(tfNome.getText());
                            p.setQuantAtual(Integer.parseInt(tfQtd.getText()));
                            p.setVlrUnitario(Float.parseFloat(tfVlr.getText()));
                            atualizarProduto(p);
                        } catch (NumberFormatException ex) {
                            mostrarAviso("Valores numéricos inválidos.");
                        }
                    });

                    Button btnDeletar = criarBotaoIcone("trash.svg", "danger");
                    btnDeletar.setOnAction(e -> deletarProduto(p.getIdProduto()));
                    
                    javafx.scene.layout.Region spacer = new javafx.scene.layout.Region();
                    HBox.setHgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

                    row.getChildren().addAll(lblInfo, tfNome, lblQtd, tfQtd, lblVlr, tfVlr, spacer, btnSalvar, btnDeletar);
                    cardContainer.getChildren().add(row);
                    listContainer.getChildren().add(cardContainer);
                }
            }
        } catch (SQLException e) {
        // e.printStackTrace();
        } finally {
            Conexao.desconectar();
        }
    }

    private void atualizarProduto(Produto p) {
        try {
            Conexao.conectar();
            new ProdutoDAO(Conexao.conexao).atualizar(p);
            mostrarAviso("Produto atualizado!");
            carregarListaProdutos();
        } catch (SQLException e) {
        // e.printStackTrace();
        } finally {
            Conexao.desconectar();
        }
    }

    private void deletarProduto(int id) {
        if (confirmarExclusao()) {
            boolean sucesso = false;
            try {
                Conexao.conectar();
                new ProdutoDAO(Conexao.conexao).deletar(id);
                sucesso = true;
            } catch (SQLException e) {
            // e.printStackTrace();
                mostrarAviso("Erro ao deletar: este produto pode estar associado a um pedido.");
            } finally {
                Conexao.desconectar();
            }
            if (sucesso) carregarListaProdutos();
        }
    }

    private boolean confirmarExclusao() {
        Alert alert = AlertUtils.criarAlerta(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmar");
        alert.setHeaderText("Excluir Registro");
        alert.setContentText("Tem certeza de que deseja excluir este registro?");
        return alert.showAndWait().get() == ButtonType.OK;
    }

    private void mostrarAviso(String msg) {
        Alert alert = AlertUtils.criarAlerta(Alert.AlertType.INFORMATION);
        alert.setContentText(msg);
        alert.show();
    }
}

/*

DOCUMENTAÇÃO


A classe TelaConsulta provê a interface gráfica para consulta, atualização e
exclusão de registros de categorias, fornecedores, pedidos e produtos no sistema.

Estrutura e Atributos:
 - (Linha 29) listContainer : Contêiner dinâmico do tipo VBox que renderiza a lista
  de registros da aba selecionada (categorias, fornecedores, pedidos ou produtos).

Métodos de Construção Visual e Navegação:
 - (Linha 31) getScene (): Inicializa a tela com uma barra de navegação superior para alternar
  entre as visualizações e um painel rolável (ScrollPane) acoplado ao listContainer.
 - (Linha 82) criarAba (String): Fábrica auxiliar para padronização de botões de navegação.
 - (Linha 565) criarBotaoIcone (String, String): Carrega arquivos vetoriais SVG a partir do subdiretório
  de ícones e instancia um botão estilizado de acordo com o contexto (padrão, perigo ou info).
 - (Linha 117) lerSvg (String): Lê o arquivo SVG e extrai o atributo do caminho ("path") para renderização vetorial.

Métodos de Gerenciamento de Categoria:
 - (Linha 143) carregarListaCategorias (): Recupera as categorias e renderiza cartões dinâmicos com inputs
  de edição e botões de exclusão e atualização.
 - (Linha 188) atualizarCategoria (Categoria): Persiste alterações cadastrais de uma categoria.
 - (Linha 201) deletarCategoria (int): Remove logicamente/fisicamente uma categoria por meio de categoriaDAO.

Métodos de Gerenciamento de Fornecedor:
 - (Linha 219) carregarListaFornecedores (): Recupera os fornecedores cadastrados e os exibe em cartões
  para edição direta de atributos e deleção.
 - (Linha 264) atualizarFornecedor (Fornecedor): Persiste as modificações no registro do fornecedor.
 - (Linha 277) deletarFornecedor (int): Exclui o fornecedor correspondente via fornecedorDAO.

Métodos de Gerenciamento de Pedido:
 - (Linha 295) carregarListaPedidos (): Renderiza os pedidos cadastrados, exibindo a data formatada, o status
  e permitindo a expansão de um subpainel com os itens (DetalhePedido) do pedido correspondente.
 - (Linha 461) atualizarPedido (Pedido): Grava no banco de dados o novo status do pedido.
 - (Linha 474) deletarPedido (int): Permite a exclusão física do pedido caso este esteja com status pendente.
 - (Linha 491) atualizarEstoqueDoPedido (int, boolean): Implementa a regra de negócios pela qual a alteração do
  status do pedido para "Entregue" incrementa as quantidades correspondentes nos produtos associados,
  ou decrementa no caso de cancelamento/retorno de status.

Métodos de Gerenciamento de Produto:
 - (Linha 520) carregarListaProdutos (): Renderiza os produtos cadastrados em cartões informativos contendo campos
  editáveis de nome, quantidade em estoque e valor unitário.
 - (Linha 583) atualizarProduto (Produto): Invoca o ProdutoDAO para salvar em banco os novos valores do produto.
 - (Linha 596) deletarProduto (int): Remove o registro do produto especificado.

Diálogos de Interação:
 - (Linha 613) confirmarExclusao (): Exibe uma caixa de diálogo de confirmação (Alert do tipo CONFIRMATION).
 - (Linha 621) mostrarAviso (String): Apresenta caixa de diálogo informativa (Alert do tipo INFORMATION).
*/




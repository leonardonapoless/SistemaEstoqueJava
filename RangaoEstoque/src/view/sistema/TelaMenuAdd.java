package view.sistema;
import view.Principal;

import view.estoque.*;
import view.compras.*;
import view.suporte.*;

import model.Pedido;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class TelaMenuAdd {

    public Scene getScene() {
        VBox root = new VBox(70);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #121212;");

        VBox menuBox = new VBox(15);
        menuBox.setAlignment(Pos.CENTER);
        menuBox.setMaxWidth(200);
      
        Button btnAddPedido = criarBotao("Adicionar Pedido");

        btnAddPedido.setOnAction(e -> {
            long milis = System.currentTimeMillis();
            java.sql.Date dataAtual = new java.sql.Date(milis);
            Pedido novoPedido = new Pedido(0, "A", dataAtual);
            Principal.mudarTela(new TelaAddDetalhePedido(novoPedido).getScene());
        });
        
        Button btnAddProduto = criarBotao("Adicionar Produto");
        btnAddProduto.setOnAction(e -> Principal.mudarTela(new TelaAddProduto().getScene()));

        Button btnAddFornecedor = criarBotao("Adicionar Fornecedor");
        btnAddFornecedor.setOnAction(e -> Principal.mudarTela(new TelaAddFornecedor().getScene()));
        
        Button btnAddCategoria = criarBotao("Adicionar Categoria");
        btnAddCategoria.setOnAction(e -> Principal.mudarTela(new TelaAddCategoria().getScene()));
        
        Button btnVoltar = criarBotao("VOLTAR");
        btnVoltar.setOnAction(e -> Principal.mudarTela(new TelaMenu().getScene()));

        // Criar Logo SVG Branco
        javafx.scene.Node logoContainer = criarLogoSvg();

        menuBox.getChildren().addAll(btnAddProduto, btnAddPedido, btnAddFornecedor, btnAddCategoria, btnVoltar);
        root.getChildren().addAll(logoContainer, menuBox);

        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(getClass().getResource("/view/styles.css").toExternalForm());
        return scene;
    }

    private javafx.scene.Node criarLogoSvg() {
        String pathD = "";
        try {
            java.io.InputStream is = getClass().getResourceAsStream("/view/icons/logo-white.svg");
            if (is != null) {
                try (java.util.Scanner scanner = new java.util.Scanner(is, "UTF-8").useDelimiter("\\A")) {
                    String content = scanner.hasNext() ? scanner.next() : "";
                    java.util.regex.Matcher m = java.util.regex.Pattern.compile("d=\"([^\"]+)\"").matcher(content);
                    if (m.find()) {
                        pathD = m.group(1);
                    }
                }
            }
        } catch (Exception e) {
            // ignore
        }

        if (pathD == null || pathD.isEmpty()) {
            pathD = "M 33 76 L 33 24 h 18 a 16 16 0 0 1 0 32 h -18 M 45 56 L 65 76";
        }

        javafx.scene.shape.SVGPath path1 = new javafx.scene.shape.SVGPath();
        path1.setContent(pathD);
        path1.setFill(Color.TRANSPARENT);
        path1.setStroke(Color.WHITE);
        path1.setStrokeWidth(18);
        path1.setStrokeLineCap(javafx.scene.shape.StrokeLineCap.ROUND);
        path1.setStrokeLineJoin(javafx.scene.shape.StrokeLineJoin.ROUND);

        javafx.scene.shape.SVGPath path2 = new javafx.scene.shape.SVGPath();
        path2.setContent(pathD);
        path2.setFill(Color.TRANSPARENT);
        path2.setStroke(Color.web("#121212"));
        path2.setStrokeWidth(10);
        path2.setStrokeLineCap(javafx.scene.shape.StrokeLineCap.ROUND);
        path2.setStrokeLineJoin(javafx.scene.shape.StrokeLineJoin.ROUND);

        javafx.scene.shape.SVGPath path3 = new javafx.scene.shape.SVGPath();
        path3.setContent(pathD);
        path3.setFill(Color.TRANSPARENT);
        path3.setStroke(Color.WHITE);
        path3.setStrokeWidth(4);
        path3.setStrokeLineCap(javafx.scene.shape.StrokeLineCap.ROUND);
        path3.setStrokeLineJoin(javafx.scene.shape.StrokeLineJoin.ROUND);

        javafx.scene.Group logoGroup = new javafx.scene.Group(path1, path2, path3);
        logoGroup.setScaleX(1.8);
        logoGroup.setScaleY(1.8);

        javafx.scene.layout.StackPane logoContainer = new javafx.scene.layout.StackPane(logoGroup);
        logoContainer.setPrefSize(100, 100);
        logoContainer.setMinSize(100, 100);
        logoContainer.setMaxSize(100, 100);
        return logoContainer;
    }

    private Button criarBotao(String texto) {
        Button btn = new Button(texto);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setPrefHeight(40);
        btn.getStyleClass().add("btn-default");
        btn.setOnMouseEntered(e -> AnimacaoUtils.hoverIn(btn));
        btn.setOnMouseExited(e -> AnimacaoUtils.hoverOut(btn));
        return btn;
    }
}

/*

DOCUMENTAÇÃO


A classe TelaMenuAdd gerencia a interface gráfica do submenu de cadastros do sistema utilizando JavaFX.

Métodos:
 - (Linha 20) getScene (): Constrói e retorna a cena contendo o menu com opções para adicionar produtos, pedidos, fornecedores e categorias, além de carregar estilos e componentes visuais.
 - (Linha 61) criarLogoSvg (): Carrega e renderiza o logotipo em formato vetorial SVG a partir dos recursos do sistema.
 - (Linha 117) criarBotao (String (Linha 118) texto ): Método auxiliar que instancia e estiliza botões do menu com comportamentos de animação visual de hover predefinidos.
*/





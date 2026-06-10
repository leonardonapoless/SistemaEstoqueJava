package view.estoque;
import view.Principal;
import view.sistema.*;

import view.suporte.*;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class TelaAddCategoria {

    private TextField tfAddCategoria;

    public Scene getScene() {
        VBox root = new VBox(40);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));
        root.setStyle("-fx-background-color: #121212;");

        Label lblTitulo = new Label("CATEGORIA");
        lblTitulo.setFont(Font.font("Segoe UI", 18));
        lblTitulo.setTextFill(Color.web("#888888"));

        VBox form = new VBox(20);
        form.setMaxWidth(300);
        form.setAlignment(Pos.CENTER);

        tfAddCategoria = new TextField();
        tfAddCategoria.setPromptText("NOME DA CATEGORIA");
        tfAddCategoria.setPrefHeight(35);

        Button btnAdicionar = new Button("ADICIONAR");
        btnAdicionar.setMaxWidth(Double.MAX_VALUE);
        btnAdicionar.setPrefHeight(35);
        btnAdicionar.getStyleClass().add("btn-default");
        btnAdicionar.setOnMouseEntered(e -> AnimacaoUtils.hoverIn(btnAdicionar));
        btnAdicionar.setOnMouseExited(e -> AnimacaoUtils.hoverOut(btnAdicionar));
        btnAdicionar.setOnAction(e -> handleCategoria(form));

        Button btnVoltar = new Button("VOLTAR");
        btnVoltar.setMaxWidth(Double.MAX_VALUE);
        btnVoltar.setPrefHeight(35);
        btnVoltar.getStyleClass().add("btn-default");
        btnVoltar.setOnMouseEntered(e -> AnimacaoUtils.hoverIn(btnVoltar));
        btnVoltar.setOnMouseExited(e -> AnimacaoUtils.hoverOut(btnVoltar));
        btnVoltar.setOnAction(e -> Principal.mudarTela(new TelaMenuAdd().getScene()));

        form.getChildren().addAll(tfAddCategoria, btnAdicionar, btnVoltar);
        root.getChildren().addAll(lblTitulo, form);

        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(getClass().getResource("/view/styles.css").toExternalForm());
        return scene;
    }

    private void handleCategoria(VBox form) {
        if (!tfAddCategoria.getText().trim().isEmpty()) {
            model.Categoria c = new model.Categoria(0, tfAddCategoria.getText().trim());
            new controller.categoriaController(c).salvarcategoria();
            
            tfAddCategoria.clear();
        } else {
            AnimacaoUtils.shakeError(form);
        }
    }
}

/*

DOCUMENTAÇÃO


A classe TelaAddCategoria é responsável por prover a interface gráfica
para inserção de novas categorias de produtos no estoque.

Estrutura e Atributos:
 - (Linha 35) tfAddCategoria : Campo de texto de entrada para o nome da nova categoria.

Métodos Principais:
 - (Linha 21) getScene (): Constói a árvore de componentes visuais do JavaFX, aplicando
  estilos e configurando listeners e comportamentos de animação para os botões.
 - (Linha 63) handleCategoria (VBox): Valida se a entrada de texto está vazia. Se for válida,
  instancia a classe Categoria e delega a gravação ao categoriaController.
  Se for inválida, dispara o efeito visual de erro na interface gráfica.
*/





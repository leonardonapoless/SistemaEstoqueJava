package view.compras;
import view.Principal;
import view.sistema.*;

import view.suporte.*;

import controller.fornecedorController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import model.Fornecedor;

public class TelaAddFornecedor {

    private TextField tfFornecedor;

    public Scene getScene() {
        VBox root = new VBox(40);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));
        root.setStyle("-fx-background-color: #121212;");

        Label lblTitulo = new Label("FORNECEDOR");
        lblTitulo.setFont(Font.font("Segoe UI", 18));
        lblTitulo.setTextFill(Color.web("#888888"));

        VBox form = new VBox(20);
        form.setMaxWidth(300);
        form.setAlignment(Pos.CENTER);

        tfFornecedor = new TextField();
        tfFornecedor.setPromptText("NOME DO FORNECEDOR");
        tfFornecedor.setPrefHeight(35);

        Button btnAdicionar = new Button("ADICIONAR");
        btnAdicionar.setMaxWidth(Double.MAX_VALUE);
        btnAdicionar.setPrefHeight(35);
        btnAdicionar.getStyleClass().add("btn-default");
        btnAdicionar.setOnMouseEntered(e -> AnimacaoUtils.hoverIn(btnAdicionar));
        btnAdicionar.setOnMouseExited(e -> AnimacaoUtils.hoverOut(btnAdicionar));
        btnAdicionar.setOnAction(e -> handleFornecedor(form));

        Button btnVoltar = new Button("VOLTAR");
        btnVoltar.setMaxWidth(Double.MAX_VALUE);
        btnVoltar.setPrefHeight(35);
        btnVoltar.getStyleClass().add("btn-default");
        btnVoltar.setOnMouseEntered(e -> AnimacaoUtils.hoverIn(btnVoltar));
        btnVoltar.setOnMouseExited(e -> AnimacaoUtils.hoverOut(btnVoltar));
        btnVoltar.setOnAction(e -> Principal.mudarTela(new TelaMenuAdd().getScene()));

        form.getChildren().addAll(tfFornecedor, btnAdicionar, btnVoltar);
        root.getChildren().addAll(lblTitulo, form);

        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(getClass().getResource("/view/styles.css").toExternalForm());
        return scene;
    }

    private void handleFornecedor(VBox form) {
        if (!tfFornecedor.getText().trim().isEmpty()) {
            Fornecedor f = new Fornecedor(tfFornecedor.getText().trim());
            f.setId_Fornecedor(0); 
            new fornecedorController(f).salvarFornecedor();
            
            tfFornecedor.clear();
        } else {
            AnimacaoUtils.shakeError(form);
        }
    }
}

/*

DOCUMENTAÇÃO


A classe TelaAddFornecedor é responsável por construir a interface gráfica
para cadastro de novos fornecedores no sistema.

Estrutura e Atributos:
 - (Linha 37) tfFornecedor : Campo de entrada de texto destinado ao nome do fornecedor.

Métodos Principais:
 - (Linha 23) getScene (): Inicializa e configura os elementos visuais da interface (JavaFX),
  incluindo o layout do formulário, estilos e eventos associados aos botões.
 - (Linha 65) handleFornecedor (VBox): Valida a entrada do usuário. Se o campo contiver texto
  válido, cria uma instância do modelo Fornecedor e aciona o fornecedorController
  para persistência no banco de dados. Caso contrário, aciona a animação de erro.
*/




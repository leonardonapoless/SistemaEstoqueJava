/*
 * TRABALHO DE PROGRAMAÇÃO ORIENTADA A OBJETOS (POO)
 * ALUNOS INTEGRANTES:
 * - Leonardo Napoles Silva Borba
 * - Pedro Henrique Vieira Pedrosa
 * 
 * TEMA: Sistema de Estoque para Restaurante (Rangão)
 */
package view;
import view.sistema.*;

import view.suporte.*;

import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.application.Application;

public class Principal extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        
        TelaMenu telaMenu = new TelaMenu();
        Scene scene = telaMenu.getScene();
        
        // Configura a janela
        stage.setTitle("Sistema de Estoque - Rangão");
        try {
            stage.getIcons().add(new javafx.scene.image.Image(getClass().getResourceAsStream("/view/icons/app-icon.png")));
        } catch (Exception e) {
            System.err.println("Aviso: Não foi possível carregar o ícone do aplicativo.");
        }
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    public static void mudarTela(Scene scene) {
        if (primaryStage != null) {
            scene.setFill(javafx.scene.paint.Color.web("#121212"));
            
            // seta opacity 0 antes do setScene pra evitar o glitch
            scene.getRoot().setOpacity(0);
            scene.getRoot().setTranslateY(15);
            
            primaryStage.setScene(scene);
            primaryStage.centerOnScreen();
            
            AnimacaoUtils.fadeSlideUp(scene.getRoot(), 400, 15);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}

/*

DOCUMENTAÇÃO


A classe Principal é o ponto de entrada da aplicação JavaFX, estendendo a classe Application.
Gerencia a janela principal (Stage) e realiza o controle de navegação e transição entre as cenas (Scenes) do sistema.

Estrutura e Métodos:
 - Atributos: 
 - (Linha 45) primaryStage (Stage): Instância estática que armazena a janela principal da aplicação, possibilitando o acesso global ao contêiner visual do JavaFX.
 - Métodos: 
 - (Linha 15) start (Stage): Ponto de partida do ciclo de vida da interface gráfica JavaFX. Configura a janela inicial, define o ícone do aplicativo, carrega a cena da tela de menu (TelaMenu) e exibe o palco.
 - (Linha 33) getPrimaryStage (): Retorna a referência estática da janela principal.
 - (Linha 37) mudarTela (Scene): Atualiza a cena atual do palco por outra informada por parâmetro. Aplica uma cor de fundo, reinicia os parâmetros visuais de opacidade e posicionamento vertical da nova cena e dispara uma transição suave de fade e deslizamento (AnimacaoUtils.fadeSlideUp).
 - (Linha 52) main (String[]): Invoca o método launch(args) da API JavaFX para disparar a inicialização da aplicação.
*/




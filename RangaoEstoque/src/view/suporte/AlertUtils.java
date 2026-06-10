package view.suporte;


import javafx.scene.control.Alert;
import javafx.scene.control.DialogPane;
import javafx.stage.StageStyle;

public final class AlertUtils {

    public static Alert criarAlerta(Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        estilizarAlerta(alert);
        return alert;
    }

    public static Alert criarAlerta(Alert.AlertType tipo, String contentText, javafx.scene.control.ButtonType... buttons) {
        Alert alert = new Alert(tipo, contentText, buttons);
        estilizarAlerta(alert);
        return alert;
    }

    private static void estilizarAlerta(Alert alert) {
        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.getStylesheets().add(AlertUtils.class.getResource("/view/styles.css").toExternalForm());
        dialogPane.getStyleClass().add("meu-alert");
        
        alert.setHeaderText(null);
        if (view.Principal.getPrimaryStage() != null) {
            alert.initOwner(view.Principal.getPrimaryStage());
        }
        alert.initStyle(StageStyle.TRANSPARENT);
        
        dialogPane.getScene().setFill(javafx.scene.paint.Color.TRANSPARENT);
        dialogPane.setGraphic(criarIcone(alert.getAlertType()));
        
        // animacao modal: fade + scale (sem translateY que clipava o stage)
        dialogPane.setOpacity(0);
        dialogPane.setScaleX(0.95);
        dialogPane.setScaleY(0.95);

        alert.setOnShown(e -> {
            javafx.animation.FadeTransition fade = new javafx.animation.FadeTransition(javafx.util.Duration.millis(250), dialogPane);
            fade.setToValue(1.0);
            javafx.animation.ScaleTransition scale = new javafx.animation.ScaleTransition(javafx.util.Duration.millis(250), dialogPane);
            scale.setToX(1.0);
            scale.setToY(1.0);
            new javafx.animation.ParallelTransition(fade, scale).play();
        });

        // animação de escurecimento do background
        alert.setOnShowing(e -> {

            if (view.Principal.getPrimaryStage() != null && view.Principal.getPrimaryStage().getScene() != null) {
                javafx.scene.Node root = view.Principal.getPrimaryStage().getScene().getRoot();
                javafx.scene.effect.ColorAdjust darken = new javafx.scene.effect.ColorAdjust();
                darken.setBrightness(0);
                root.setEffect(darken);
                
                javafx.animation.Timeline timeline = new javafx.animation.Timeline(
                    new javafx.animation.KeyFrame(javafx.util.Duration.ZERO, 
                        new javafx.animation.KeyValue(darken.brightnessProperty(), 0)
                    ),
                    new javafx.animation.KeyFrame(javafx.util.Duration.millis(250), 
                        new javafx.animation.KeyValue(darken.brightnessProperty(), -0.5)
                    )
                );
                timeline.play();
            }
        });

        alert.setOnHidden(e -> {
            if (view.Principal.getPrimaryStage() != null && view.Principal.getPrimaryStage().getScene() != null) {
                javafx.scene.Node root = view.Principal.getPrimaryStage().getScene().getRoot();
                if (root.getEffect() instanceof javafx.scene.effect.ColorAdjust) {
                    javafx.scene.effect.ColorAdjust darken = (javafx.scene.effect.ColorAdjust) root.getEffect();
                    
                    javafx.animation.Timeline timeline = new javafx.animation.Timeline(
                        new javafx.animation.KeyFrame(javafx.util.Duration.ZERO, 
                            new javafx.animation.KeyValue(darken.brightnessProperty(), -0.5)
                        ),
                        new javafx.animation.KeyFrame(javafx.util.Duration.millis(200), 
                            new javafx.animation.KeyValue(darken.brightnessProperty(), 0)
                        )
                    );
                    timeline.setOnFinished(ev -> root.setEffect(null));
                    timeline.play();
                } else {
                    root.setEffect(null);
                }
            }
        });
    }

    private static javafx.scene.Node criarIcone(Alert.AlertType tipo) {
        String imagePath = "/view/icons/info.png";
        
        switch (tipo) {
            case ERROR:
                imagePath = "/view/icons/error.png";
                break;
            case WARNING:
                imagePath = "/view/icons/warning.png";
                break;
            case INFORMATION:
                imagePath = "/view/icons/info.png";
                break;
            case CONFIRMATION:
                imagePath = "/view/icons/success.png";
                break;
            default:
                return null;
        }
        
        javafx.scene.image.Image img = new javafx.scene.image.Image(AlertUtils.class.getResource(imagePath).toExternalForm(), 48, 48, true, true);
        javafx.scene.image.ImageView imageView = new javafx.scene.image.ImageView(img);
        
        return imageView;
    }
}

/*

DOCUMENTAÇÃO


A classe AlertUtils fornece métodos utilitários estáticos para a criação,
estilização e animação de caixas de diálogo (Alert) na interface gráfica.

Métodos principais:
 - (Linha 16) criarAlerta (Alert.AlertType (Linha 94) tipo ): Cria e retorna uma instância de Alert configurada com o estilo customizado.
 - (Linha 16) criarAlerta (Alert.AlertType (Linha 94) tipo , String (Linha 16) contentText , ButtonType... (Linha 16) buttons ): Sobrecarga que permite definir o texto e os botões de ação do alerta.
 - (Linha 22) estilizarAlerta (Alert Alert): Aplica folhas de estilo (CSS) customizadas ao DialogPane, define a janela principal como proprietária do alerta, configura a transparência do estágio e associa as transições de animação de entrada (escala e esmaecimento). Adicionalmente, escurece temporariamente a interface em segundo plano enquanto o alerta é exibido e restaura o brilho original ao fechá-lo.
 - (Linha 94) criarIcone (Alert.AlertType (Linha 94) tipo ): Retorna um componente gráfico contendo o ícone apropriado (informação, aviso, confirmação ou erro) com base no tipo de alerta.
*/





package view.suporte;

import javafx.animation.FadeTransition;
import javafx.animation.Interpolator;
import javafx.animation.ParallelTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.Node;
import javafx.util.Duration;

public class AnimacaoUtils {

    // curva ease out padrao pra animar suavemente
    private static final Interpolator EASE_OUT = Interpolator.SPLINE(0.25, 0.1, 0.25, 1);

    // faz a tela/elemento aparecer subindo de leve (para transicoes de tela)
    public static void fadeSlideUp(Node node, int duracaoMs, double translateY) {
        node.setOpacity(0);
        node.setTranslateY(translateY);
        
        FadeTransition fade = new FadeTransition(Duration.millis(duracaoMs), node);
        fade.setToValue(1.0);
        fade.setInterpolator(EASE_OUT);
        
        TranslateTransition slide = new TranslateTransition(Duration.millis(duracaoMs), node);
        slide.setToY(0);
        slide.setInterpolator(EASE_OUT);
        
        ParallelTransition pt = new ParallelTransition(fade, slide);
        pt.play();
    }

    // so um fade in basico
    public static void fadeIn(Node node, int duracaoMs) {
        node.setOpacity(0);
        FadeTransition fade = new FadeTransition(Duration.millis(duracaoMs), node);
        fade.setToValue(1);
        fade.setInterpolator(EASE_OUT);
        fade.play();
    }

    // animação hover
    public static void hoverIn(Node node) {
        TranslateTransition tt = new TranslateTransition(Duration.millis(100), node);
        tt.setToY(-1);
        tt.setInterpolator(EASE_OUT);
        tt.play();
    }
    
    // desfaz o hover
    public static void hoverOut(Node node) {
        TranslateTransition tt = new TranslateTransition(Duration.millis(100), node);
        tt.setToY(0);
        tt.setInterpolator(EASE_OUT);
        tt.play();
    }

    // treme o elemento pros lados quando der erro na validacao
    public static void shakeError(Node node) {
        TranslateTransition tt = new TranslateTransition(Duration.millis(50), node);
        tt.setByX(10);
        tt.setCycleCount(4);
        tt.setAutoReverse(true);
        tt.playFromStart();
    }
}

/*

DOCUMENTAÇÃO


A classe AnimacaoUtils oferece métodos utilitários estáticos para a aplicação
de transições visuais e efeitos de animação em elementos gráficos (Node)
da interface JavaFX.

Constantes e Atributos:
 - EASE_OUT: Interpolador de curva Spline customizado para suavização de movimento.

Métodos principais:
 - (Linha 16) fadeSlideUp (Node Node, int (Linha 33) duracaoMs , double (Linha 16) translateY ): Realiza uma animação combinada de esmaecimento (FadeTransition) e deslocamento vertical (TranslateTransition) simultâneos para simular a transição de entrada de componentes.
 - (Linha 33) fadeIn (Node Node, int (Linha 33) duracaoMs ): Executa uma transição de esmaecimento simples para tornar um componente visível gradativamente.
 - (Linha 42) hoverIn (Node Node): Desloca o componente verticalmente em -1 pixel para indicar interatividade de foco ou cursor do mouse.
 - (Linha 50) hoverOut (Node Node): Restaura a posição vertical original do componente ao perder o foco ou o cursor do mouse.
 - (Linha 58) shakeError (Node Node): Aplica um efeito de trepidação horizontal rápida para prover feedback visual de erro ou falha de validação no componente fornecido.
*/





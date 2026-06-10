package model;

public abstract class ItemEstoque {
    protected int quantAtual;
    protected float vlrUnitario;
    
    // metodo abstrato exigindo que as subclasses informem seu tipo ex: bebida, carne
    public abstract String getCategoriaItem();

    // sobrecarga de Método: calcular o valor sem e com acrescimo
    public float calcularValorTotalEstoque() {
        return this.quantAtual * this.vlrUnitario;
    }
    
    public float calcularValorTotalEstoque(float taxaAcrescimo) {
        return (this.quantAtual * this.vlrUnitario) * (1 + taxaAcrescimo);
    }
    
    public int getQuantAtual() {
        return quantAtual;
    }

    public void setQuantAtual(int quantAtual) {
        this.quantAtual = quantAtual;
    }

    public float getVlrUnitario() {
        return vlrUnitario;
    }

    public void setVlrUnitario(float vlrUnitario) {
        this.vlrUnitario = vlrUnitario;
    }
}

/*

DOCUMENTAÇÃO


A classe ItemEstoque atua como base abstrata para produtos armazenados no sistema.
Foi criada para unificar a lógica financeira de itens estocáveis.

Estrutura e Métodos:
 - Atributos: `quantAtual` (saldo físico) e `vlrUnitario` (preço do item).
 - calcularValorTotalEstoque(): Exemplo de sobrecarga (Overload). Um método calcula o valor base, o outro aceita uma taxa de acréscimo. Ambos são úteis para gerar relatórios de patrimônio em estoque.
 - getCategoriaItem(): Método abstrato que as subclasses implementam.
*/

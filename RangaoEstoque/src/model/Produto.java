package model;

public class Produto extends ItemEstoque implements IExibivel {
	private int idProduto;
	private String nomeProduto;
	private int idFornecedor;
	private int idCat;
	
	public Produto(int idProduto, String nomeProduto, int idFornecedor, int quantAtual, float vlrUnitario, int idCat){
		this.idProduto = idProduto;
		this.nomeProduto = nomeProduto;
		this.idFornecedor = idFornecedor;
		this.quantAtual = quantAtual; // herdado de ItemEstoque
		this.vlrUnitario = vlrUnitario; // herdado de ItemEstoque
		this.idCat = idCat;
	}

	public int getIdProduto() {
		return idProduto;
	}

	public void setIdProduto(int idProduto) {
		this.idProduto = idProduto;
	}

	public String getNomeProduto() {
		return nomeProduto;
	}

	public void setNomeProduto(String nomeProduto) {
		this.nomeProduto = nomeProduto;
	}

	public int getIdFornecedor() {
		return idFornecedor;
	}

	public void setIdFornecedor(int idFornecedor) {
		this.idFornecedor = idFornecedor;
	}

	public int getIdCat() {
		return idCat;
	}

	public void setIdCat(int idCat) {
		this.idCat = idCat;
	}

    @Override
    public String getCategoriaItem() {
        return "Produto Mapeado";
    }

    @Override
    public String getNomeExibicao() {
        return this.nomeProduto + " (Qtd: " + this.quantAtual + ")";
    }

    @Override
    public String toString() {
        return getNomeExibicao(); // Usa a interface IExibivel na prática!
    }
}

/*

DOCUMENTAÇÃO


A classe Produto representa a entidade de produtos comercializados ou armazenados no sistema.

Estrutura e Métodos:
 - Atributos: 
 - (Linha 24) idProduto (int): Identificador único do produto.
 - (Linha 32) nomeProduto (String): Nome descritivo do produto.
 - (Linha 40) idFornecedor (int): Identificador do fornecedor associado ao produto.
 - (Linha 48) quantAtual (int): Saldo físico atual em estoque.
 - (Linha 56) vlrUnitario (float): Preço de venda ou custo unitário do item.
 - (Linha 64) idCat (int): Identificador da categoria a que pertence o produto.
 - Construtor: 
 - Produto(int, String, int, int, float, int): Inicializa todos os atributos da classe com base nos parâmetros providos.
 - Métodos Sobrescritos: 
 - (Linha 69) toString (): Retorna o nome do produto, facilitando a exibição direta da informação descritiva em componentes de interface.
 - Métodos de Acesso: 
  - Getters e setters públicos provendo controle de escrita e leitura sobre os atributos privados encapsulados.
*/




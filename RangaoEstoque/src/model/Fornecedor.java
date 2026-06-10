package model;

public class Fornecedor implements IExibivel {
	private int id_Fornecedor;
	private String nomeFornecedor;


//Construtor 	
	public Fornecedor( String nomeFornecedor) {
		super();
		setNomeFornecedor(nomeFornecedor);
	}

	// Sobrecarga de construtor
	public Fornecedor() {
		this("");
	}

	// Sobrecarga de método
	public void setNomeFornecedor(String nome, String sufixo) {
		this.nomeFornecedor = nome + " " + sufixo;
	}


//Gets and sets 
	public int getId_Fornecedor() {
		return id_Fornecedor;
	}

	public void setId_Fornecedor(int id_Fornecedor) {
		this.id_Fornecedor = id_Fornecedor;
	}

	public String getNomeFornecedor() {
		return nomeFornecedor;
	}

	public void setNomeFornecedor(String nomeFornecedor) {
		this.nomeFornecedor = nomeFornecedor;
	}

	@Override
	public String getNomeExibicao() {
		return this.nomeFornecedor;
	}

	@Override
	public String toString() {
		return getNomeExibicao(); // Usa a interface na prática
	}
}

/*

DOCUMENTAÇÃO


A classe Fornecedor atua como modelo de dados para representar as entidades de fornecedores no sistema.

Estrutura e Métodos:
 - Atributos: 
 - (Linha 20) id_Fornecedor (int): Código de identificação exclusivo do fornecedor.
 - (Linha 28) nomeFornecedor (String): Nome comercial ou razão social do fornecedor.
 - Construtor: 
 - Fornecedor(String): Inicializa a instância atribuindo o nome do fornecedor por meio do método setNomeFornecedor.
 - Métodos Sobrescritos: 
 - (Linha 33) toString (): Sobrescreve o método padrão para retornar o nome do fornecedor, auxiliando na representação textual em componentes de interface do usuário.
 - Métodos de Acesso: 
  - Getters e setters públicos responsáveis pela leitura e escrita de seus respectivos atributos privados, assegurando o encapsulamento.
*/





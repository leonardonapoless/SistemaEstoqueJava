package model;

public class Categoria implements IExibivel {
	private int id_Categoria;
	private String nomeCategoria;
	
//construtor 
	public Categoria(int id_Categoria, String nomeCategoria) {
		this.id_Categoria = id_Categoria;
		this.nomeCategoria = nomeCategoria;
	}

    @Override
    public String getNomeExibicao() {
        return this.nomeCategoria;
    }

    @Override
    public String toString() {
        return getNomeExibicao(); // Interface aplicada na prática
    }
// gets and sets 

	public int getId_Categoria() {
		return id_Categoria;
	}

	public void setId_Categoria(int id_Categoria) {
		this.id_Categoria = id_Categoria;
	}

	public String getNomeCategoria() {
		return nomeCategoria;
	}

	public void setNomeCategoria(String nomeCategoria) {
		this.nomeCategoria = nomeCategoria;
	}
	
	
}

/*

DOCUMENTAÇÃO


A classe Categoria representa a entidade de categoria de produtos no sistema.
Atua como um modelo de dados contendo os atributos de identificação e descrição da categoria.

Estrutura e Métodos:
 - Atributos: 
 - (Linha 23) id_Categoria (int): Identificador único da categoria.
 - (Linha 31) nomeCategoria (String): Nome descritivo da categoria.
 - Construtor: 
 - Categoria(int, String): Inicializa a instância com o identificador e o nome informados.
 - Métodos Sobrescritos: 
 - (Linha 14) toString (): Retorna o nome da categoria, facilitando a exibição direta em componentes de interface gráfica.
 - Métodos de Acesso: 
 - (Linha 19) getId_Categoria () / (Linha 23) setId_Categoria (int): Leitura e escrita do identificador.
 - (Linha 27) getNomeCategoria () / (Linha 31) setNomeCategoria (String): Leitura e escrita do nome.
*/




package model;

import java.sql.Date;

public class DetalhePedido extends Pedido {
	

	private int id_ProdutoDT;
	private int id_PedidosDT;
	private int quant_pedido;
	private double prec_atual;
	
	private int id_fornecedor;
	
	//construtor
	public DetalhePedido(int id_Pedidos, String status_Pedido, Date data_Pedido, int id_ProdutoDT, int id_PedidosDT,
			int quant_pedido, double prec_atual, int id_fornecedor) {
		super(id_Pedidos, status_Pedido, data_Pedido);
		this.id_ProdutoDT = id_ProdutoDT;
		this.id_PedidosDT = id_PedidosDT;
		this.quant_pedido = quant_pedido;
		this.prec_atual = prec_atual;
		this.id_fornecedor = id_fornecedor;
	}
	
	public int getId_fornecedor() {
		return id_fornecedor;
	}

	public void setId_fornecedor(int id_fornecedor) {
		this.id_fornecedor = id_fornecedor;
	}

	public int getId_ProdutoDT() {
		return id_ProdutoDT;
	}

	public void setId_ProdutoDT(int id_ProdutoDT) {
		this.id_ProdutoDT = id_ProdutoDT;
	}

	public int getId_PedidosDT() {
		return id_PedidosDT;
	}

	public void setId_PedidosDT(int id_PedidosDT) {
		this.id_PedidosDT = id_PedidosDT;
	}

	public int getQuant_pedido() {
		return quant_pedido;
	}

	public void setQuant_pedido(int quant_pedido) {
		this.quant_pedido = quant_pedido;
	}

	public double getPrec_atual() {
		return prec_atual;
	}

	public void setPrec_atual(double prec_atual) {
		this.prec_atual = prec_atual;
	}
}

/*

DOCUMENTAÇÃO


A classe DetalhePedido representa a especialização de um Pedido, contendo os itens e especificações associados.
Herda os atributos básicos da classe Pedido e adiciona detalhes relativos aos produtos adquiridos, quantidades, custos e fornecedores.

Estrutura e Métodos:
 - Atributos: 
 - (Linha 38) id_ProdutoDT (int): Identificador do produto associado ao detalhe do pedido.
 - (Linha 46) id_PedidosDT (int): Identificador do pedido ao qual este item pertence.
 - (Linha 54) quant_pedido (int): Quantidade solicitada do produto.
 - (Linha 62) prec_atual (double): Preço unitário do produto praticado no momento da emissão.
 - (Linha 30) id_fornecedor (int): Identificador do fornecedor do produto.
 - Construtor: 
 - DetalhePedido(int, String, Date, int, int, int, double, int): Inicializa a instância. Invoca o construtor da superclasse (Pedido) via chamada super() para definir os atributos herdados e inicializa os atributos específicos da classe.
 - Métodos de Acesso: 
  - Getters e setters correspondentes para todos os atributos privados da classe, viabilizando o encapsulamento.
*/




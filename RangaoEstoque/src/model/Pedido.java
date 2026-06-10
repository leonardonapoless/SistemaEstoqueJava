package model;

import java.sql.Date;

public class Pedido {
	public int id_Pedidos;
	public String status_Pedido;
	public Date data_Pedido;
	
	
	public Pedido(int id_Pedidos, String status_Pedido, Date data_Pedido) {
		this.id_Pedidos = id_Pedidos;
		this.data_Pedido = data_Pedido;
		this.status_Pedido = status_Pedido;
	}

	public int getId_Pedidos() {
		return id_Pedidos;
	}


	public void setId_Pedidos(int id_Pedidos) {
		this.id_Pedidos = id_Pedidos;
	}


	public String getStatus_Pedido() {
		return status_Pedido;
	}


	public void setStatus_Pedido(String status_Pedido) {
		this.status_Pedido = status_Pedido;
	}


	public Date getData_Pedido() {
		return data_Pedido;
	}


	public void setData_Pedido(Date data_Pedido) {
		this.data_Pedido = data_Pedido;
	}
	
}

/*

DOCUMENTAÇÃO


A classe Pedido atua como o modelo de dados para representação das ordens de compra e pedidos do sistema.

Estrutura e Métodos:
 - Atributos: 
 - (Linha 22) id_Pedidos (int): Identificador numérico do pedido.
 - (Linha 32) status_Pedido (String): Estado atual do processamento do pedido.
 - (Linha 42) data_Pedido (Date): Data de criação ou emissão da ordem.
 - Construtor: 
 - Pedido(int, String, Date): Inicializa a instância atribuindo os parâmetros aos atributos de dados correspondentes.
 - Métodos de Acesso: 
  - Getters e setters públicos destinados à leitura e modificação das variáveis membro, permitindo o controle de acessibilidade aos atributos.
*/





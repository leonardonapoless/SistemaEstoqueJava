USE [DA123_Exerc_G11]
GO


-- criacao das tabelas com os ids gerando sozinhos (identity)

SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
SET ANSI_PADDING ON
GO

-- tabela de categoria
-- coloquei identity 1,1 pro banco gerar os ids sozinho
CREATE TABLE [dbo].[CATEGORIA](
	[ID_CATEGORIA] [smallint] IDENTITY(1,1) NOT NULL,
	[CATEGORIA] [varchar](40) NOT NULL,
	CONSTRAINT [CATEG_id_categoria_PK] PRIMARY KEY CLUSTERED ([ID_CATEGORIA] ASC)
) ON [PRIMARY]
GO

-- tabela de fornecedor
-- fornecedores tbm com id automatico
CREATE TABLE [dbo].[FORNECEDOR](
	[ID_FORNECEDOR] [smallint] IDENTITY(1,1) NOT NULL,
	[FORNECEDOR] [varchar](40) NOT NULL,
	CONSTRAINT [FORN_id_fornecedor_PK] PRIMARY KEY CLUSTERED ([ID_FORNECEDOR] ASC)
) ON [PRIMARY]
GO

-- tabela de pedidos
-- o numero do pedido tbm preenche sozinho
CREATE TABLE [dbo].[PEDIDOS](
	[id_pedido] [smallint] IDENTITY(1,1) NOT NULL,
	[status_pedido] [varchar](20) NOT NULL,
	[data_pedido] [date] NOT NULL,
	CONSTRAINT [PED_id_pedido_PK] PRIMARY KEY CLUSTERED ([id_pedido] ASC)
) ON [PRIMARY]
GO

-- tabela de produtos
-- id produto gerado no automatico
CREATE TABLE [dbo].[PRODUTOS](
	[id_produto] [smallint] IDENTITY(1,1) NOT NULL,
	[nome] [varchar](40) NOT NULL,
	[id_fornecedor] [smallint] NOT NULL,
	[quant_atual] [smallint] NOT NULL,
	[vlr_unitario] [money] NOT NULL,
	[id_categoria] [smallint] NOT NULL,
	CONSTRAINT [PROD_id_produto_PK] PRIMARY KEY CLUSTERED ([id_produto] ASC)
) ON [PRIMARY]
GO

-- tabela detalhe do pedido
-- essa faz a juncao entao pega o id das outras tabelas, nao usa identity aqui
CREATE TABLE [dbo].[DETALHE_PEDIDO](
	[id_pedido] [smallint] NOT NULL,
	[id_produto] [smallint] NOT NULL,
	[quant_pedido] [smallint] NOT NULL,
	[prec_atual] [money] NOT NULL,
	CONSTRAINT [DPED_id_pedido_id_produto_PK] PRIMARY KEY CLUSTERED ([id_pedido] ASC, [id_produto] ASC)
) ON [PRIMARY]
GO

-- tabela de movimentacao do estoque
-- id da movimentacao no automatico
CREATE TABLE [dbo].[MOVIMENTACAO](
	[id_movimentacao] [bigint] IDENTITY(1,1) NOT NULL,
	[id_produto] [smallint] NOT NULL,
	[data] [date] NULL,
	[tipo_movi] [varchar](2) NOT NULL,
	[quantidade] [smallint] NOT NULL,
	CONSTRAINT [MOVI_id_movimentacao_PK] PRIMARY KEY CLUSTERED ([id_movimentacao] ASC)
) ON [PRIMARY]
GO

SET ANSI_PADDING OFF
GO

-- indices, defaults e chaves estrangeiras

-- nao deixa cadastrar produto repetido com o msm nome
ALTER TABLE [dbo].[PRODUTOS] ADD CONSTRAINT [PROD_nome_uq] UNIQUE NONCLUSTERED ([nome] ASC);
GO

-- preenche a data atual e tipo e de entrada se a gnt nao mandar no insert
ALTER TABLE [dbo].[MOVIMENTACAO] ADD CONSTRAINT [MOVI_data_df] DEFAULT (getdate()) FOR [data];
ALTER TABLE [dbo].[MOVIMENTACAO] ADD CONSTRAINT [MOVI_tipo_movi_df] DEFAULT ('E') FOR [tipo_movi];
GO

-- lincando as chaves estrangeiras pra nao quebrar nada
ALTER TABLE [dbo].[DETALHE_PEDIDO] WITH CHECK ADD CONSTRAINT [DPED_id_pedido_FK] FOREIGN KEY([id_pedido]) REFERENCES [dbo].[PEDIDOS] ([id_pedido]);
ALTER TABLE [dbo].[DETALHE_PEDIDO] CHECK CONSTRAINT [DPED_id_pedido_FK];

ALTER TABLE [dbo].[DETALHE_PEDIDO] WITH CHECK ADD CONSTRAINT [DPED_id_produto_FK] FOREIGN KEY([id_produto]) REFERENCES [dbo].[PRODUTOS] ([id_produto]);
ALTER TABLE [dbo].[DETALHE_PEDIDO] CHECK CONSTRAINT [DPED_id_produto_FK];

ALTER TABLE [dbo].[MOVIMENTACAO] WITH CHECK ADD CONSTRAINT [MOVI_id_produto_FK] FOREIGN KEY([id_produto]) REFERENCES [dbo].[PRODUTOS] ([id_produto]);
ALTER TABLE [dbo].[MOVIMENTACAO] CHECK CONSTRAINT [MOVI_id_produto_FK];

ALTER TABLE [dbo].[PRODUTOS] WITH CHECK ADD CONSTRAINT [PROD_id_categoria_FK] FOREIGN KEY([id_categoria]) REFERENCES [dbo].[CATEGORIA] ([ID_CATEGORIA]);
ALTER TABLE [dbo].[PRODUTOS] CHECK CONSTRAINT [PROD_id_categoria_FK];

ALTER TABLE [dbo].[PRODUTOS] WITH CHECK ADD CONSTRAINT [PROD_id_fornecedor_FK] FOREIGN KEY([id_fornecedor]) REFERENCES [dbo].[FORNECEDOR] ([ID_FORNECEDOR]);
ALTER TABLE [dbo].[PRODUTOS] CHECK CONSTRAINT [PROD_id_fornecedor_FK];
GO

-- travando dados pra barrar coisa q n faz sentido
ALTER TABLE [dbo].[MOVIMENTACAO] WITH CHECK ADD CONSTRAINT [MOVI_quantidade_ck] CHECK (([quantidade]>(0)));
ALTER TABLE [dbo].[MOVIMENTACAO] CHECK CONSTRAINT [MOVI_quantidade_ck];

ALTER TABLE [dbo].[MOVIMENTACAO] WITH CHECK ADD CONSTRAINT [MOVI_tipo_movi_ck] CHECK (([tipo_movi]='E' OR [tipo_movi]='S'));
ALTER TABLE [dbo].[MOVIMENTACAO] CHECK CONSTRAINT [MOVI_tipo_movi_ck];
GO
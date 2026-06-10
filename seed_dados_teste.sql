-- SEED DE DADOS VERÍDICOS (B2B) - SISTEMA RANGÃO ESTOQUE
-- Foco: Mercado Food Service em Belo Horizonte / Minas Gerais
-- Rodar no banco DA123_Exerc_G11 (SQL Server)
-- ATENÇÃO: ESTE SCRIPT LIMPA O BANCO ANTES DE INSERIR

USE [DA123_Exerc_G11]
GO

-- 1. LIMPEZA TOTAL (Garante que o banco fique vazio)
DELETE FROM DETALHE_PEDIDO;
DELETE FROM MOVIMENTACAO;
DELETE FROM PRODUTOS;
DELETE FROM PEDIDOS;
DELETE FROM FORNECEDOR;
DELETE FROM CATEGORIA;

-- Resetando os contadores de ID para começar do 1 novamente
DBCC CHECKIDENT ('CATEGORIA', RESEED, 0);
DBCC CHECKIDENT ('FORNECEDOR', RESEED, 0);
DBCC CHECKIDENT ('PRODUTOS', RESEED, 0);
DBCC CHECKIDENT ('PEDIDOS', RESEED, 0);
DBCC CHECKIDENT ('MOVIMENTACAO', RESEED, 0);
GO

-- 1. CATEGORIAS (Foco em Restaurante/Lanchonete Mineira)
INSERT INTO CATEGORIA (CATEGORIA) VALUES ('Bebidas Não Alcoólicas');
INSERT INTO CATEGORIA (CATEGORIA) VALUES ('Bebidas Alcoólicas');
INSERT INTO CATEGORIA (CATEGORIA) VALUES ('Carnes e Embutidos');
INSERT INTO CATEGORIA (CATEGORIA) VALUES ('Congelados (Food Service)');
INSERT INTO CATEGORIA (CATEGORIA) VALUES ('Laticínios e Queijos');
INSERT INTO CATEGORIA (CATEGORIA) VALUES ('Mercearia e Condimentos');
INSERT INTO CATEGORIA (CATEGORIA) VALUES ('Panificação e Confeitaria');
INSERT INTO CATEGORIA (CATEGORIA) VALUES ('Hortifrúti (CeasaMinas)');
INSERT INTO CATEGORIA (CATEGORIA) VALUES ('Embalagens / Descartáveis');
INSERT INTO CATEGORIA (CATEGORIA) VALUES ('Limpeza Profissional');
GO

-- 2. FORNECEDORES (Empresas Reais de BH, Contagem e Região)
INSERT INTO FORNECEDOR (FORNECEDOR) VALUES ('Coca-Cola FEMSA Brasil (BH)');
INSERT INTO FORNECEDOR (FORNECEDOR) VALUES ('Ambev S.A. (CD Contagem)');
INSERT INTO FORNECEDOR (FORNECEDOR) VALUES ('Distribuidora Souza Pinto (BH)');
INSERT INTO FORNECEDOR (FORNECEDOR) VALUES ('MegaG Alimentos (BH)');
INSERT INTO FORNECEDOR (FORNECEDOR) VALUES ('Nova Safra Food Service (Contagem)');
INSERT INTO FORNECEDOR (FORNECEDOR) VALUES ('Topfood Alimentos (Nova Lima)');
INSERT INTO FORNECEDOR (FORNECEDOR) VALUES ('Interceres Distribuidora (BH)');
INSERT INTO FORNECEDOR (FORNECEDOR) VALUES ('Box Hortifruti - CeasaMinas');
INSERT INTO FORNECEDOR (FORNECEDOR) VALUES ('JM Food Service (Grande BH)');
INSERT INTO FORNECEDOR (FORNECEDOR) VALUES ('Laticínios Viçosa');
GO

-- 3. PRODUTOS (Preços realistas de atacado em BH - R$)
-- Bebidas Não Alcoólicas (Femsa/Ambev)
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Coca-Cola Original 2L (Fardo c/ 6)',           1, 120, 63.00,  1);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Coca-Cola Lata 350ml (Cx 12)',                 1, 40,  35.50,  1);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Guaraná Antarctica 2L (Fardo c/ 6)',         2, 90,  48.00,  1);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Água Mineral Copasa 500ml (Cx 12)',            1, 50,  14.50,  1);

-- Bebidas Alcoólicas (Ambev)
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Cerveja Brahma Duplo Malte LATA (Cx 12)',      2, 60,  41.90,  2);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Cerveja Heineken Long Neck 330ml (Cx 6)',      2, 40,  39.00,  2);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Cerveja Wals Pilsen 600ml (Cx 12)',          2, 15,  135.00, 2);

-- Carnes e Embutidos (Souza Pinto)
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Hambúrguer Bovino Artesanal 180g (24un)',    3, 20, 115.00, 3);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Picanha Bovina Maturatta (Peça ~1.2kg)',       3, 10, 89.90,  3);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Linguiça de Pernil c/ Queijo (Pct 5kg)',       3, 15, 110.00, 3);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Bacon Defumado Artesanal (Peça ~2kg)',         3, 12, 65.00,  3);

-- Congelados (MegaG Alimentos)
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Batata Frita Crinkle McCain (2.5kg)',          4, 40, 48.90,  4);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Pão de Queijo Congelado (Pct 1kg)',            4, 30, 22.50,  4);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Anéis de Cebola Empanados (1kg)',              4, 12, 39.90,  4);

-- Laticínios e Queijos (Interceres / Viçosa)
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Queijo Minas Padrão (Peça ~1kg)',              7, 15, 45.00,  5);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Queijo Cheddar Fatiado Polenghi (1kg)',        7, 20, 52.00,  5);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Requeijão Culinário Catupiry (1.5kg)',         7, 10, 58.90,  5);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Doce de Leite Viçosa (Lata 800g)',             10, 25, 42.00,  5);

-- Mercearia e Condimentos (Nova Safra / Topfood)
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Maionese Profissional Heinz (Balde 3kg)',      6, 10, 82.00,  6);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Ketchup Heinz (Sachê 144un)',                  6, 25, 49.90,  6);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Farinha de Trigo Especial (Saco 5kg)',         5, 30, 24.50,  6);

-- Panificação (Nova Safra)
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Pão de Hambúrguer Brioche (Pct 6un)',          5, 50, 14.50,  7);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Pão Sírio / Pita (Pct 10un)',                  5, 20, 12.80,  7);

-- Hortifrúti (CeasaMinas)
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Tomate Longa Vida Extra (Caixa 20kg)',         8,  5, 140.00, 8);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Alface Americana (Engradado 12un)',            8,  8, 38.00,  8);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Cebola Pêra Nacional (Saco 20kg)',             8,  4, 85.00,  8);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Batata Lavada Padrão (Saco 50kg)',             8,  3, 160.00, 8);

-- Embalagens e Limpeza (JM Food Service)
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Caixa Hambúrguer Kraft (Pct 100un)',           9, 20, 52.00,  9);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Saco Delivery Kraft M (Pct 100un)',            9, 30, 38.00,  9);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Guardanapo Papel TV (Fardo 2000un)',           9, 15, 32.50,  9);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Detergente Neutro Profissional (5L)',          9,  8, 34.90,  10);
INSERT INTO PRODUTOS (nome, id_fornecedor, quant_atual, vlr_unitario, id_categoria) VALUES ('Desengordurante Pesado Cozinha (5L)',          9,  5, 48.00,  10);
GO

-- 4. PEDIDOS (Simulação Real de Compras de uma Hamburgueria Mineira)
INSERT INTO PEDIDOS (status_pedido, data_pedido) VALUES ('E', '2026-05-15');
INSERT INTO PEDIDOS (status_pedido, data_pedido) VALUES ('E', '2026-05-20');
INSERT INTO PEDIDOS (status_pedido, data_pedido) VALUES ('E', '2026-05-25');
INSERT INTO PEDIDOS (status_pedido, data_pedido) VALUES ('E', '2026-05-28');
INSERT INTO PEDIDOS (status_pedido, data_pedido) VALUES ('E', '2026-05-30');
INSERT INTO PEDIDOS (status_pedido, data_pedido) VALUES ('C', '2026-06-01');
INSERT INTO PEDIDOS (status_pedido, data_pedido) VALUES ('C', '2026-06-02');
INSERT INTO PEDIDOS (status_pedido, data_pedido) VALUES ('A', '2026-06-03');
GO

-- 5. DETALHE_PEDIDO (Os itens de cada pedido acima)
-- Pedido 1: Embalagens e Limpeza (JM Food Service)
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (1, 28, 10, 52.00);
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (1, 29, 15, 38.00);
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (1, 30,  8, 32.50);
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (1, 31,  4, 34.90);

-- Pedido 2: Congelados (MegaG Alimentos)
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (2, 12, 10, 48.90);
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (2, 13, 10, 22.50);
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (2, 14,  5, 39.90);

-- Pedido 3: Bebidas (Coca-Cola e Ambev)
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (3, 1, 15, 63.00);
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (3, 2, 15, 35.50);
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (3, 5, 20, 41.90);
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (3, 7,  5, 135.00);

-- Pedido 4: Hortifruti (CeasaMinas)
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (4, 24,  2, 140.00);
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (4, 25,  3, 38.00);
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (4, 26,  1, 85.00);
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (4, 27,  1, 160.00);

-- Pedido 5: Carnes e Frios (Souza Pinto / Interceres / Viçosa)
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (5, 8,  10, 115.00);
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (5, 10,  5, 110.00);
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (5, 16,  8, 52.00);
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (5, 18,  5, 42.00);

-- Pedido 6 (Confirmado): Pães Frescos (Nova Safra)
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (6, 22, 15, 14.50);
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (6, 23, 10, 12.80);

-- Pedido 7 (Confirmado): Reforço CeasaMinas
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (7, 24,  1, 140.00);
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (7, 25,  2, 38.00);

-- Pedido 8 (Pendente): Fim de Semana (Bebidas)
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (8, 6,  15, 39.00);
INSERT INTO DETALHE_PEDIDO (id_pedido, id_produto, quant_pedido, prec_atual) VALUES (8, 2,  10, 35.50);
GO

-- 6. MOVIMENTAÇÃO (Registro do Histórico de Entradas/Saídas)
-- Entradas (Referentes aos pedidos Entregues)
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (28, '2026-05-15', 'E', 10);
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (29, '2026-05-15', 'E', 15);
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (30, '2026-05-15', 'E', 8);
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (31, '2026-05-15', 'E', 4);

INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (12, '2026-05-20', 'E', 10);
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (13, '2026-05-20', 'E', 10);
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (14, '2026-05-20', 'E', 5);

INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (1,  '2026-05-25', 'E', 15);
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (2,  '2026-05-25', 'E', 15);
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (5,  '2026-05-25', 'E', 20);
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (7,  '2026-05-25', 'E', 5);

INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (24, '2026-05-28', 'E', 2);
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (25, '2026-05-28', 'E', 3);
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (26, '2026-05-28', 'E', 1);
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (27, '2026-05-28', 'E', 1);

INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (8,  '2026-05-30', 'E', 10);
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (10, '2026-05-30', 'E', 5);
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (16, '2026-05-30', 'E', 8);
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (18, '2026-05-30', 'E', 5);

-- Saídas (Consumo diário do restaurante operando na última semana)
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (8,  '2026-05-31', 'S', 2);
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (22, '2026-05-31', 'S', 4);
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (16, '2026-05-31', 'S', 1);
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (2,  '2026-05-31', 'S', 3);
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (13, '2026-06-01', 'S', 2);
INSERT INTO MOVIMENTACAO (id_produto, data, tipo_movi, quantidade) VALUES (28, '2026-06-01', 'S', 1);
GO

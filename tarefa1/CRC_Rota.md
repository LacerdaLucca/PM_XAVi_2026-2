# Cartão CRC — Rota

| | |
|---|---|
| **Classe** | Rota |
| **Descrição** | Ligação fixa entre uma cidade de origem e uma cidade de destino. O código tem quatro dígitos: os dois primeiros são a origem e os dois últimos, o destino. Um voo é uma rota em uma data. |

| Responsabilidades | Colaboradores |
|---|---|
| Armazenar origem e destino | **Cidade** — fornece os códigos de dois dígitos |
| Gerar o código de quatro dígitos | **Voo** — forma o código XAV + código da rota |
| Recusar origem igual ao destino | |
| Informar se liga uma origem e um destino pedidos | **App** — gera todas as rotas a partir das cidades |

## Exemplo

| Rota | Origem | Destino | Código da rota | Código do voo |
|---|---|---|---|---|
| Belo Horizonte – Recife | 13 | 50 | 1350 | XAV1350 |

A mesma rota pode ter vários voos, um para cada data.

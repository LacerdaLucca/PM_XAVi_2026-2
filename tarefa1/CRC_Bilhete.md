# Cartão CRC — Bilhete

| | |
|---|---|
| **Classe** | Bilhete |
| **Descrição** | Produto vendido a um cliente. Encadeia um ou mais voos, valida a conexão e calcula o preço de venda. |

| Responsabilidades | Colaboradores |
|---|---|
| Guardar os voos, o cliente e a data de emissão | **Voo** — data, preço base, origem e destino |
| Aceitar um voo seguinte só se a origem for o destino do anterior e a data for a mesma ou o dia seguinte | **Cliente** — dono do bilhete |
| Calcular o preço de venda | **Cidade** — origem inicial e destino final |
| Informar origem inicial, destino final e a lista de voos sem expor a lista interna | |

## Preço

| Voos | Cálculo | Exemplo |
|---|---|---|
| 1 | 100% do voo | R$ 500 |
| 2 | 60% do mais caro + 40% do segundo | 60%×500 + 40%×400 = R$ 460 |
| 3 ou mais | 60% + 40% + 10% de cada voo restante | 460 + 10%×300 = R$ 490 |

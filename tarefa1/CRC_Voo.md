# Cartão CRC — Voo

| | |
|---|---|
| **Classe** | Voo |
| **Descrição** | Uma rota em uma data. O código é sempre `XAV` seguido do código da rota. Todas as aeronaves levam até 150 passageiros. O preço base é definido no cadastro. |

| Responsabilidades | Colaboradores |
|---|---|
| Guardar rota, data, preço base e assentos ocupados | **Rota** — origem, destino e código |
| Informar o código do voo (`XAV` + código da rota) | **Bilhete** — pede origem, destino, data e preço |
| Informar vagas e ocupar um assento | **Cliente** — ocupa o assento na compra |
| Dizer se outro voo pode ser o trecho seguinte (destino = origem do próximo; mesmo dia ou dia seguinte) | **Bilhete** — valida a sequência |
| Dizer se é o mesmo voo na mesma data | |

## Exemplo

O voo `XAV1350` é sempre Belo Horizonte–Recife. Pode ocorrer em várias datas, cada data com o seu preço base e os seus 150 lugares.

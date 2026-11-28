package xavi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;

class BilheteTest {

    private final LocalDate hoje = LocalDate.of(2026, 11, 27);
    private final Cliente cliente = new Cliente("Ana", "Silva", 1);

    @Test
    void precoDeUmDoisETresVoos() {
        Bilhete um = bilhete(voo(Cidade.BELO_HORIZONTE, Cidade.RECIFE, hoje, 500));
        assertEquals(500, um.calcularPrecoFinal(), 0.001);

        Bilhete dois = bilhete(voo(Cidade.BELO_HORIZONTE, Cidade.FORTALEZA, hoje, 500));
        assertTrue(dois.adicionarVoo(voo(Cidade.FORTALEZA, Cidade.RECIFE, hoje, 400)));
        assertEquals(460, dois.calcularPrecoFinal(), 0.001);

        Bilhete tres = bilhete(voo(Cidade.BELO_HORIZONTE, Cidade.FORTALEZA, hoje, 500));
        assertTrue(tres.adicionarVoo(voo(Cidade.FORTALEZA, Cidade.RECIFE, hoje, 400)));
        assertTrue(tres.adicionarVoo(voo(Cidade.RECIFE, Cidade.JOAO_PESSOA, hoje, 300)));
        assertEquals(490, tres.calcularPrecoFinal(), 0.001);
    }

    @Test
    void aceitaConexaoERejeitaQuebraDeCidadeOuDeData() {
        Bilhete bilhete = bilhete(voo(Cidade.BELO_HORIZONTE, Cidade.FORTALEZA, hoje, 500));
        assertTrue(bilhete.adicionarVoo(voo(Cidade.FORTALEZA, Cidade.SAO_LUIS, hoje.plusDays(1), 200)));
        assertEquals(Cidade.BELO_HORIZONTE, bilhete.getOrigemInicial());
        assertEquals(Cidade.SAO_LUIS, bilhete.getDestinoFinal());

        Bilhete quebrado = bilhete(voo(Cidade.BELO_HORIZONTE, Cidade.FORTALEZA, hoje, 500));
        assertFalse(quebrado.adicionarVoo(voo(Cidade.RECIFE, Cidade.NATAL, hoje, 200)));
        assertFalse(quebrado.adicionarVoo(voo(Cidade.FORTALEZA, Cidade.RECIFE, hoje.plusDays(2), 200)));
        assertFalse(quebrado.adicionarVoo(voo(Cidade.FORTALEZA, Cidade.RECIFE, hoje.minusDays(1), 200)));
        assertEquals(1, quebrado.getQuantidadeVoos());
    }

    @Test
    void getVoosNaoExpoeAListaInterna() {
        Bilhete bilhete = bilhete(voo(Cidade.BELO_HORIZONTE, Cidade.RECIFE, hoje, 500));
        List<Voo> copia = bilhete.getVoos();
        copia.clear();
        assertEquals(1, bilhete.getQuantidadeVoos());
    }

    private Bilhete bilhete(Voo primeiro) {
        return new Bilhete(cliente, primeiro);
    }

    private Voo voo(Cidade origem, Cidade destino, LocalDate data, double preco) {
        return new Voo(new Rota(origem, destino), data, preco);
    }
}

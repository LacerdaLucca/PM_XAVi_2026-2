package xavi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

class VooTest {

    private final LocalDate hoje = LocalDate.of(2026, 11, 27);
    private final Rota bhRecife = new Rota(Cidade.BELO_HORIZONTE, Cidade.RECIFE);

    @Test
    void codigoPrecoECapacidade() {
        Voo voo = new Voo(bhRecife, hoje, 500);
        assertEquals("XAV1350", voo.getCodigo());
        assertEquals(500, voo.getPrecoBase(), 0.001);
        assertEquals(150, Voo.CAPACIDADE);
        assertEquals(150, voo.vagasDisponiveis());
        assertTrue(voo.temVaga());
    }

    @Test
    void ocupaAssentoERecusaLotacao() {
        Voo voo = new Voo(bhRecife, hoje, 100);
        voo.ocuparAssento();
        assertEquals(1, voo.getAssentosOcupados());
        assertEquals(149, voo.vagasDisponiveis());
        for (int i = 0; i < 149; i++) {
            voo.ocuparAssento();
        }
        assertFalse(voo.temVaga());
        assertThrows(IllegalStateException.class, voo::ocuparAssento);
    }

    @Test
    void conexaoNoMesmoDiaOuNoDiaSeguinte() {
        Voo primeiro = new Voo(bhRecife, hoje, 400);
        Rota continuacao = new Rota(Cidade.RECIFE, Cidade.NATAL);
        assertTrue(primeiro.podeSerSeguidoPor(new Voo(continuacao, hoje, 200)));
        assertTrue(primeiro.podeSerSeguidoPor(new Voo(continuacao, hoje.plusDays(1), 200)));
        assertFalse(primeiro.podeSerSeguidoPor(new Voo(continuacao, hoje.plusDays(2), 200)));
        assertFalse(primeiro.podeSerSeguidoPor(new Voo(continuacao, hoje.minusDays(1), 200)));
        Rota outraOrigem = new Rota(Cidade.FORTALEZA, Cidade.NATAL);
        assertFalse(primeiro.podeSerSeguidoPor(new Voo(outraOrigem, hoje, 200)));
    }

    @Test
    void mesmoVooNaMesmaData() {
        Voo um = new Voo(bhRecife, hoje, 300);
        Voo outro = new Voo(new Rota(Cidade.BELO_HORIZONTE, Cidade.RECIFE), hoje, 900);
        Voo outroDia = new Voo(bhRecife, hoje.plusDays(1), 300);
        assertTrue(um.mesmoVooEData(outro));
        assertFalse(um.mesmoVooEData(outroDia));
    }
}

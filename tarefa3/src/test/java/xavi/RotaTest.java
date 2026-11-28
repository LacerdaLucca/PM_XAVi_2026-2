package xavi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RotaTest {

    @Test
    void codigoDeBeloHorizonteParaRecife() {
        Rota rota = new Rota(Cidade.BELO_HORIZONTE, Cidade.RECIFE);
        assertEquals("1350", rota.getCodigo());
        assertEquals(Cidade.BELO_HORIZONTE, rota.getOrigem());
        assertEquals(Cidade.RECIFE, rota.getDestino());
        assertTrue(rota.liga(Cidade.BELO_HORIZONTE, Cidade.RECIFE));
        assertFalse(rota.liga(Cidade.RECIFE, Cidade.BELO_HORIZONTE));
    }

    @Test
    void rejeitaOrigemIgualAoDestino() {
        assertThrows(IllegalArgumentException.class,
                () -> new Rota(Cidade.NATAL, Cidade.NATAL));
    }
}

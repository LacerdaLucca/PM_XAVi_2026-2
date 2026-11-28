package xavi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

class ClienteTest {

    @Test
    void compraBilheteETotaliza() {
        Cliente cliente = new Cliente("Ana", "Silva", 10);
        Voo voo = new Voo(new Rota(Cidade.BELO_HORIZONTE, Cidade.RECIFE), LocalDate.of(2026, 12, 1), 500);
        Bilhete bilhete = new Bilhete(cliente, voo);

        cliente.comprarBilhete(bilhete);

        assertEquals(1, voo.getAssentosOcupados());
        assertEquals(500, cliente.calcularTotalGasto(), 0.001);
        String relatorio = cliente.gerarRelatorio();
        assertTrue(relatorio.contains("Ana Silva"));
        assertTrue(relatorio.contains("500,00") || relatorio.contains("500.00"));
    }

    @Test
    void naoCompraBilheteDeOutroClienteNemSemVaga() {
        Cliente ana = new Cliente("Ana", "Silva", 10);
        Cliente bia = new Cliente("Bia", "Souza", 11);
        Voo voo = new Voo(new Rota(Cidade.NATAL, Cidade.RECIFE), LocalDate.of(2026, 12, 2), 200);
        Bilhete bilhete = new Bilhete(bia, voo);

        assertThrows(IllegalArgumentException.class, () -> ana.comprarBilhete(bilhete));

        for (int i = 0; i < Voo.CAPACIDADE; i++) {
            voo.ocuparAssento();
        }
        assertThrows(IllegalStateException.class, () -> bia.comprarBilhete(bilhete));
        assertEquals(0, bia.calcularTotalGasto(), 0.001);
    }
}

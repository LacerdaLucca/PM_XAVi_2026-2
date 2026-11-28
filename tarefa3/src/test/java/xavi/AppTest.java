package xavi;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void percorreOFluxoAteACompra() {
        String roteiro = String.join("\n",
                "1", "Ana", "Silva", "10",
                "3", "2", "01/12/2026", "500",
                "4", "1", "3", "01/12/2026",
                "5", "1", "1", "0",
                "6", "1", "1",
                "0",
                "");
        ByteArrayOutputStream saida = new ByteArrayOutputStream();
        App app = new App(
                new ByteArrayInputStream(roteiro.getBytes(StandardCharsets.UTF_8)),
                new PrintStream(saida, true, StandardCharsets.UTF_8));

        app.loopPrincipal();

        String texto = saida.toString(StandardCharsets.UTF_8);
        assertTrue(texto.contains("30 rotas geradas."));
        assertTrue(texto.contains("XAV1350"));
        assertTrue(texto.contains("Bilhete criado"));
        assertTrue(texto.contains("Bilhete comprado"));
    }
}

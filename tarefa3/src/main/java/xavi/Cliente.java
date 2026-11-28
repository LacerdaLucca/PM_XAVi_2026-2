package xavi;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Cliente da agência. Compra bilhetes e informa o total gasto.
 */
public class Cliente {
    private final String nome;
    private final String sobrenome;
    private final int numeroRegistro;
    private final List<Bilhete> bilhetes;

    public Cliente(String nome, String sobrenome, int numeroRegistro) {
        if (nome == null || nome.isBlank() || sobrenome == null || sobrenome.isBlank()) {
            throw new IllegalArgumentException("Nome e sobrenome são obrigatórios.");
        }
        if (numeroRegistro <= 0) {
            throw new IllegalArgumentException("Número de registro deve ser positivo.");
        }
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.numeroRegistro = numeroRegistro;
        this.bilhetes = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public int getNumeroRegistro() {
        return numeroRegistro;
    }

    public void comprarBilhete(Bilhete bilhete) {
        if (bilhete == null) {
            throw new IllegalArgumentException("Bilhete obrigatório.");
        }
        if (bilhete.getCliente() != this) {
            throw new IllegalArgumentException("O bilhete pertence a outro cliente.");
        }
        if (bilhetes.contains(bilhete)) {
            throw new IllegalStateException("Bilhete já comprado.");
        }
        for (Voo voo : bilhete.getVoos()) {
            if (!voo.temVaga()) {
                throw new IllegalStateException("Voo " + voo.getCodigo() + " sem vaga.");
            }
        }
        for (Voo voo : bilhete.getVoos()) {
            voo.ocuparAssento();
        }
        bilhetes.add(bilhete);
    }

    public double calcularTotalGasto() {
        double total = 0;
        for (Bilhete bilhete : bilhetes) {
            total += bilhete.calcularPrecoFinal();
        }
        return total;
    }

    public String gerarRelatorio() {
        StringBuilder relatorio = new StringBuilder();
        relatorio.append(String.format("Cliente %d - %s %s%n", numeroRegistro, nome, sobrenome));
        if (bilhetes.isEmpty()) {
            relatorio.append("Nenhum bilhete comprado.");
        } else {
            for (Bilhete bilhete : bilhetes) {
                relatorio.append(bilhete).append(System.lineSeparator());
            }
        }
        relatorio.append(String.format(Locale.forLanguageTag("pt-BR"),
                "%nTotal gasto: R$ %.2f", calcularTotalGasto()));
        return relatorio.toString();
    }

    @Override
    public String toString() {
        return nome + " " + sobrenome + " (" + numeroRegistro + ")";
    }
}

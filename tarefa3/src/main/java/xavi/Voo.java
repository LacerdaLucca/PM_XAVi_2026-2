package xavi;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

/**
 * Uma rota operada em uma data. O código é XAV + código da rota.
 */
public class Voo {
    public static final int CAPACIDADE = 150;
    private static final String PREFIXO = "XAV";
    private static final long MAX_DIAS_ENTRE_CONEXOES = 1;
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/uuuu");

    private final Rota rota;
    private final LocalDate data;
    private final double precoBase;
    private int assentosOcupados;

    public Voo(Rota rota, LocalDate data, double precoBase) {
        if (rota == null || data == null) {
            throw new IllegalArgumentException("Rota e data são obrigatórias.");
        }
        if (precoBase <= 0) {
            throw new IllegalArgumentException("Preço base deve ser positivo.");
        }
        this.rota = rota;
        this.data = data;
        this.precoBase = precoBase;
    }

    public String getCodigo() {
        return PREFIXO + rota.getCodigo();
    }

    public Rota getRota() {
        return rota;
    }

    public Cidade getOrigem() {
        return rota.getOrigem();
    }

    public Cidade getDestino() {
        return rota.getDestino();
    }

    public LocalDate getData() {
        return data;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public int getAssentosOcupados() {
        return assentosOcupados;
    }

    public int vagasDisponiveis() {
        return CAPACIDADE - assentosOcupados;
    }

    public boolean temVaga() {
        return vagasDisponiveis() > 0;
    }

    public void ocuparAssento() {
        if (!temVaga()) {
            throw new IllegalStateException("Voo " + getCodigo() + " sem vaga.");
        }
        assentosOcupados++;
    }

    public boolean podeSerSeguidoPor(Voo proximo) {
        if (proximo == null) {
            return false;
        }
        long dias = ChronoUnit.DAYS.between(data, proximo.data);
        return getDestino() == proximo.getOrigem()
                && dias >= 0
                && dias <= MAX_DIAS_ENTRE_CONEXOES;
    }

    public boolean mesmoVooEData(Voo outro) {
        return outro != null && getCodigo().equals(outro.getCodigo()) && data.equals(outro.data);
    }

    @Override
    public String toString() {
        return String.format(Locale.forLanguageTag("pt-BR"),
                "%s %s em %s — R$ %.2f (%d vagas)",
                getCodigo(), rota, FORMATO_DATA.format(data), precoBase, vagasDisponiveis());
    }
}

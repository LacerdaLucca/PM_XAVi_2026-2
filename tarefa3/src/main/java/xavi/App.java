package xavi;

import java.io.InputStream;
import java.io.PrintStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Fluxo da XAVi: menu, cadastros, busca, bilhete e compra.
 * Versão inicial do aplicativo, na branch app_v0.1.
 */
public class App {
    private static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("dd/MM/uuuu");

    private final Scanner entrada;
    private final PrintStream saida;
    private final List<Cliente> clientes = new ArrayList<>();
    private final List<Rota> rotas = new ArrayList<>();
    private final List<Voo> voos = new ArrayList<>();
    private final List<Bilhete> bilhetes = new ArrayList<>();

    public App() {
        this(System.in, System.out);
    }

    App(InputStream entrada, PrintStream saida) {
        this.entrada = new Scanner(entrada);
        this.saida = saida;
    }

    public static void main(String[] args) {
        new App().loopPrincipal();
    }

    void mostrarMenu() {
        saida.println();
        saida.println("XAVi — Xulambs Agência de Viagens");
        saida.println("1 - Cadastrar cliente");
        saida.println("2 - Gerar rotas");
        saida.println("3 - Cadastrar voo");
        saida.println("4 - Procurar voos");
        saida.println("5 - Criar bilhete");
        saida.println("6 - Comprar bilhete");
        saida.println("0 - Sair");
    }

    void loopPrincipal() {
        gerarRotas();
        int opcao;
        do {
            mostrarMenu();
            opcao = lerInteiro("Opção: ");
            switch (opcao) {
                case 1 -> cadastrarCliente();
                case 2 -> gerarRotas();
                case 3 -> cadastrarVoo();
                case 4 -> procurarVoos();
                case 5 -> criarBilhete();
                case 6 -> comprarBilhete();
                case 0 -> saida.println("Encerrando.");
                default -> saida.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    void cadastrarCliente() {
        String nome = lerTexto("Nome: ");
        String sobrenome = lerTexto("Sobrenome: ");
        int registro = lerInteiro("Número de registro: ");
        if (nome.isBlank() || sobrenome.isBlank() || registro <= 0) {
            saida.println("Dados inválidos.");
            return;
        }
        for (Cliente cliente : clientes) {
            if (cliente.getNumeroRegistro() == registro) {
                saida.println("Já existe cliente com esse registro.");
                return;
            }
        }
        clientes.add(new Cliente(nome, sobrenome, registro));
        saida.println("Cliente cadastrado.");
    }

    void gerarRotas() {
        if (!rotas.isEmpty()) {
            saida.println(rotas.size() + " rotas já disponíveis.");
            return;
        }
        for (Cidade origem : Cidade.values()) {
            for (Cidade destino : Cidade.values()) {
                if (origem != destino) {
                    rotas.add(new Rota(origem, destino));
                }
            }
        }
        saida.println(rotas.size() + " rotas geradas.");
    }

    void cadastrarVoo() {
        if (rotas.isEmpty()) {
            gerarRotas();
        }
        listarRotas();
        int indice = lerInteiro("Rota: ") - 1;
        if (indice < 0 || indice >= rotas.size()) {
            saida.println("Rota inválida.");
            return;
        }
        LocalDate data = lerData("Data (dd/MM/aaaa): ");
        if (data == null) {
            return;
        }
        double preco = lerDecimal("Preço base: ");
        if (preco <= 0) {
            saida.println("Preço inválido.");
            return;
        }
        Voo novo = new Voo(rotas.get(indice), data, preco);
        for (Voo voo : voos) {
            if (voo.mesmoVooEData(novo)) {
                saida.println("Esse voo já está cadastrado nessa data.");
                return;
            }
        }
        voos.add(novo);
        saida.println("Voo cadastrado: " + novo.getCodigo());
    }

    void procurarVoos() {
        Cidade origem = escolherCidade("Origem: ");
        Cidade destino = escolherCidade("Destino: ");
        if (origem == null || destino == null || origem == destino) {
            saida.println("Origem e destino inválidos.");
            return;
        }
        LocalDate data = lerData("Data (dd/MM/aaaa): ");
        if (data == null) {
            return;
        }
        saida.println("Voos diretos:");
        int diretos = 0;
        for (Voo voo : voos) {
            if (voo.getOrigem() == origem && voo.getDestino() == destino && voo.getData().equals(data)) {
                saida.println(voo);
                diretos++;
            }
        }
        if (diretos == 0) {
            saida.println("Nenhum voo direto.");
        }
        saida.println("Com conexão:");
        int conexoes = 0;
        for (Voo primeiro : voos) {
            if (primeiro.getOrigem() != origem || !primeiro.getData().equals(data)) {
                continue;
            }
            for (Voo segundo : voos) {
                if (primeiro.podeSerSeguidoPor(segundo) && segundo.getDestino() == destino) {
                    saida.println(primeiro.getCodigo() + " e depois " + segundo.getCodigo()
                            + " em " + segundo.getData().format(DATA));
                    conexoes++;
                }
            }
        }
        if (conexoes == 0) {
            saida.println("Nenhuma conexão.");
        }
    }

    void criarBilhete() {
        Cliente cliente = escolherCliente();
        if (cliente == null) {
            return;
        }
        if (voos.isEmpty()) {
            saida.println("Não há voos cadastrados.");
            return;
        }
        listarVoos();
        int primeiro = lerInteiro("Primeiro voo: ") - 1;
        if (primeiro < 0 || primeiro >= voos.size()) {
            saida.println("Voo inválido.");
            return;
        }
        Bilhete bilhete = new Bilhete(cliente, voos.get(primeiro));
        while (true) {
            int proximo = lerInteiro("Próximo voo (0 encerra): ");
            if (proximo == 0) {
                break;
            }
            int indice = proximo - 1;
            if (indice < 0 || indice >= voos.size()) {
                saida.println("Voo inválido.");
                continue;
            }
            if (!bilhete.adicionarVoo(voos.get(indice))) {
                saida.println("Conexão inválida. A origem deve ser o destino anterior, no mesmo dia ou no dia seguinte.");
            }
        }
        bilhetes.add(bilhete);
        saida.println("Bilhete criado: " + bilhete);
    }

    void comprarBilhete() {
        Cliente cliente = escolherCliente();
        if (cliente == null) {
            return;
        }
        List<Bilhete> doCliente = new ArrayList<>();
        for (Bilhete bilhete : bilhetes) {
            if (bilhete.getCliente() == cliente) {
                doCliente.add(bilhete);
            }
        }
        if (doCliente.isEmpty()) {
            saida.println("Esse cliente não tem bilhete para comprar.");
            return;
        }
        for (int i = 0; i < doCliente.size(); i++) {
            saida.println((i + 1) + " - " + doCliente.get(i));
        }
        int indice = lerInteiro("Bilhete: ") - 1;
        if (indice < 0 || indice >= doCliente.size()) {
            saida.println("Bilhete inválido.");
            return;
        }
        Bilhete escolhido = doCliente.get(indice);
        try {
            cliente.comprarBilhete(escolhido);
            bilhetes.remove(escolhido);
            saida.println("Bilhete comprado. Total gasto: " + cliente.calcularTotalGasto());
        } catch (RuntimeException e) {
            saida.println(e.getMessage());
        }
    }

    private void listarRotas() {
        for (int i = 0; i < rotas.size(); i++) {
            saida.println((i + 1) + " - " + rotas.get(i));
        }
    }

    private void listarVoos() {
        for (int i = 0; i < voos.size(); i++) {
            saida.println((i + 1) + " - " + voos.get(i));
        }
    }

    private Cliente escolherCliente() {
        if (clientes.isEmpty()) {
            saida.println("Nenhum cliente cadastrado.");
            return null;
        }
        for (int i = 0; i < clientes.size(); i++) {
            saida.println((i + 1) + " - " + clientes.get(i));
        }
        int indice = lerInteiro("Cliente: ") - 1;
        if (indice < 0 || indice >= clientes.size()) {
            saida.println("Cliente inválido.");
            return null;
        }
        return clientes.get(indice);
    }

    private Cidade escolherCidade(String prompt) {
        Cidade[] cidades = Cidade.values();
        for (int i = 0; i < cidades.length; i++) {
            saida.println((i + 1) + " - " + cidades[i].getNome());
        }
        int indice = lerInteiro(prompt) - 1;
        if (indice < 0 || indice >= cidades.length) {
            return null;
        }
        return cidades[indice];
    }

    private LocalDate lerData(String prompt) {
        try {
            return LocalDate.parse(lerTexto(prompt), DATA);
        } catch (DateTimeParseException e) {
            saida.println("Data inválida.");
            return null;
        }
    }

    private double lerDecimal(String prompt) {
        try {
            return Double.parseDouble(lerTexto(prompt).replace(',', '.'));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private int lerInteiro(String prompt) {
        try {
            return Integer.parseInt(lerTexto(prompt));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private String lerTexto(String prompt) {
        saida.print(prompt);
        if (!entrada.hasNextLine()) {
            return "";
        }
        return entrada.nextLine().trim();
    }
}

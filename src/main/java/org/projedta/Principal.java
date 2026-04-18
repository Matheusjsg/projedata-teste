package org.projedta;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Classe principal do teste prático — executa todas as operações exigidas
 * sobre a lista de funcionários da indústria.
 *
 * <p>Cada bloco do método {@link #main(String[])} corresponde diretamente a
 * um requisito numerado do enunciado (3.1 a 3.12). Os blocos são executados
 * sequencialmente e os resultados impressos no console.</p>
 *
 * <p><b>Formatação adotada:</b></p>
 * <ul>
 *   <li>Datas: {@code dd/MM/yyyy} via {@link DateTimeFormatter}</li>
 *   <li>Valores monetários: locale {@code pt-BR} — separador de milhar
 *       como ponto e decimal como vírgula (ex.: {@code 1.582,72})</li>
 * </ul>
 *
 * @author Matheus Jesus
 * @version 1.0
 * @see Funcionario
 * @see Pessoa
 */
public class Principal {

    /** Remove da lista todos os funcionários com o nome fornecido. */
    public static void removerPorNome(List<Funcionario> lista, String nome) {
        lista.removeIf(f -> f.getNome().equals(nome));
    }

    /** Aplica um percentual de aumento sobre o salário de cada funcionário. */
    public static void aplicarAumento(List<Funcionario> lista, BigDecimal percentual) {
        BigDecimal fator = BigDecimal.ONE.add(percentual);
        lista.forEach(f ->
                f.setSalario(f.getSalario().multiply(fator).setScale(2, RoundingMode.HALF_UP))
        );
    }

    /** Agrupa os funcionários por função. */
    public static Map<String, List<Funcionario>> agruparPorFuncao(List<Funcionario> lista) {
        return lista.stream().collect(Collectors.groupingBy(Funcionario::getFuncao));
    }

    /** Retorna funcionários cujo mês de nascimento esteja entre os meses informados. */
    public static List<Funcionario> filtrarAniversariantes(List<Funcionario> lista, int... meses) {
        Set<Integer> set = new HashSet<>();
        for (int m : meses) set.add(m);
        return lista.stream()
                .filter(f -> set.contains(f.getDataNascimento().getMonthValue()))
                .collect(Collectors.toList());
    }

    /** Retorna o funcionário mais velho (data de nascimento mais antiga). */
    public static Funcionario funcionarioMaisVelho(List<Funcionario> lista) {
        return lista.stream()
                .min(Comparator.comparing(Pessoa::getDataNascimento))
                .orElseThrow(() -> new NoSuchElementException("Lista vazia"));
    }

    /** Retorna uma nova lista ordenada alfabeticamente pelo nome. */
    public static List<Funcionario> ordenarAlfabeticamente(List<Funcionario> lista) {
        return lista.stream()
                .sorted(Comparator.comparing(Pessoa::getNome))
                .collect(Collectors.toList());
    }

    /** Soma os salários de todos os funcionários. */
    public static BigDecimal totalSalarios(List<Funcionario> lista) {
        return lista.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /** Retorna quantos salários mínimos o funcionário recebe (escala 2, HALF_UP). */
    public static BigDecimal multiplosSalarioMinimo(Funcionario f, BigDecimal salarioMinimo) {
        return f.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);
    }

    /**
     * Ponto de entrada da aplicação.
     *
     * <p>Executa, em ordem, todos os requisitos do teste:</p>
     * <ol>
     *   <li>Insere os funcionários na lista.</li>
     *   <li>Remove o funcionário "João".</li>
     *   <li>Imprime a lista completa com formatação.</li>
     *   <li>Aplica aumento de 10% nos salários.</li>
     *   <li>Agrupa funcionários por função em um {@link Map}.</li>
     *   <li>Imprime os funcionários agrupados por função.</li>
     *   <li>Imprime aniversariantes dos meses 10 (outubro) e 12 (dezembro).</li>
     *   <li>Imprime o funcionário mais velho e sua idade.</li>
     *   <li>Imprime a lista em ordem alfabética.</li>
     *   <li>Imprime o total da folha salarial.</li>
     *   <li>Imprime quantos salários mínimos cada funcionário recebe.</li>
     * </ol>
     *
     * @param args argumentos de linha de comando (não utilizados)
     */
    public static void main(String[] args) {

        // Formatador de datas: dd/MM/yyyy (ex.: 18/10/2000)
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // Formatador de números no padrão brasileiro: ponto milhar, vírgula decimal
        NumberFormat nf = NumberFormat.getInstance(new Locale("pt", "BR"));
        nf.setMinimumFractionDigits(2);
        nf.setMaximumFractionDigits(2);

        // ----------------------------------------------------------------
        // 3.1 – Inserir todos os funcionários na mesma ordem da tabela
        // ----------------------------------------------------------------
        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Funcionario("Maria",   LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"),  "Operador"));
        funcionarios.add(new Funcionario("João",    LocalDate.of(1990,  5, 12), new BigDecimal("2284.38"),  "Operador"));
        funcionarios.add(new Funcionario("Caio",    LocalDate.of(1961,  5,  2), new BigDecimal("9836.14"),  "Coordenador"));
        funcionarios.add(new Funcionario("Miguel",  LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice",   LocalDate.of(1995,  1,  5), new BigDecimal("2234.68"),  "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor",  LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"),  "Operador"));
        funcionarios.add(new Funcionario("Arthur",  LocalDate.of(1993,  3, 31), new BigDecimal("4071.84"),  "Contador"));
        funcionarios.add(new Funcionario("Laura",   LocalDate.of(1994,  7,  8), new BigDecimal("3017.45"),  "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003,  5, 24), new BigDecimal("1606.85"),  "Eletricista"));
        funcionarios.add(new Funcionario("Helena",  LocalDate.of(1996,  9,  2), new BigDecimal("2799.93"),  "Gerente"));

        // ----------------------------------------------------------------
        // 3.2 – Remover o funcionário "João" da lista
        // ----------------------------------------------------------------
        funcionarios.removeIf(f -> f.getNome().equals("João"));

        // ----------------------------------------------------------------
        // 3.3 – Imprimir todos os funcionários com formatação de data e valor
        // ----------------------------------------------------------------
        System.out.println("=== 3.3 – Lista de funcionários ===");
        for (Funcionario f : funcionarios) {
            System.out.printf("Nome: %-10s | Nascimento: %s | Salário: R$ %s | Função: %s%n",
                    f.getNome(),
                    f.getDataNascimento().format(fmt),
                    nf.format(f.getSalario()),
                    f.getFuncao());
        }

        // ----------------------------------------------------------------
        // 3.4 – Aumento de 10% no salário de todos os funcionários
        //        BigDecimal.multiply garante precisão; setScale arredonda
        //        para 2 casas decimais usando o método HALF_UP (0,5 → sobe).
        // ----------------------------------------------------------------
        funcionarios.forEach(f ->
                f.setSalario(f.getSalario().multiply(new BigDecimal("1.10")).setScale(2, RoundingMode.HALF_UP))
        );

        // ----------------------------------------------------------------
        // 3.5 – Agrupar funcionários por função em um Map
        //        Chave  → função (String)
        //        Valor  → lista de funcionários daquela função
        // ----------------------------------------------------------------
        Map<String, List<Funcionario>> porFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));

        // ----------------------------------------------------------------
        // 3.6 – Imprimir funcionários agrupados por função
        // ----------------------------------------------------------------
        System.out.println("\n=== 3.6 – Funcionários agrupados por função ===");
        porFuncao.forEach((funcao, lista) -> {
            System.out.println("[ " + funcao + " ]");
            lista.forEach(f ->
                    System.out.printf("  Nome: %-10s | Nascimento: %s | Salário: R$ %s%n",
                            f.getNome(),
                            f.getDataNascimento().format(fmt),
                            nf.format(f.getSalario()))
            );
        });

        // ----------------------------------------------------------------
        // 3.8 – Funcionários aniversariantes nos meses 10 (out) e 12 (dez)
        // ----------------------------------------------------------------
        System.out.println("\n=== 3.8 – Aniversariantes de outubro e dezembro ===");
        funcionarios.stream()
                .filter(f -> f.getDataNascimento().getMonthValue() == 10
                          || f.getDataNascimento().getMonthValue() == 12)
                .forEach(f ->
                        System.out.printf("Nome: %-10s | Nascimento: %s%n",
                                f.getNome(),
                                f.getDataNascimento().format(fmt))
                );

        // ----------------------------------------------------------------
        // 3.9 – Funcionário com maior idade
        //        A data de nascimento mais antiga (min) indica a maior idade.
        //        Period.between calcula os anos completos até hoje.
        // ----------------------------------------------------------------
        System.out.println("\n=== 3.9 – Funcionário mais velho ===");
        Funcionario maisVelho = funcionarios.stream()
                .min(Comparator.comparing(Pessoa::getDataNascimento))
                .orElseThrow();
        int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();
        System.out.printf("Nome: %s | Idade: %d anos%n", maisVelho.getNome(), idade);

        // ----------------------------------------------------------------
        // 3.10 – Imprimir lista de funcionários em ordem alfabética
        // ----------------------------------------------------------------
        System.out.println("\n=== 3.10 – Funcionários em ordem alfabética ===");
        funcionarios.stream()
                .sorted(Comparator.comparing(Pessoa::getNome))
                .forEach(f ->
                        System.out.printf("Nome: %-10s | Nascimento: %s | Salário: R$ %s | Função: %s%n",
                                f.getNome(),
                                f.getDataNascimento().format(fmt),
                                nf.format(f.getSalario()),
                                f.getFuncao())
                );

        // ----------------------------------------------------------------
        // 3.11 – Total dos salários dos funcionários (folha salarial)
        //        Stream.reduce acumula todos os salários partindo de ZERO.
        // ----------------------------------------------------------------
        BigDecimal totalSalarios = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("\n=== 3.11 – Total dos salários ===");
        System.out.println("Total: R$ " + nf.format(totalSalarios));

        // ----------------------------------------------------------------
        // 3.12 – Quantos salários mínimos cada funcionário ganha
        //        Salário mínimo de referência: R$ 1.212,00
        //        Divisão com escala 2 e arredondamento HALF_UP.
        // ----------------------------------------------------------------
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        System.out.println("\n=== 3.12 – Salários em múltiplos do salário mínimo (R$ 1.212,00) ===");
        funcionarios.forEach(f -> {
            BigDecimal multiplos = f.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);
            System.out.printf("Nome: %-10s | Salários mínimos: %s%n",
                    f.getNome(),
                    nf.format(multiplos));
        });
    }
}
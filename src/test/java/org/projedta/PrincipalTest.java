package org.projedta;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class PrincipalTest {

    private List<Funcionario> lista;

    @BeforeEach
    void setUp() {
        lista = new ArrayList<>();
        lista.add(new Funcionario("Maria",   LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"),  "Operador"));
        lista.add(new Funcionario("João",    LocalDate.of(1990,  5, 12), new BigDecimal("2284.38"),  "Operador"));
        lista.add(new Funcionario("Caio",    LocalDate.of(1961,  5,  2), new BigDecimal("9836.14"),  "Coordenador"));
        lista.add(new Funcionario("Miguel",  LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        lista.add(new Funcionario("Alice",   LocalDate.of(1995,  1,  5), new BigDecimal("2234.68"),  "Recepcionista"));
        lista.add(new Funcionario("Heitor",  LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"),  "Operador"));
        lista.add(new Funcionario("Arthur",  LocalDate.of(1993,  3, 31), new BigDecimal("4071.84"),  "Contador"));
        lista.add(new Funcionario("Laura",   LocalDate.of(1994,  7,  8), new BigDecimal("3017.45"),  "Gerente"));
        lista.add(new Funcionario("Heloísa", LocalDate.of(2003,  5, 24), new BigDecimal("1606.85"),  "Eletricista"));
        lista.add(new Funcionario("Helena",  LocalDate.of(1996,  9,  2), new BigDecimal("2799.93"),  "Gerente"));
    }

    // ----------------------------------------------------------------
    // removerPorNome
    // ----------------------------------------------------------------

    @Test
    void removerPorNomeDeveRemoverFuncionarioExistente() {
        Principal.removerPorNome(lista, "João");
        assertTrue(lista.stream().noneMatch(f -> f.getNome().equals("João")));
    }

    @Test
    void removerPorNomeNaoDeveAlterarTamanhoQuandoNomeInexistente() {
        int antes = lista.size();
        Principal.removerPorNome(lista, "Inexistente");
        assertEquals(antes, lista.size());
    }

    @Test
    void removerPorNomeDevePreservarDemaisFuncionarios() {
        Principal.removerPorNome(lista, "João");
        assertEquals(9, lista.size());
    }

    // ----------------------------------------------------------------
    // aplicarAumento
    // ----------------------------------------------------------------

    @Test
    void aplicarAumentoDezPorcentoDeveDobrarMetadeDoSalario() {
        Funcionario f = lista.get(0); // Maria, 2009.44
        Principal.aplicarAumento(lista, new BigDecimal("0.10"));
        assertEquals(new BigDecimal("2210.38"), f.getSalario());
    }

    @Test
    void aplicarAumentoZeroNaoDeveAlterarSalario() {
        BigDecimal salarioOriginal = lista.get(0).getSalario();
        Principal.aplicarAumento(lista, BigDecimal.ZERO);
        assertEquals(salarioOriginal, lista.get(0).getSalario());
    }

    @Test
    void aplicarAumentoDeveAtualizarTodosFuncionarios() {
        List<BigDecimal> antes = lista.stream().map(Funcionario::getSalario).toList();
        Principal.aplicarAumento(lista, new BigDecimal("0.10"));
        for (int i = 0; i < lista.size(); i++) {
            assertTrue(lista.get(i).getSalario().compareTo(antes.get(i)) > 0);
        }
    }

    // ----------------------------------------------------------------
    // agruparPorFuncao
    // ----------------------------------------------------------------

    @Test
    void agruparPorFuncaoDeveConterTodasAsFuncoes() {
        Map<String, List<Funcionario>> mapa = Principal.agruparPorFuncao(lista);
        assertTrue(mapa.containsKey("Operador"));
        assertTrue(mapa.containsKey("Coordenador"));
        assertTrue(mapa.containsKey("Diretor"));
        assertTrue(mapa.containsKey("Gerente"));
    }

    @Test
    void agruparPorFuncaoDeveAgregarsOperadoresCorretamente() {
        Map<String, List<Funcionario>> mapa = Principal.agruparPorFuncao(lista);
        assertEquals(3, mapa.get("Operador").size());
    }

    @Test
    void agruparPorFuncaoDeveAgregarsGerentesCorretamente() {
        Map<String, List<Funcionario>> mapa = Principal.agruparPorFuncao(lista);
        assertEquals(2, mapa.get("Gerente").size());
    }

    // ----------------------------------------------------------------
    // filtrarAniversariantes
    // ----------------------------------------------------------------

    @Test
    void filtrarAniversariantesDeveRetornarNascidosEmOutubro() {
        // Maria (out/10) e Miguel (out/10)
        List<Funcionario> result = Principal.filtrarAniversariantes(lista, 10);
        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(f -> f.getDataNascimento().getMonthValue() == 10));
    }

    @Test
    void filtrarAniversariantesDeveRetornarVazioParaMesSemAniversariante() {
        List<Funcionario> result = Principal.filtrarAniversariantes(lista, 12);
        assertTrue(result.isEmpty());
    }

    @Test
    void filtrarAniversariantesDeveAceitarMultiplosMeses() {
        // out(10) → Maria, Miguel; nov(11) → Heitor
        List<Funcionario> result = Principal.filtrarAniversariantes(lista, 10, 11);
        assertEquals(3, result.size());
    }

    // ----------------------------------------------------------------
    // funcionarioMaisVelho
    // ----------------------------------------------------------------

    @Test
    void funcionarioMaisVelhoDeveSerCaio() {
        // Caio nasceu em 1961, o mais antigo da lista
        Funcionario maisVelho = Principal.funcionarioMaisVelho(lista);
        assertEquals("Caio", maisVelho.getNome());
    }

    @Test
    void funcionarioMaisVelhoDeveLancarExcecaoParaListaVazia() {
        assertThrows(NoSuchElementException.class,
                () -> Principal.funcionarioMaisVelho(new ArrayList<>()));
    }

    // ----------------------------------------------------------------
    // ordenarAlfabeticamente
    // ----------------------------------------------------------------

    @Test
    void ordenarAlfabeticamenteDeveRetornarAliceComoFirst() {
        List<Funcionario> ordenada = Principal.ordenarAlfabeticamente(lista);
        assertEquals("Alice", ordenada.get(0).getNome());
    }

    @Test
    void ordenarAlfabeticamenteDeveRetornarMiguelComoUltimo() {
        List<Funcionario> ordenada = Principal.ordenarAlfabeticamente(lista);
        assertEquals("Miguel", ordenada.get(ordenada.size() - 1).getNome());
    }

    @Test
    void ordenarAlfabeticamenteNaoDeveModificarListaOriginal() {
        String primeiroOriginal = lista.get(0).getNome();
        Principal.ordenarAlfabeticamente(lista);
        assertEquals(primeiroOriginal, lista.get(0).getNome());
    }

    // ----------------------------------------------------------------
    // totalSalarios
    // ----------------------------------------------------------------

    @Test
    void totalSalariosDeveSerSomaCorreta() {
        // Soma dos salários da lista original
        BigDecimal esperado = lista.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        assertEquals(0, esperado.compareTo(Principal.totalSalarios(lista)));
    }

    @Test
    void totalSalariosDeveSerZeroParaListaVazia() {
        assertEquals(BigDecimal.ZERO, Principal.totalSalarios(new ArrayList<>()));
    }

    // ----------------------------------------------------------------
    // multiplosSalarioMinimo
    // ----------------------------------------------------------------

    @Test
    void multiplosSalarioMinimoDeveCalcularCorretamente() {
        // Heitor: 1582.72 / 1212.00 = 1.31
        Funcionario heitor = lista.stream()
                .filter(f -> f.getNome().equals("Heitor"))
                .findFirst().orElseThrow();
        BigDecimal resultado = Principal.multiplosSalarioMinimo(heitor, new BigDecimal("1212.00"));
        assertEquals(new BigDecimal("1.31"), resultado);
    }

    @Test
    void multiplosSalarioMinimoComSalarioIgualAoMinimoDeveRetornarUm() {
        Funcionario f = new Funcionario("Teste", LocalDate.now(), new BigDecimal("1212.00"), "Cargo");
        BigDecimal resultado = Principal.multiplosSalarioMinimo(f, new BigDecimal("1212.00"));
        assertEquals(new BigDecimal("1.00"), resultado);
    }
}
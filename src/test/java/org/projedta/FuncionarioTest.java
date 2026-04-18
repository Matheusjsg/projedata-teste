package org.projedta;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class FuncionarioTest {

    private Funcionario funcionario() {
        return new Funcionario("Maria", LocalDate.of(2000, 10, 18),
                new BigDecimal("2009.44"), "Operador");
    }

    @Test
    void construtorDeveHerdarNomeDePessoa() {
        assertEquals("Maria", funcionario().getNome());
    }

    @Test
    void construtorDeveHerdarDataNascimentoDePessoa() {
        assertEquals(LocalDate.of(2000, 10, 18), funcionario().getDataNascimento());
    }

    @Test
    void construtorDeveAtribuirSalario() {
        assertEquals(new BigDecimal("2009.44"), funcionario().getSalario());
    }

    @Test
    void construtorDeveAtribuirFuncao() {
        assertEquals("Operador", funcionario().getFuncao());
    }

    @Test
    void setSalarioDeveAtualizarValor() {
        Funcionario f = funcionario();
        f.setSalario(new BigDecimal("3000.00"));
        assertEquals(new BigDecimal("3000.00"), f.getSalario());
    }

    @Test
    void funcionarioDeveSerInstanciaDePessoa() {
        assertInstanceOf(Pessoa.class, funcionario());
    }
}
package org.projedta;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PessoaTest {

    @Test
    void construtorDeveAtribuirNome() {
        Pessoa p = new Pessoa("Ana", LocalDate.of(1990, 3, 15));
        assertEquals("Ana", p.getNome());
    }

    @Test
    void construtorDeveAtribuirDataNascimento() {
        LocalDate data = LocalDate.of(1990, 3, 15);
        Pessoa p = new Pessoa("Ana", data);
        assertEquals(data, p.getDataNascimento());
    }
}
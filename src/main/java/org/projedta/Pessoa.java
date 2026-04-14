package org.projedta;

import java.time.LocalDate;

/**
 * Representa uma pessoa com informações básicas de identificação.
 *
 * <p>Classe base do modelo de domínio. Contém os atributos comuns a qualquer
 * pessoa cadastrada no sistema, sendo estendida por {@link Funcionario} para
 * incluir informações profissionais.</p>
 *
 * @author Matheus Jesus
 * @version 1.0
 */
public class Pessoa {

    /** Nome completo da pessoa. */
    private String nome;

    /** Data de nascimento da pessoa. */
    private LocalDate dataNascimento;

    /**
     * Constrói uma nova instância de {@code Pessoa}.
     *
     * @param nome           nome completo da pessoa; não deve ser {@code null}
     * @param dataNascimento data de nascimento da pessoa; não deve ser {@code null}
     */
    public Pessoa(String nome, LocalDate dataNascimento) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
    }

    /**
     * Retorna o nome completo da pessoa.
     *
     * @return nome da pessoa
     */
    public String getNome() {
        return nome;
    }

    /**
     * Retorna a data de nascimento da pessoa.
     *
     * @return data de nascimento
     */
    public LocalDate getDataNascimento() {
        return dataNascimento;
    }
}
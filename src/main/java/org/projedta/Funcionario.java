package org.projedta;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Representa um funcionário da indústria, estendendo {@link Pessoa} com
 * informações profissionais.
 *
 * <p>Além dos dados pessoais herdados de {@link Pessoa} (nome e data de
 * nascimento), um funcionário possui salário e função. O salário é modelado
 * como {@link BigDecimal} para garantir precisão em operações financeiras,
 * evitando os erros de arredondamento inerentes a tipos de ponto flutuante.</p>
 *
 * <p>Exemplo de uso:</p>
 * <pre>{@code
 * Funcionario f = new Funcionario(
 *     "Maria",
 *     LocalDate.of(2000, 10, 18),
 *     new BigDecimal("2009.44"),
 *     "Operador"
 * );
 * }</pre>
 *
 * @author Matheus Jesus
 * @version 1.0
 * @see Pessoa
 */
public class Funcionario extends Pessoa {

    /**
     * Salário bruto do funcionário.
     * Utiliza {@link BigDecimal} para garantir precisão nas operações monetárias.
     */
    private BigDecimal salario;

    /** Cargo ou função exercida pelo funcionário na empresa. */
    private String funcao;

    /**
     * Constrói um novo {@code Funcionario} com todos os seus atributos.
     *
     * @param nome           nome completo do funcionário
     * @param dataNascimento data de nascimento do funcionário
     * @param salario        salário bruto; deve ser um valor positivo
     * @param funcao         cargo ou função exercida na empresa
     */
    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
        super(nome, dataNascimento);
        this.salario = salario;
        this.funcao = funcao;
    }

    /**
     * Retorna o salário bruto do funcionário.
     *
     * @return salário atual
     */
    public BigDecimal getSalario() {
        return salario;
    }

    /**
     * Atualiza o salário do funcionário.
     *
     * <p>Utilizado, por exemplo, para aplicar reajustes salariais.</p>
     *
     * @param salario novo valor de salário; deve ser positivo
     */
    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    /**
     * Retorna o cargo ou função do funcionário.
     *
     * @return função exercida na empresa
     */
    public String getFuncao() {
        return funcao;
    }
}
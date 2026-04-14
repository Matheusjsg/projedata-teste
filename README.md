# Teste Prático — Projedata

Solução do teste prático de programação Java proposto pela Projedata.

## Tecnologias

- Java 17
- Maven 3

## Estrutura do projeto

```
src/main/java/org/projedta/
├── Pessoa.java        # Classe base com nome e data de nascimento
├── Funcionario.java   # Estende Pessoa; adiciona salário e função
└── Principal.java     # Classe executável com todos os requisitos (3.1 – 3.12)
```

## Como executar

**Pré-requisitos:** JDK 17+ e Maven instalados.

```bash
# Clonar o repositório
git clone <https://github.com/Matheusjsg/projedata-teste.git>
cd Projedata

# Compilar
mvn compile

# Executar
mvn exec:java -Dexec.mainClass="org.projedta.Principal"
```

## Requisitos implementados

| Item | Descrição |
|------|-----------|
| 3.1  | Inserção dos funcionários na ordem da tabela |
| 3.2  | Remoção do funcionário "João" |
| 3.3  | Impressão formatada (data `dd/MM/yyyy`, valor com ponto milhar e vírgula decimal) |
| 3.4  | Aumento de 10% no salário de todos os funcionários |
| 3.5  | Agrupamento por função em `Map<String, List<Funcionario>>` |
| 3.6  | Impressão dos funcionários agrupados por função |
| 3.8  | Aniversariantes dos meses 10 (outubro) e 12 (dezembro) |
| 3.9  | Funcionário com maior idade (nome e idade em anos) |
| 3.10 | Lista de funcionários em ordem alfabética |
| 3.11 | Total da folha salarial |
| 3.12 | Quantidade de salários mínimos por funcionário (ref.: R$ 1.212,00) |

## Decisões técnicas

- **`BigDecimal`** para salários — evita erros de arredondamento de ponto flutuante em operações financeiras.
- **`LocalDate`** para datas — API moderna do Java 8+, imutável e sem ambiguidades de fuso horário.
- **Streams + Lambdas** — código declarativo e conciso para filtragem, ordenação e agrupamento.
- **`RoundingMode.HALF_UP`** — arredondamento padrão financeiro aplicado após o reajuste de 10%.
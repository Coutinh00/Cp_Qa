# Projeto APDEX Calculator

## Informações do Aluno
- **Nome:** Lucas Barreto Consentino
- **RM:** 557107
- **Disciplina:** QA - Testes de Software
- **Semestre:** Último semestre de ADS

## Descrição do Projeto
Este projeto implementa uma calculadora de APDEX (Application Performance Index) seguindo os princípios de TDD (Test-Driven Development) e Teste Unitário.

## Estrutura do Projeto
```
src/
├── main/java/
│   └── Apdex.java          # Classe principal com lógica de cálculo APDEX
└── test/java/
    └── ApdexTest.java      # Testes unitários da classe Apdex
```

## Funcionalidades
- Cálculo do índice APDEX baseado em tempos de resposta
- Classificação automática da performance (Excelente, Bom, Aceitável, Pobre, Inaceitável)
- Contadores para respostas Satisfied, Tolerating e Frustrated
- Total de amostras configurado com o RM do aluno (557107)

## Classificações APDEX
- **Excelente:** ≥ 0.94
- **Bom:** ≥ 0.85 e < 0.94
- **Aceitável:** ≥ 0.70 e < 0.85
- **Pobre:** ≥ 0.50 e < 0.70
- **Inaceitável:** < 0.50

## Tecnologias Utilizadas
- Java 17
- Maven
- JUnit 5
- IntelliJ IDEA (IDE recomendada)

## Como Executar

### Pré-requisitos
- JDK 17 instalado
- Maven instalado
- IntelliJ IDEA (recomendado)

### Execução via Maven
```bash
# Compilar o projeto
mvn compile

# Executar os testes
mvn test

# Executar com relatório detalhado
mvn surefire-report:report
```

### Execução via IntelliJ IDEA
1. Abrir o projeto no IntelliJ IDEA
2. Configurar JDK 17
3. Executar a classe `ApdexTest` como teste JUnit

## Cobertura de Testes
Os testes unitários cobrem:
- Construtor e inicialização
- Adição de tempos de resposta (Satisfied, Tolerating, Frustrated)
- Cálculo do índice APDEX
- Todas as classificações de performance
- Valores limite e casos extremos
- Método de reset
- Múltiplas respostas

## Critérios de Avaliação Atendidos
✅ Projeto Java com Maven e JUnit  
✅ Nome completo e RM na primeira linha de cada classe  
✅ Uso de annotations @BeforeEach  
✅ Cobertura de todas as classificações APDEX  
✅ Testes passando com sucesso  
✅ Compatível com JDK 17  
✅ Total de amostras = RM do aluno (557107)  
✅ Seguindo princípios de TDD  

## Autor
Lucas Barreto Consentino - RM: 557107

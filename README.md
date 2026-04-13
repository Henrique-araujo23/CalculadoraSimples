# Calculadora Científica Simples

Calculadora científica simplificada desenvolvida em **Java** com interface gráfica em **Swing**. Interface moderna com tema escuro, inspirada no design do macOS.

## Funcionalidades

- Operações básicas: adição, subtração, multiplicação e divisão
- Raiz quadrada
- Inversão de sinal (±)
- Visor apenas para leitura (previne entrada inválida)
- Tratamento de erros: raiz negativa e divisão por zero

## Tecnologias

- Java 14+ (switch expressions)
- Java Swing (interface gráfica)
- GridLayout (layout dos botões)

## Como Executar

### Pré-requisito

Ter o **Java 14 ou superior** instalado.

### Passos

```bash
# Compilar
javac *.java

# Executar
java Main
```

## Estrutura do Projeto

```
CalculadoraSimples/
├── .gitignore
├── Main.java                # Ponto de entrada
├── CalculadoraUI.java       # Interface gráfica (View)
├── CalculadoraService.java  # Lógica de cálculo (Model)
└── README.md
```

## Arquitetura

Este projeto utiliza separação de responsabilidades:

| Arquivo | Responsabilidade |
|---------|-----------------|
| `Main.java` | Inicializa a aplicação |
| `CalculadoraUI.java` | Renderiza a interface e captura eventos do usuário |
| `CalculadoraService.java` | Realiza operações matemáticas e formatação de números |

## Preview

![Calculadora](assets/preview.png)

## Licença

Este projeto é de uso pessoal para portfólio.

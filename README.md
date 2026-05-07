# Padrão de Projeto Template Method

Projeto desenvolvido para a disciplina de **Arquitetura e Projeto de Software**.

Este projeto demonstra a implementação do padrão comportamental **Template Method**, que tem como objetivo definir o esqueleto de um algoritmo na classe base, deixando que as subclasses implementem partes específicas sem alterar a estrutura geral do algoritmo.

O padrão foi aplicado para modelar o **cálculo de IPVA de veículos**. A classe abstrata `Veiculo` define o método template `getInfo()`, que internamente chama `calcularIPVA()` — método abstrato implementado de forma diferente por cada tipo de veículo.

## Diagrama de Classes:

<img width="1080" height="696" alt="Image" src="https://github.com/user-attachments/assets/7efde20a-1438-4d45-b4b0-f1f806ad3357" />

## Estrutura

| Classe | Papel |
|---|---|
| `Veiculo` | Classe abstrata — define o template do algoritmo |
| `VeiculoParticular` | Implementação concreta — alíquota de 3% |
| `VeiculoComercial` | Implementação concreta — alíquota de 1,5%, sobrescreve `getTipo()` |

## Funcionamento

A classe `Veiculo` define o método `getInfo()` como template, que chama os métodos `getTipo()` e `calcularIPVA()` internamente. O método `calcularIPVA()` é abstrato e deve ser implementado por cada subclasse:

- **VeiculoParticular** → `calcularIPVA()` retorna `valorVenal * 0.03` (3%)
- **VeiculoComercial** → `calcularIPVA()` retorna `valorVenal * 0.015` (1,5%)

Isso evita a necessidade de estruturas como:
- `if (veiculo instanceof VeiculoParticular) calcular3porcento()`
- `else if (veiculo instanceof VeiculoComercial) calcular1porcento()`

## Vantagens

- Elimina duplicação de código ao reutilizar o esqueleto do algoritmo
- Garante que a estrutura do algoritmo nunca seja alterada pelas subclasses
- Facilita a adição de novos tipos de veículo sem modificar a classe base
- Cada subclasse tem responsabilidade única sobre sua regra de cálculo
- Segue o princípio Aberto/Fechado (Open/Closed Principle)

## Como executar

Abrir o projeto no IntelliJ como um projeto Maven e executar os testes localizados em:

- `VeiculoParticularTest`
- `VeiculoComercialTest`

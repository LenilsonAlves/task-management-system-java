# SGT - Sistema de Gerenciamento de Tarefas

Sistema de gerenciamento de tarefas em **Java 11**, construído com arquitetura em camadas, injeção de dependência e testes automatizados com **JUnit 5**. O projeto foi feito para praticar boas práticas de Engenharia de Software: separação de responsabilidades, validação de dados e cobertura de casos de borda.

## Funcionalidades

- Criar tarefas com título, descrição e usuário responsável
- Validar dados: título nulo, vazio ou só com espaços e usuário nulo lançam `IllegalArgumentException`
- Listar todas as tarefas com seu status
- Concluir uma tarefa pelo ID
- Tratar tarefa inexistente com exceção clara

## Arquitetura

O código está dividido em três camadas, cada uma com uma responsabilidade:

| Camada | Pacote | Responsabilidade |
| --- | --- | --- |
| Domínio | `model` | Classes `Tarefa` e `Usuario`, com os dados do negócio |
| Persistência | `repository` | `TarefaRepository`, armazenamento em memória com `ArrayList` |
| Regras de negócio | `service` | `TarefaService`, validações e orquestração, com injeção de dependência pelo construtor |

O `TarefaService` devolve uma cópia imutável da lista de tarefas, para que o código externo não altere o repositório por fora.

## Estrutura do projeto

```text
sgt/
 ├ pom.xml
 ├ .gitignore
 └ src/
   ├ main/java/
   │ ├ Main.java
   │ ├ model/
   │ ├ repository/
   │ └ service/
   └ test/java/service/
     └ TarefaServiceTest.java
     
     ## Autor

Lenilson Alves - estudante de TI, apaixonado por Java e Engenharia de Software.


# Sistema de Biblioteca em Java (POO)

Aplicação desenvolvida em **Java** como projeto acadêmico da disciplina de **Programação Orientada a Objetos (Sistemas de Informação — ISULPAR)**, demonstrando na prática os pilares fundamentais da orientação a objetos aplicados a um sistema de empréstimo de livros.

## Conceitos de POO aplicados

- **Encapsulamento:** atributos privados com getters/setters e controle de disponibilidade na classe `Livro`.
- **Abstração e Herança:** classe abstrata `Usuario` estendida pelas subclasses `Estudante` e `Professor`.
- **Polimorfismo:** sobrescrita do método `getDiasEmprestimo()` com regras distintas por perfil (`15 dias` para estudantes e `30 dias` para professores) e `getInfo()`.
- **Interfaces:** contrato `Notificavel` implementado por `Usuario` para disparo de notificações de empréstimo e devolução.
- **Associação entre classes:** classe `Emprestimo` conectando `Livro` e `Usuario`, calculando prazos com `java.time.LocalDate` e atualizando automaticamente o status do exemplar.

## Estrutura do projeto

```text
src/
├── App.java                     # Classe principal demonstrando todos os fluxos
├── entities/
│   ├── Usuario.java             # Classe abstrata base (implementa Notificavel)
│   ├── Estudante.java           # Subclasse de Usuario (prazo: 15 dias)
│   ├── Professor.java           # Subclasse de Usuario (prazo: 30 dias)
│   ├── Livro.java               # Entidade livro com controle de disponibilidade
│   └── Emprestimo.java          # Regras de empréstimo, datas e devolução
└── interfaces/
    └── Notificavel.java         # Interface de notificação
```

## Como compilar e executar

Pré-requisito: **JDK 11+** instalado.

```bash
git clone https://github.com/juan2z-ops/sistema-biblioteca-java-poo.git
cd sistema-biblioteca-java-poo
javac -d bin src/interfaces/*.java src/entities/*.java src/App.java
java -cp bin App
```

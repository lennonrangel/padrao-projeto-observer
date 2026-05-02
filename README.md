# Padrão de Projeto Observer

Projeto desenvolvido para a disciplina de **Arquitetura e Projeto de Software**.

Este projeto demonstra a implementação do padrão comportamental **Observer**, que tem como objetivo definir uma dependência um-para-muitos entre objetos, de modo que quando um objeto muda de estado, todos os seus dependentes são notificados e atualizados automaticamente.

O padrão foi aplicado em conjunto com o padrão **State** para notificar os estados de uma **conta bancária** a cada mudança. Sempre que o estado da conta é alterado, os observadores registrados recebem a notificação automaticamente.

## Diagrama de Classes:

<img width="1546" height="1099" alt="Image" src="https://github.com/user-attachments/assets/b1ac9848-7ffa-4ddd-981e-9791dbe5dc42" />
<br/>

## Diagrama de Estado:

<img width="1248" height="1132" alt="Image" src="https://github.com/user-attachments/assets/e29bff6c-a27a-4f6a-90ab-6628a81ec61b" />

## Estrutura

| Classe | Papel |
|---|---|
| `Conta` | Subject (observável) — estende `java.util.Observable` |
| `ContaEstado` | Observer abstrato — implementa `java.util.Observer` |
| `ContaEstadoAtiva` | Observer concreto — estado ativo |
| `ContaEstadoBloqueada` | Observer concreto — estado bloqueado |
| `ContaEstadoEspecial` | Observer concreto — estado especial |
| `ContaEstadoEncerrada` | Observer concreto — estado encerrado |

## Funcionamento

A classe `Conta` estende `java.util.Observable` e notifica seus observadores sempre que `atualizarConta()` é chamado, o que ocorre a cada mudança de estado via `setEstado()`.

Cada `ContaEstado` implementa `java.util.Observer` e, ao ser registrado como observador da conta, recebe a notificação pelo método `update()`, armazenando a mensagem em `ultimaNotificacao`.

Dessa forma, ao alterar o estado da conta, o observador correspondente é automaticamente informado da nova situação, permitindo rastreabilidade de todas as mudanças de estado.

## Vantagens

- Desacopla o sujeito de seus observadores
- Permite múltiplos observadores para um mesmo objeto
- Notifica automaticamente todas as partes interessadas a cada mudança
- Facilita a adição de novos observadores sem modificar o sujeito
- Promove o princípio Aberto/Fechado (Open/Closed Principle)

## Como executar

Abrir o projeto no IntelliJ como um projeto Maven e executar os testes localizados em:

- `ContaTest`

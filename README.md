# Nubank - Processo Seletivo

## Uso

Este arquivo fornece informações essenciais para configurar, desenvolver e executar o projeto.

## Pré requisitos

Para construir e executar este projeto, você precisa de:

  - Java Development Kit (JDK) (versão 11 or maior)
  - Leiningen

## Dependências

A biblioteca cheshire foi usada para lidar com input JSON de múltiplas linhas.

## Rodando o projeto

### Rodando via AOT (Ahead-of-Time compilation)

O projeto está configurado para compilar o namespace nubank.runner de forma AOT e especificá-lo como o ponto de entrada principal.

Para rodar a aplicação compilada:

```
$ lein run
```
### Rodando o REPL

Para iniciar um ambiente REPL (Read-Eval-Print Loop) de desenvolvimento interativo com todas as dependências de desenvolvimento carregadas:

```
$ lein repl
```

O REPL será iniciado no namespace nubank.core, conforme especificado em :repl-options.

## Testes

O projeto utiliza execução seletiva de testes por meio de (:test-selectors).

### Rodando os testes unitários

```
$ lein test
```

### Rodando os testes de integração

```
$ lein test :integration
```

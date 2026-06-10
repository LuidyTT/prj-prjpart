# Java Design Patterns — Estrutura do Projeto

**Data:** 2026-06-10  
**Status:** Aprovado

## Objetivo

Criar o esqueleto de um projeto Maven Java para estudo e implementação de padrões de projeto (GoF). O projeto deve ser executável diretamente no Eclipse, NetBeans ou via terminal (`mvn exec:java`).

## Estrutura

```
prj-prjpart/
├── pom.xml
└── src/
    ├── main/
    │   └── java/
    │       └── com/prjpart/
    │           └── Main.java
    └── test/
        └── java/
            └── com/prjpart/
```

## Componentes

### pom.xml
- Java 17
- Plugin `exec-maven-plugin` configurado para rodar `com.prjpart.Main`
- Sem dependências externas

### Main.java
- Pacote: `com.prjpart`
- Método `public static void main(String[] args)`
- Corpo inicial vazio, pronto para chamadas aos padrões

## Como rodar

- **IDE (Eclipse/NetBeans):** botão Run diretamente em `Main.java`
- **Terminal:** `mvn exec:java`

## Evolução esperada

O usuário adicionará subpacotes (ex: `com.prjpart.creational.singleton`) conforme for implementando cada padrão. A estrutura Maven suporta isso sem nenhuma mudança no `pom.xml`.

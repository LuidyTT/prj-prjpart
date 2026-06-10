# Java Design Patterns — Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Criar o esqueleto Maven Java com `Main.java` executável, pronto para receber implementações de padrões de projeto.

**Architecture:** Projeto Maven padrão com um único pacote raiz `com.prjpart`. A classe `Main.java` serve como ponto de entrada. Estrutura de testes incluída para uso futuro.

**Tech Stack:** Java 17, Maven 3.x, exec-maven-plugin 3.x

---

### Task 1: Criar pom.xml

**Files:**
- Create: `pom.xml`

- [ ] **Step 1: Criar o arquivo pom.xml**

Crie `pom.xml` na raiz do projeto com o seguinte conteúdo:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.prjpart</groupId>
    <artifactId>prj-prjpart</artifactId>
    <version>1.0-SNAPSHOT</version>
    <packaging>jar</packaging>

    <properties>
        <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <build>
        <plugins>
            <plugin>
                <groupId>org.codehaus.mojo</groupId>
                <artifactId>exec-maven-plugin</artifactId>
                <version>3.1.0</version>
                <configuration>
                    <mainClass>com.prjpart.Main</mainClass>
                </configuration>
            </plugin>
        </plugins>
    </build>

</project>
```

- [ ] **Step 2: Verificar que o Maven reconhece o projeto**

Execute:
```
mvn validate
```
Resultado esperado: `BUILD SUCCESS`

- [ ] **Step 3: Commit**

```bash
git add pom.xml
git commit -m "build: add Maven pom.xml with Java 17 and exec plugin"
```

---

### Task 2: Criar estrutura de pastas e Main.java

**Files:**
- Create: `src/main/java/com/prjpart/Main.java`
- Create: `src/test/java/com/prjpart/` (diretório)

- [ ] **Step 1: Criar os diretórios**

```bash
mkdir -p src/main/java/com/prjpart
mkdir -p src/test/java/com/prjpart
```

- [ ] **Step 2: Criar Main.java**

Crie `src/main/java/com/prjpart/Main.java`:

```java
package com.prjpart;

public class Main {

    public static void main(String[] args) {
        System.out.println("Design Patterns - prjpart");
    }

}
```

- [ ] **Step 3: Compilar o projeto**

Execute:
```
mvn compile
```
Resultado esperado: `BUILD SUCCESS`

- [ ] **Step 4: Rodar a Main via Maven**

Execute:
```
mvn exec:java
```
Resultado esperado:
```
Design Patterns - prjpart
```

- [ ] **Step 5: Commit**

```bash
git add src/
git commit -m "feat: add Main.java entry point and project structure"
```

---

### Task 3: Verificar no IDE

- [ ] **Step 1: Importar no Eclipse ou NetBeans**

- Eclipse: `File > Import > Existing Maven Projects` → selecionar a pasta raiz
- NetBeans: `File > Open Project` → selecionar a pasta raiz (detecta Maven automaticamente)

- [ ] **Step 2: Rodar pelo IDE**

Clique com botão direito em `Main.java` → `Run As > Java Application` (Eclipse) ou `Run File` (NetBeans).

Resultado esperado no console do IDE:
```
Design Patterns - prjpart
```

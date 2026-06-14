# Design Patterns Agro — Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Implementar os 6 padrões de projeto (Singleton, Factory Method, Adapter, Decorator, Template Method, Iterator) em um tema agrícola, executável via `Main.java` no console.

**Architecture:** `Fazenda` é um Singleton que armazena `Trator`s. Cada `Trator` é criado pela `MaquinaFactory` com um Adapter de marca injetado, possui uma `List<Sensor>` decorada em camadas, e executa colheita via Template Method (`Cultura`). Um `SensorIterator` próprio percorre os sensores do trator.

**Tech Stack:** Java 17, Maven 3.x (sem dependências externas, sem framework de testes)

---

## Arquivos a criar/modificar

| Arquivo | Responsabilidade |
|---|---|
| `src/main/java/com/prjpart/decorator/Sensor.java` | Interface do Decorator |
| `src/main/java/com/prjpart/decorator/SensorBasico.java` | Implementação base |
| `src/main/java/com/prjpart/decorator/SensorDecorator.java` | Abstract decorator |
| `src/main/java/com/prjpart/decorator/GPSDecorator.java` | Decorator GPS |
| `src/main/java/com/prjpart/decorator/IADecorator.java` | Decorator IA |
| `src/main/java/com/prjpart/decorator/ClimaDecorator.java` | Decorator Clima |
| `src/main/java/com/prjpart/iterator/SensorIterator.java` | Iterator próprio |
| `src/main/java/com/prjpart/factory/Maquina.java` | Interface das máquinas |
| `src/main/java/com/prjpart/adapter/JohnDeereAPI.java` | API proprietária John Deere |
| `src/main/java/com/prjpart/adapter/NewHollandAPI.java` | API proprietária New Holland |
| `src/main/java/com/prjpart/adapter/CaseAPI.java` | API proprietária Case |
| `src/main/java/com/prjpart/adapter/JohnDeereAdapter.java` | Adapter John Deere → Maquina |
| `src/main/java/com/prjpart/adapter/NewHollandAdapter.java` | Adapter New Holland → Maquina |
| `src/main/java/com/prjpart/adapter/CaseAdapter.java` | Adapter Case → Maquina |
| `src/main/java/com/prjpart/model/Cultura.java` | Abstract Template Method |
| `src/main/java/com/prjpart/template/Soja.java` | Template concreto |
| `src/main/java/com/prjpart/template/Milho.java` | Template concreto |
| `src/main/java/com/prjpart/template/Algodao.java` | Template concreto |
| `src/main/java/com/prjpart/model/Trator.java` | Entidade que une Maquina + Sensor + Cultura |
| `src/main/java/com/prjpart/model/Fazenda.java` | Singleton |
| `src/main/java/com/prjpart/factory/MaquinaFactory.java` | Factory Method |
| `src/main/java/com/prjpart/Main.java` | Ponto de entrada — demonstra todos os padrões |

---

### Task 1: Padrão Decorator — Sensor

**Files:**
- Create: `src/main/java/com/prjpart/decorator/Sensor.java`
- Create: `src/main/java/com/prjpart/decorator/SensorBasico.java`
- Create: `src/main/java/com/prjpart/decorator/SensorDecorator.java`
- Create: `src/main/java/com/prjpart/decorator/GPSDecorator.java`
- Create: `src/main/java/com/prjpart/decorator/IADecorator.java`
- Create: `src/main/java/com/prjpart/decorator/ClimaDecorator.java`

- [ ] **Step 1: Criar a interface Sensor**

Crie `src/main/java/com/prjpart/decorator/Sensor.java`:

```java
package com.prjpart.decorator;

public interface Sensor {
    String getDescricao();
}
```

- [ ] **Step 2: Criar SensorBasico**

Crie `src/main/java/com/prjpart/decorator/SensorBasico.java`:

```java
package com.prjpart.decorator;

public class SensorBasico implements Sensor {

    @Override
    public String getDescricao() {
        return "Sensor";
    }
}
```

- [ ] **Step 3: Criar SensorDecorator abstrato**

Crie `src/main/java/com/prjpart/decorator/SensorDecorator.java`:

```java
package com.prjpart.decorator;

public abstract class SensorDecorator implements Sensor {

    protected Sensor sensor;

    public SensorDecorator(Sensor sensor) {
        this.sensor = sensor;
    }
}
```

- [ ] **Step 4: Criar GPSDecorator**

Crie `src/main/java/com/prjpart/decorator/GPSDecorator.java`:

```java
package com.prjpart.decorator;

public class GPSDecorator extends SensorDecorator {

    public GPSDecorator(Sensor sensor) {
        super(sensor);
    }

    @Override
    public String getDescricao() {
        return "GPS + " + sensor.getDescricao();
    }
}
```

- [ ] **Step 5: Criar IADecorator**

Crie `src/main/java/com/prjpart/decorator/IADecorator.java`:

```java
package com.prjpart.decorator;

public class IADecorator extends SensorDecorator {

    public IADecorator(Sensor sensor) {
        super(sensor);
    }

    @Override
    public String getDescricao() {
        return "IA + " + sensor.getDescricao();
    }
}
```

- [ ] **Step 6: Criar ClimaDecorator**

Crie `src/main/java/com/prjpart/decorator/ClimaDecorator.java`:

```java
package com.prjpart.decorator;

public class ClimaDecorator extends SensorDecorator {

    public ClimaDecorator(Sensor sensor) {
        super(sensor);
    }

    @Override
    public String getDescricao() {
        return "Clima + " + sensor.getDescricao();
    }
}
```

- [ ] **Step 7: Verificar compilação**

Execute na raiz do projeto:
```
mvn compile
```
Resultado esperado: `BUILD SUCCESS`

- [ ] **Step 8: Commit**

```bash
git add src/main/java/com/prjpart/decorator/
git commit -m "feat: add Decorator pattern — Sensor, SensorBasico, GPS/IA/Clima decorators"
```

---

### Task 2: Padrão Iterator — SensorIterator

**Files:**
- Create: `src/main/java/com/prjpart/iterator/SensorIterator.java`

- [ ] **Step 1: Criar SensorIterator**

Crie `src/main/java/com/prjpart/iterator/SensorIterator.java`:

```java
package com.prjpart.iterator;

import com.prjpart.decorator.Sensor;

public class SensorIterator {

    private Sensor[] sensores;
    private int posicao;
    private int total;

    public SensorIterator(Sensor[] sensores, int total) {
        this.sensores = sensores;
        this.posicao = 0;
        this.total = total;
    }

    public boolean hasNext() {
        return posicao < total;
    }

    public Sensor next() {
        return sensores[posicao++];
    }
}
```

- [ ] **Step 2: Verificar compilação**

```
mvn compile
```
Resultado esperado: `BUILD SUCCESS`

- [ ] **Step 3: Commit**

```bash
git add src/main/java/com/prjpart/iterator/
git commit -m "feat: add Iterator pattern — SensorIterator com hasNext/next proprio"
```

---

### Task 3: Interface Maquina + APIs de Marca

**Files:**
- Create: `src/main/java/com/prjpart/factory/Maquina.java`
- Create: `src/main/java/com/prjpart/adapter/JohnDeereAPI.java`
- Create: `src/main/java/com/prjpart/adapter/NewHollandAPI.java`
- Create: `src/main/java/com/prjpart/adapter/CaseAPI.java`

- [ ] **Step 1: Criar interface Maquina**

Crie `src/main/java/com/prjpart/factory/Maquina.java`:

```java
package com.prjpart.factory;

public interface Maquina {
    void ligar();
    String getNome();
}
```

- [ ] **Step 2: Criar JohnDeereAPI**

Crie `src/main/java/com/prjpart/adapter/JohnDeereAPI.java`:

```java
package com.prjpart.adapter;

public class JohnDeereAPI {

    public void startEngine() {
        System.out.println("John Deere: startEngine()");
    }
}
```

- [ ] **Step 3: Criar NewHollandAPI**

Crie `src/main/java/com/prjpart/adapter/NewHollandAPI.java`:

```java
package com.prjpart.adapter;

public class NewHollandAPI {

    public void turnOn() {
        System.out.println("New Holland: turnOn()");
    }
}
```

- [ ] **Step 4: Criar CaseAPI**

Crie `src/main/java/com/prjpart/adapter/CaseAPI.java`:

```java
package com.prjpart.adapter;

public class CaseAPI {

    public void powerOn() {
        System.out.println("Case: powerOn()");
    }
}
```

- [ ] **Step 5: Verificar compilação**

```
mvn compile
```
Resultado esperado: `BUILD SUCCESS`

- [ ] **Step 6: Commit**

```bash
git add src/main/java/com/prjpart/factory/Maquina.java src/main/java/com/prjpart/adapter/
git commit -m "feat: add Maquina interface and brand APIs (JohnDeere, NewHolland, Case)"
```

---

### Task 4: Padrão Adapter — Tradutores de Marca

**Files:**
- Create: `src/main/java/com/prjpart/adapter/JohnDeereAdapter.java`
- Create: `src/main/java/com/prjpart/adapter/NewHollandAdapter.java`
- Create: `src/main/java/com/prjpart/adapter/CaseAdapter.java`

- [ ] **Step 1: Criar JohnDeereAdapter**

Crie `src/main/java/com/prjpart/adapter/JohnDeereAdapter.java`:

```java
package com.prjpart.adapter;

import com.prjpart.factory.Maquina;

public class JohnDeereAdapter implements Maquina {

    private JohnDeereAPI api;

    public JohnDeereAdapter() {
        this.api = new JohnDeereAPI();
    }

    @Override
    public void ligar() {
        api.startEngine();
    }

    @Override
    public String getNome() {
        return "John Deere";
    }
}
```

- [ ] **Step 2: Criar NewHollandAdapter**

Crie `src/main/java/com/prjpart/adapter/NewHollandAdapter.java`:

```java
package com.prjpart.adapter;

import com.prjpart.factory.Maquina;

public class NewHollandAdapter implements Maquina {

    private NewHollandAPI api;

    public NewHollandAdapter() {
        this.api = new NewHollandAPI();
    }

    @Override
    public void ligar() {
        api.turnOn();
    }

    @Override
    public String getNome() {
        return "New Holland";
    }
}
```

- [ ] **Step 3: Criar CaseAdapter**

Crie `src/main/java/com/prjpart/adapter/CaseAdapter.java`:

```java
package com.prjpart.adapter;

import com.prjpart.factory.Maquina;

public class CaseAdapter implements Maquina {

    private CaseAPI api;

    public CaseAdapter() {
        this.api = new CaseAPI();
    }

    @Override
    public void ligar() {
        api.powerOn();
    }

    @Override
    public String getNome() {
        return "Case";
    }
}
```

- [ ] **Step 4: Verificar compilação**

```
mvn compile
```
Resultado esperado: `BUILD SUCCESS`

- [ ] **Step 5: Commit**

```bash
git add src/main/java/com/prjpart/adapter/
git commit -m "feat: add Adapter pattern — JohnDeere, NewHolland, Case adapters"
```

---

### Task 5: Padrão Template Method — Cultura e Colheitas

**Files:**
- Create: `src/main/java/com/prjpart/model/Cultura.java`
- Create: `src/main/java/com/prjpart/template/Soja.java`
- Create: `src/main/java/com/prjpart/template/Milho.java`
- Create: `src/main/java/com/prjpart/template/Algodao.java`

- [ ] **Step 1: Criar Cultura abstrata**

Crie `src/main/java/com/prjpart/model/Cultura.java`:

```java
package com.prjpart.model;

public abstract class Cultura {

    public final void produzir() {
        prepararSolo();
        plantar();
        crescer();
        colher();
    }

    protected void prepararSolo() {
        System.out.println("[" + getNome() + "] Preparando solo...");
    }

    protected void crescer() {
        System.out.println("[" + getNome() + "] Aguardando crescimento...");
    }

    protected abstract String getNome();
    protected abstract void plantar();
    protected abstract void colher();
}
```

- [ ] **Step 2: Criar Soja**

Crie `src/main/java/com/prjpart/template/Soja.java`:

```java
package com.prjpart.template;

import com.prjpart.model.Cultura;

public class Soja extends Cultura {

    @Override
    protected String getNome() {
        return "Soja";
    }

    @Override
    protected void plantar() {
        System.out.println("[Soja] Plantando soja...");
    }

    @Override
    protected void colher() {
        System.out.println("[Soja] Colhendo soja!");
    }
}
```

- [ ] **Step 3: Criar Milho**

Crie `src/main/java/com/prjpart/template/Milho.java`:

```java
package com.prjpart.template;

import com.prjpart.model.Cultura;

public class Milho extends Cultura {

    @Override
    protected String getNome() {
        return "Milho";
    }

    @Override
    protected void plantar() {
        System.out.println("[Milho] Plantando milho...");
    }

    @Override
    protected void colher() {
        System.out.println("[Milho] Colhendo milho!");
    }
}
```

- [ ] **Step 4: Criar Algodao**

Crie `src/main/java/com/prjpart/template/Algodao.java`:

```java
package com.prjpart.template;

import com.prjpart.model.Cultura;

public class Algodao extends Cultura {

    @Override
    protected String getNome() {
        return "Algodao";
    }

    @Override
    protected void plantar() {
        System.out.println("[Algodao] Plantando algodao...");
    }

    @Override
    protected void colher() {
        System.out.println("[Algodao] Colhendo algodao!");
    }
}
```

- [ ] **Step 5: Verificar compilação**

```
mvn compile
```
Resultado esperado: `BUILD SUCCESS`

- [ ] **Step 6: Commit**

```bash
git add src/main/java/com/prjpart/model/Cultura.java src/main/java/com/prjpart/template/
git commit -m "feat: add Template Method pattern — Cultura abstrata com Soja, Milho, Algodao"
```

---

### Task 6: Model — Trator

**Files:**
- Create: `src/main/java/com/prjpart/model/Trator.java`

- [ ] **Step 1: Criar Trator**

Crie `src/main/java/com/prjpart/model/Trator.java`:

```java
package com.prjpart.model;

import com.prjpart.decorator.Sensor;
import com.prjpart.factory.Maquina;
import com.prjpart.iterator.SensorIterator;

import java.util.ArrayList;
import java.util.List;

public class Trator {

    private Maquina maquina;
    private List<Sensor> sensores;

    public Trator(Maquina maquina) {
        this.maquina = maquina;
        this.sensores = new ArrayList<>();
    }

    public void ligar() {
        maquina.ligar();
    }

    public String getNome() {
        return maquina.getNome();
    }

    public void adicionarSensor(Sensor sensor) {
        sensores.add(sensor);
        System.out.println("Trator " + getNome() + " recebeu sensor: " + sensor.getDescricao());
    }

    public void colher(Cultura cultura) {
        System.out.println("Trator " + getNome() + " iniciando colheita...");
        cultura.produzir();
    }

    public SensorIterator getSensorIterator() {
        Sensor[] array = sensores.toArray(new Sensor[0]);
        return new SensorIterator(array, array.length);
    }
}
```

- [ ] **Step 2: Verificar compilação**

```
mvn compile
```
Resultado esperado: `BUILD SUCCESS`

- [ ] **Step 3: Commit**

```bash
git add src/main/java/com/prjpart/model/Trator.java
git commit -m "feat: add Trator model — integra Maquina, sensores decorados e colheita"
```

---

### Task 7: Padrão Singleton — Fazenda

**Files:**
- Create: `src/main/java/com/prjpart/model/Fazenda.java`

- [ ] **Step 1: Criar Fazenda**

Crie `src/main/java/com/prjpart/model/Fazenda.java`:

```java
package com.prjpart.model;

import java.util.ArrayList;
import java.util.List;

public class Fazenda {

    private static Fazenda instancia;
    private List<Trator> tratores;

    private Fazenda() {
        this.tratores = new ArrayList<>();
        System.out.println("Fazenda criada (Singleton)");
    }

    public static Fazenda getInstancia() {
        if (instancia == null) {
            instancia = new Fazenda();
        }
        return instancia;
    }

    public void adicionarTrator(Trator trator) {
        tratores.add(trator);
    }

    public List<Trator> getTratores() {
        return tratores;
    }
}
```

- [ ] **Step 2: Verificar compilação**

```
mvn compile
```
Resultado esperado: `BUILD SUCCESS`

- [ ] **Step 3: Commit**

```bash
git add src/main/java/com/prjpart/model/Fazenda.java
git commit -m "feat: add Singleton pattern — Fazenda com instancia unica"
```

---

### Task 8: Padrão Factory Method — MaquinaFactory

**Files:**
- Create: `src/main/java/com/prjpart/factory/MaquinaFactory.java`

- [ ] **Step 1: Criar MaquinaFactory**

Crie `src/main/java/com/prjpart/factory/MaquinaFactory.java`:

```java
package com.prjpart.factory;

import com.prjpart.adapter.CaseAdapter;
import com.prjpart.adapter.JohnDeereAdapter;
import com.prjpart.adapter.NewHollandAdapter;
import com.prjpart.model.Trator;

public class MaquinaFactory {

    public static Trator criar(String marca) {
        System.out.println("[Factory] Criando trator " + marca + "...");
        switch (marca.toUpperCase()) {
            case "JOHN_DEERE":
                return new Trator(new JohnDeereAdapter());
            case "NEW_HOLLAND":
                return new Trator(new NewHollandAdapter());
            case "CASE":
                return new Trator(new CaseAdapter());
            default:
                throw new IllegalArgumentException("Marca desconhecida: " + marca);
        }
    }
}
```

- [ ] **Step 2: Verificar compilação**

```
mvn compile
```
Resultado esperado: `BUILD SUCCESS`

- [ ] **Step 3: Commit**

```bash
git add src/main/java/com/prjpart/factory/MaquinaFactory.java
git commit -m "feat: add Factory Method pattern — MaquinaFactory cria Trator por marca"
```

---

### Task 9: Main.java — Demonstração de todos os padrões

**Files:**
- Modify: `src/main/java/com/prjpart/Main.java`

- [ ] **Step 1: Substituir Main.java**

Sobrescreva `src/main/java/com/prjpart/Main.java` com:

```java
package com.prjpart;

import com.prjpart.decorator.ClimaDecorator;
import com.prjpart.decorator.GPSDecorator;
import com.prjpart.decorator.IADecorator;
import com.prjpart.decorator.SensorBasico;
import com.prjpart.factory.MaquinaFactory;
import com.prjpart.iterator.SensorIterator;
import com.prjpart.model.Fazenda;
import com.prjpart.model.Trator;
import com.prjpart.template.Milho;
import com.prjpart.template.Soja;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== FAZENDA INTELIGENTE ===");
        Fazenda fazenda = Fazenda.getInstancia();

        System.out.println("\n=== FACTORY + ADAPTER ===");
        Trator t1 = MaquinaFactory.criar("JOHN_DEERE");
        t1.ligar();
        Trator t2 = MaquinaFactory.criar("NEW_HOLLAND");
        t2.ligar();

        System.out.println("\n=== DECORATOR — Sensores ===");
        t1.adicionarSensor(new IADecorator(new GPSDecorator(new SensorBasico())));
        t1.adicionarSensor(new GPSDecorator(new SensorBasico()));
        t2.adicionarSensor(new ClimaDecorator(new SensorBasico()));

        fazenda.adicionarTrator(t1);
        fazenda.adicionarTrator(t2);

        System.out.println("\n=== TEMPLATE METHOD — Colheita ===");
        t1.colher(new Soja());
        t2.colher(new Milho());

        System.out.println("\n=== ITERATOR — Sensores do " + t1.getNome() + " ===");
        SensorIterator it = t1.getSensorIterator();
        int i = 1;
        while (it.hasNext()) {
            System.out.println("Sensor " + i++ + ": " + it.next().getDescricao());
        }
    }
}
```

- [ ] **Step 2: Compilar e executar**

```
mvn compile exec:java
```

Resultado esperado:
```
=== FAZENDA INTELIGENTE ===
Fazenda criada (Singleton)

=== FACTORY + ADAPTER ===
[Factory] Criando trator JOHN_DEERE...
John Deere: startEngine()
[Factory] Criando trator NEW_HOLLAND...
New Holland: turnOn()

=== DECORATOR — Sensores ===
Trator John Deere recebeu sensor: IA + GPS + Sensor
Trator John Deere recebeu sensor: GPS + Sensor
Trator New Holland recebeu sensor: Clima + Sensor

=== TEMPLATE METHOD — Colheita ===
Trator John Deere iniciando colheita...
[Soja] Preparando solo...
[Soja] Plantando soja...
[Soja] Aguardando crescimento...
[Soja] Colhendo soja!
Trator New Holland iniciando colheita...
[Milho] Preparando solo...
[Milho] Plantando milho...
[Milho] Aguardando crescimento...
[Milho] Colhendo milho!

=== ITERATOR — Sensores do John Deere ===
Sensor 1: IA + GPS + Sensor
Sensor 2: GPS + Sensor
```

- [ ] **Step 3: Commit final**

```bash
git add src/main/java/com/prjpart/Main.java
git commit -m "feat: wire all 6 design patterns in Main.java — agro simulation complete"
```

# Design Patterns Agro — Especificação do Projeto

**Data:** 2026-06-14
**Status:** Aprovado

## Objetivo

Implementar os 6 padrões de projeto exigidos pela disciplina dentro de um tema agrícola coeso. O projeto roda inteiramente via `Main.java` (console), sem GUI. Cada padrão emerge de forma natural do fluxo, não de blocos isolados.

## Padrões e Responsabilidades

| Padrão | Onde aparece |
|---|---|
| Singleton | `Fazenda` — instância única que armazena tratores |
| Factory Method | `MaquinaFactory` — cria `Trator` com o adapter da marca |
| Adapter | `JohnDeereAdapter`, `NewHollandAdapter`, `CaseAdapter` — traduzem APIs de marca para interface `Maquina` |
| Decorator | `GPSDecorator`, `IADecorator`, `ClimaDecorator` — empilhados sobre `SensorBasico` no Trator |
| Template Method | `Cultura` (abstract) com `Soja`, `Milho`, `Algodao` — define fluxo fixo de produção |
| Iterator | `SensorIterator` — percorre `Sensor[]` do Trator com `hasNext()` / `next()` |

## Estrutura de Pacotes

```
src/main/java/com/prjpart/
├── Main.java
├── model/
│   ├── Fazenda.java          ← Singleton
│   ├── Trator.java           ← tem Maquina (adapter), Sensor[], Cultura
│   └── Cultura.java          ← abstract Template Method
├── factory/
│   ├── Maquina.java          ← interface: ligar(), getNome()
│   └── MaquinaFactory.java   ← cria Trator por marca ("JOHN_DEERE", "NEW_HOLLAND", "CASE")
├── adapter/
│   ├── JohnDeereAPI.java     ← startEngine()
│   ├── JohnDeereAdapter.java ← implements Maquina
│   ├── NewHollandAPI.java    ← turnOn()
│   ├── NewHollandAdapter.java
│   ├── CaseAPI.java          ← powerOn()
│   └── CaseAdapter.java
├── decorator/
│   ├── Sensor.java           ← interface: getDescricao()
│   ├── SensorBasico.java
│   ├── SensorDecorator.java  ← abstract decorator
│   ├── GPSDecorator.java
│   ├── IADecorator.java
│   └── ClimaDecorator.java
├── template/
│   ├── Soja.java
│   ├── Milho.java
│   └── Algodao.java
└── iterator/
    └── SensorIterator.java   ← implementação própria (não usa Iterable do Java)
```

## Fluxo do Main.java

```
1. Fazenda fazenda = Fazenda.getInstancia()          ← Singleton

2. Trator t1 = MaquinaFactory.criar("JOHN_DEERE")   ← Factory + Adapter
   Trator t2 = MaquinaFactory.criar("NEW_HOLLAND")

3. t1.adicionarSensor(new GPSDecorator(             ← Decorator (empilhado)
       new IADecorator(new SensorBasico())))
   t1.adicionarSensor(new GPSDecorator(             ← segundo sensor GPS
       new SensorBasico()))
   t2.adicionarSensor(new ClimaDecorator(
       new SensorBasico()))

4. fazenda.adicionarTrator(t1)
   fazenda.adicionarTrator(t2)

5. t1.colher(new Soja())                            ← Template Method
   t2.colher(new Milho())

6. SensorIterator it = t1.getSensorIterator()       ← Iterator próprio
   while (it.hasNext()) { it.next().getDescricao() }
```

## Detalhes por Classe

### Fazenda (Singleton)
- Construtor privado
- `private static Fazenda instancia`
- `public static Fazenda getInstancia()`
- `private List<Trator> tratores`
- `adicionarTrator(Trator t)`, `getTratores()`

### Maquina (interface)
- `void ligar()`
- `String getNome()`

### MaquinaFactory
- `public static Trator criar(String marca)` — switch em "JOHN_DEERE", "NEW_HOLLAND", "CASE"
- Lança `IllegalArgumentException` para marca desconhecida

### APIs de Marca (simulação)
- `JohnDeereAPI.startEngine()` → imprime "John Deere: startEngine()"
- `NewHollandAPI.turnOn()` → imprime "New Holland: turnOn()"
- `CaseAPI.powerOn()` → imprime "Case: powerOn()"

### Adapters
- Cada um contém a API correspondente
- `ligar()` chama o método proprietário da API
- `getNome()` retorna o nome da marca

### Trator
- `private Maquina maquina` (o adapter)
- `private Sensor[] sensores` (tamanho fixo, ex: 5)
- `private int totalSensores`
- `private Cultura cultura`
- `adicionarSensor(Sensor s)`
- `colher(Cultura c)` — chama `c.produzir()`
- `getSensorIterator()` → retorna `new SensorIterator(sensores, totalSensores)`

### Sensor (interface) + Decorator
- `Sensor.getDescricao()` retorna String
- `SensorBasico.getDescricao()` → "Sensor"
- Cada decorator envolve o sensor e adiciona ao texto: "GPS + Sensor", "IA + GPS + Sensor", etc.

### Cultura (abstract — Template Method)
- `public final void produzir()` — chama: `prepararSolo()`, `plantar()`, `crescer()`, `colher()`
- `prepararSolo()` e `crescer()` — concretos na abstrata (sempre iguais)
- `plantar()` e `colher()` — abstratos, implementados por Soja/Milho/Algodao

### SensorIterator
- `private Sensor[] sensores`
- `private int posicao`
- `private int total`
- `boolean hasNext()` → `posicao < total`
- `Sensor next()` → `sensores[posicao++]`

## Saída Esperada no Console

```
=== FAZENDA INTELIGENTE ===
Fazenda criada (Singleton)

=== FACTORY + ADAPTER ===
[Factory] Criando trator John Deere...
John Deere: startEngine()
[Factory] Criando trator New Holland...
New Holland: turnOn()

=== DECORATOR — Sensores ===
Trator John Deere recebeu sensor: IA + GPS + Sensor
Trator John Deere recebeu sensor: GPS + Sensor
Trator New Holland recebeu sensor: Clima + Sensor

=== TEMPLATE METHOD — Colheita ===
[Soja] Preparando solo...
[Soja] Plantando soja...
[Soja] Aguardando crescimento...
[Soja] Colhendo soja!
[Milho] Preparando solo...
[Milho] Plantando milho...
[Milho] Aguardando crescimento...
[Milho] Colhendo milho!

=== ITERATOR — Sensores do John Deere ===
Sensor 1: IA + GPS + Sensor
Sensor 2: GPS + Sensor
```

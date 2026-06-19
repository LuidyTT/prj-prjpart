# Padrões de Projeto — Guia de Apresentação

## Verificação Acadêmica

| Padrão | Categoria GoF | Implementado | Observação |
|--------|--------------|:---:|-----------|
| Singleton | Criacional | ✅ | Correto |
| Factory (Simple Factory) | Criacional | ✅ | ⚠️ Atenção: é Simple Factory, não Factory Method |
| Adapter | Estrutural | ✅ | Correto (Object Adapter) |
| Decorator | Estrutural | ✅ | Correto |
| Template Method | Comportamental | ✅ | Correto |
| Iterator | Comportamental | ✅ | Implementado manualmente |

---

## Alinhamento com os exemplos do professor

| Padrão | Exemplo do professor | Nosso projeto | Alinhado? |
|--------|---------------------|---------------|:---------:|
| Singleton | `private static`, construtor private, `getInstancia()` | Idêntico | ✅ |
| Factory | Classe estática com `if/else` ou `switch` | Classe estática com `switch` | ✅ |
| Adapter | Interface + classe Adapter | Interface `IMaquina` + Adapters | ✅ |
| Template Method | Classe abstrata + método abstrato variável | `Cultura` abstrata + `produzir()` | ✅ |
| Decorator | Classe abstrata + Decorator abstrato + concretos | `ISensor` + `SensorDecorator` + concretos | ✅ |
| Iterator | **Implementa `java.util.Iterator`** | **Corrigido: implementa `java.util.Iterator`** | ✅ |

---

## ⚠️ Ponto que pode surgir — Factory

**O Factory do professor é Simple Factory (não Factory Method GoF)** — e o nosso também. Estamos alinhados.

- Nos exemplos (`ProjetoFabrica03`, `ProjetoFabrica04`), o professor usa uma classe com método estático `getCarro(String)` que decide com `if/else` ou `switch` qual objeto criar. É exatamente o que implementamos com `Maquina.criar(String)`.
- Se perguntarem a diferença para Factory Method GoF: *"Factory Method exigiria uma hierarquia de criadores — classe abstrata com método de fábrica abstrato e subclasses concretas. O professor ensinou Simple Factory, que resolve o mesmo problema de forma mais direta."*

---

## Como cada padrão funciona no projeto

### 1. Singleton — `Fazenda`

**O problema que resolve:** garantir que existe uma única instância da fazenda no sistema.

**Como funciona:**
- O construtor é `private` — ninguém pode criar `new Fazenda()` de fora
- O método `getInstancia()` verifica se já existe uma instância; se não, cria; se sim, devolve a mesma
- Em todo o programa, `Fazenda.getInstancia()` retorna sempre o mesmo objeto

```
Main → Fazenda.getInstancia() → cria uma vez → sempre o mesmo objeto
```

**Frase para apresentar:** *"Usamos Singleton para a Fazenda porque ela representa um recurso único — não faz sentido ter duas fazendas rodando ao mesmo tempo no sistema."*

---

### 2. Simple Factory + Adapter — `Maquina` + `JohnDeereAdapter`

Esses dois padrões trabalham juntos neste projeto.

**Factory — o problema que resolve:** o cliente (`PrjPartner`) não precisa saber qual classe concreta instanciar.

**Como funciona:**
- `Maquina.criar("JOHN_DEERE")` centraliza toda a lógica de criação
- O `switch` decide qual Adapter instanciar
- Quem chama não conhece `JohnDeereAdapter`, `NewHollandAdapter` etc.

**Adapter — o problema que resolve:** cada marca de trator tem uma API diferente (`startEngine`, `turnOn`, `powerOn`). O sistema precisa de uma interface única (`ligar()`).

**Como funciona:**
```
IMaquina (interface comum)
    ↑ implements
JohnDeereAdapter → chama → JohnDeereAPI.startEngine()
NewHollandAdapter → chama → NewHollandAPI.turnOn()
CaseAdapter → chama → CaseAPI.powerOn()
```

**Frase para apresentar:** *"Factory e Adapter se complementam: o Factory decide qual Adapter criar, e o Adapter traduz a interface estranha da marca para a interface que nosso sistema entende."*

---

### 3. Decorator — `SensorDecorator`

**O problema que resolve:** adicionar funcionalidades a um objeto em tempo de execução sem criar subclasses para cada combinação possível.

**Como funciona — estrutura:**
```
ISensor (interface)
  ↑ implements
SensorBasico          → "Sensor"
SensorDecorator       → abstract, envolve outro ISensor
  ↑ extends
GPSDecorator          → "GPS + " + sensor.getDescricao()
IADecorator           → "IA + " + sensor.getDescricao()
ClimaDecorator        → "Clima + " + sensor.getDescricao()
```

**Como funciona — na prática (composição em camadas):**
```java
new IADecorator(new GPSDecorator(new SensorBasico()))
//  resulta em: "IA + GPS + Sensor"
```

Cada camada chama `sensor.getDescricao()` do objeto que envolve e adiciona sua parte na frente. É como cebola — camadas sobre camadas.

**Frase para apresentar:** *"Com Decorator, conseguimos ter um sensor com GPS e IA sem criar uma classe `SensorComGPSeIA`. Combinamos comportamentos em tempo de execução, o que é muito mais flexível."*

---

### 4. Template Method — `Cultura`

**O problema que resolve:** definir o esqueleto de um algoritmo numa classe abstrata, deixando os detalhes para as subclasses.

**Como funciona:**
```java
// Cultura.java — o esqueleto é final, ninguém pode mudar a ordem
public final void produzir() {
    prepararSolo();  // implementado na Cultura
    plantar();       // abstrato — cada cultura implementa
    crescer();       // implementado na Cultura
    colher();        // abstrato — cada cultura implementa
}
```

- `prepararSolo()` e `crescer()` têm implementação padrão na classe abstrata
- `plantar()` e `colher()` são abstratos — obrigam `Soja`, `Milho` e `Algodao` a implementar
- O método `produzir()` é `final` — a ordem nunca muda, só os detalhes

**Frase para apresentar:** *"Template Method garante que todo processo de produção siga a mesma sequência. A Soja e o Milho só definem o que é específico delas — o algoritmo geral está travado na classe mãe."*

---

### 5. Iterator — `Sensor` (classe iteradora)

**O problema que resolve:** percorrer uma coleção sem expor sua estrutura interna.

**Como funciona:**
- `Trator` guarda os sensores numa `List<ISensor>` — detalhe interno
- Quando você pede `getSensorIterator()`, ele devolve um `Sensor` (o iterador)
- O iterador expõe só `hasNext()` e `next()` — o cliente não sabe que por dentro é um array

```java
Sensor it = t1.getSensorIterator();
while (it.hasNext()) {
    System.out.println(it.next().getDescricao());
}
```

**Frase para apresentar:** *"Iterator abstrai a forma como navegamos pelos sensores. Se amanhã mudarmos de List para outro tipo de coleção, quem usa o iterador não muda nada."*

---

## Como os padrões se conectam

```
PrjPartner (Main)
│
├── Fazenda.getInstancia()           ← SINGLETON
│
├── Maquina.criar("JOHN_DEERE")      ← FACTORY
│     └── new Trator(                
│           new JohnDeereAdapter()   ← ADAPTER
│         )
│
├── t1.adicionarSensor(
│     new IADecorator(               ← DECORATOR (camada 2)
│       new GPSDecorator(            ← DECORATOR (camada 1)
│         new SensorBasico()         ← componente base
│     ))
│   )
│
├── t1.colher(new Soja())            ← TEMPLATE METHOD
│     └── Cultura.produzir()
│           ├── prepararSolo()
│           ├── plantar()            ← Soja implementa
│           ├── crescer()
│           └── colher()             ← Soja implementa
│
└── t1.getSensorIterator()           ← ITERATOR
      └── while hasNext → next()
```

---

## Perguntas que o professor pode fazer

### Sobre Singleton

**"O Singleton é thread-safe?"**
> Não. A implementação atual tem uma condição de corrida — dois threads poderiam criar instâncias simultâneas no `if (instancia == null)`. Para tornar thread-safe, usaríamos `synchronized` no método ou inicialização estática direta: `private static final Fazenda instancia = new Fazenda()`. Para fins acadêmicos, a versão atual demonstra o padrão corretamente.

**"Por que usar Singleton e não uma variável global?"**
> Porque Singleton garante que a criação é controlada pela própria classe. Uma variável global pode ser sobrescrita de fora; o Singleton não.

---

### Sobre Factory

**"Isso é Factory Method ou Simple Factory?"**
> É Simple Factory. O Factory Method do GoF exige uma hierarquia de criadores — uma classe abstrata com um método de fábrica abstrato, e subclasses que sobrescrevem esse método. Aqui usamos um método estático com `switch`, que é o Simple Factory. Ele cumpre o mesmo objetivo de desacoplar criação do cliente, mas de forma mais simples.

**"Qual seria a diferença se fosse Factory Method?"**
> Teríamos uma classe abstrata `FabricaDeMaquina` com método abstrato `criar()`, e subclasses concretas `FabricaJohnDeere`, `FabricaNewHolland`, etc. Mais flexível para extensão, mas mais complexo para este caso.

---

### Sobre Adapter

**"Qual é o Adaptee, o Target e o Adapter aqui?"**
> - **Target** (interface que o sistema espera): `IMaquina` com método `ligar()`
> - **Adaptee** (classe incompatível que já existe): `JohnDeereAPI` com método `startEngine()`
> - **Adapter** (faz a ponte): `JohnDeereAdapter` implementa `IMaquina` e chama `JohnDeereAPI.startEngine()` dentro de `ligar()`

**"Por que não modificar diretamente a JohnDeereAPI?"**
> Porque ela representa uma API de terceiro, um sistema legado ou uma biblioteca externa que não controlamos. O Adapter permite integração sem alterar o código que não é nosso.

---

### Sobre Decorator

**"Qual a diferença entre Decorator e herança?"**
> Herança define comportamento em tempo de compilação e cria explosão combinatória de subclasses. Com Decorator, combinamos comportamentos em tempo de execução — um trator pode ter GPS+IA, ou só GPS, ou só Clima, sem precisar criar `SensorComGPSeIA`, `SensorComGPSEClima`, etc.

**"O que acontece quando chamamos `getDescricao()` no IADecorator?"**
> `IADecorator.getDescricao()` retorna `"IA + " + sensor.getDescricao()`. O `sensor` interno é um `GPSDecorator`, que retorna `"GPS + " + sensor.getDescricao()`. Esse `sensor` interno é `SensorBasico`, que retorna `"Sensor"`. O resultado final é `"IA + GPS + Sensor"` — recursão encadeada.

---

### Sobre Template Method

**"Por que o método `produzir()` é `final`?"**
> Para garantir que nenhuma subclasse possa alterar a ordem do algoritmo. As subclasses só podem mudar o conteúdo dos passos (`plantar`, `colher`), não a sequência. É a essência do padrão: o esqueleto é fixo, os detalhes são variáveis.

**"Qual a diferença entre Template Method e Strategy?"**
> Template Method usa herança — a variação está nos métodos abstratos que a subclasse sobrescreve. Strategy usa composição — o algoritmo é encapsulado num objeto separado passado como parâmetro. Aqui passamos `new Soja()` para `colher()`, o que é uma mistura: a variação está na subclasse de `Cultura`.

---

### Sobre Iterator

**"Por que não usar o `Iterator` da API do Java (`java.util.Iterator`)?"**
> Poderíamos usar — e em código de produção deveríamos. A implementação manual foi feita para demonstrar o padrão em si, mostrando que `hasNext()` e `next()` são os contratos essenciais de qualquer iterador. O `java.util.Iterator` é a aplicação do mesmo padrão dentro da biblioteca do Java.

**"Qual o benefício de Iterator sobre um simples `for` na lista?"**
> O Iterator encapsula a coleção interna. Quem usa o iterador não sabe se por dentro há um array, uma lista encadeada ou uma árvore. Se mudarmos a estrutura interna do `Trator`, quem usa `getSensorIterator()` não precisa mudar nada.

---

## Resumo executivo para apresentar em 2 minutos

*"Implementamos 6 padrões de projeto GoF num sistema de fazenda inteligente em Java.*

*O **Singleton** garante uma única Fazenda. O **Factory** centraliza a criação dos tratores. O **Adapter** conecta as APIs incompatíveis das marcas John Deere, New Holland e Case a uma interface única. O **Decorator** permite compor sensores dinamicamente — GPS, IA e Clima podem ser combinados em qualquer ordem sem criar subclasses para cada combinação. O **Template Method** define o processo de colheita com ordem fixa, deixando cada cultura implementar seus detalhes específicos. O **Iterator** permite navegar pelos sensores de um trator sem expor a estrutura interna da coleção.*

*Todos os padrões têm um contexto real — o tema agro conecta os conceitos abstratos a um problema concreto e compreensível."*

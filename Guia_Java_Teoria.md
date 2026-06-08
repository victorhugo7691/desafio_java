# Guia Completo de Teoria em Java

Este documento reúne conceitos essenciais relacionados a técnicas de programação, estruturas de dados, paradigmas de programação, projeto e análise de algoritmos — tudo com explicações, análise de complexidade e exemplos em Java.

## Sumário
- Técnicas de Programação
- Estruturas de Dados
- Paradigmas de Programação
- Projeto e Análise de Algoritmos
- Boas Práticas e Ferramentas

---

## Técnicas de Programação

**1. Princípios SOLID**
- Single Responsibility: cada classe tem uma responsabilidade única.
- Open/Closed: estendido sem modificar código existente.
- Liskov Substitution: subclasses substituem superclasses.
- Interface Segregation: interfaces específicas menores.
- Dependency Inversion: depender de abstrações.

Exemplo (injeção de dependência simples):

```java
interface Notifier { void send(String msg); }
class EmailNotifier implements Notifier { public void send(String msg){ System.out.println("Email: " + msg);} }
class UserService {
  private final Notifier notifier;
  public UserService(Notifier notifier){ this.notifier = notifier; }
  public void register(String user){ notifier.send("Bem-vindo " + user); }
}
// Uso
// var svc = new UserService(new EmailNotifier()); svc.register("Ana");
```

**2. Programação Defensiva e Imutabilidade**
- Use validações de entrada e objetos imutáveis quando possível.

Exemplo de imutabilidade:

```java
final class Point {
  public final int x, y;
  public Point(int x, int y){ this.x = x; this.y = y; }
}
```

**3. Refatoração e Clean Code**
- Nomes claros, métodos curtos, evitar duplicação.

**4. Programação concorrente (básico)**
- Use `ExecutorService`, `CompletableFuture` e estruturas concorrentes (`ConcurrentHashMap`, `BlockingQueue`).

Exemplo com `CompletableFuture`:

```java
import java.util.concurrent.*;
CompletableFuture.supplyAsync(() -> "resultado")
  .thenAccept(r -> System.out.println("Recebido: " + r));
```

---

## Estruturas de Dados

Para cada estrutura: definição, complexidade típica, e exemplo em Java.

1) Arrays / Lists
- Acesso: O(1) (array), Inserção no fim O(1) amortizado (ArrayList).

```java
import java.util.*;
List<Integer> list = new ArrayList<>();
list.add(1); list.add(2);
int v = list.get(0); // O(1)
```

2) Pilha (Stack) e Fila (Queue)
- Operações principais: push/pop O(1), enqueue/dequeue O(1).

```java
Deque<Integer> stack = new ArrayDeque<>();
stack.push(10); int t = stack.pop();
Queue<Integer> q = new ArrayDeque<>();
q.add(1); int h = q.remove();
```

3) Conjunto (Set) e Mapa (Map)
- `HashSet`/`HashMap`: busca/inserção média O(1); `TreeMap`: O(log n).

```java
Map<String,Integer> freq = new HashMap<>();
freq.put("a", freq.getOrDefault("a",0)+1);
```

4) Listas Ligadas
- Inserção/removal em posições conhecidas O(1) se nó conhecido; acesso por índice O(n).

5) Árvores (BST, AVL, Red-Black)
- Pesquisa, inserção, remoção O(log n) em árvores balanceadas.

6) Grafos
- Representação: lista de adjacência ou matriz.
- Algoritmos: BFS (O(V+E)), DFS (O(V+E)), Dijkstra (O(E + V log V) com heap).

Exemplo: BFS em grafo representado por lista de adjacência

```java
import java.util.*;
class Graph {
  Map<Integer,List<Integer>> adj = new HashMap<>();
  void addEdge(int u,int v){ adj.computeIfAbsent(u,k->new ArrayList<>()).add(v); }
  List<Integer> bfs(int s){
    List<Integer> order = new ArrayList<>();
    Queue<Integer> q = new ArrayDeque<>();
    Set<Integer> seen = new HashSet<>();
    q.add(s); seen.add(s);
    while(!q.isEmpty()){ int u = q.remove(); order.add(u);
      for(int v: adj.getOrDefault(u, List.of())) if(seen.add(v)) q.add(v);
    }
    return order;
  }
}
```

---

## Paradigmas de Programação

1) Programação Orientada a Objetos (OOP)
- Encapsulamento, herança, polimorfismo.

```java
class Animal { void speak(){ System.out.println("...");} }
class Dog extends Animal { void speak(){ System.out.println("Au");} }
```

2) Programação Funcional (Java Streams, lambdas)
- Imutabilidade, funções de primeira classe, composição.

Exemplo Streams:

```java
List<String> names = List.of("Ana","Bruno","Carlos");
List<String> up = names.stream().map(String::toUpperCase).toList();
```

3) Programação Reativa / Concorrente
- `CompletableFuture`, `Flow` API e frameworks reativos (Reactor, RxJava).

---

## Projeto e Análise de Algoritmos

**Complexidade (Big-O)**
- Tempo e espaço; analisar pior caso, caso médio e melhor caso.

Tabela rápida:
- O(1), O(log n), O(n), O(n log n), O(n^2), O(2^n), O(n!)

**Exemplo: Busca binária**

```java
int binarySearch(int[] a, int x){
  int l=0, r=a.length-1;
  while(l<=r){
    int m = l + (r-l)/2;
    if(a[m]==x) return m;
    if(a[m]<x) l = m+1; else r = m-1;
  }
  return -1;
}
// Complexidade: O(log n)
```

**Exemplo: QuickSort (simplificado)**

```java
void quickSort(int[] a, int l, int r){
  if(l>=r) return;
  int p = partition(a,l,r);
  quickSort(a,l,p-1); quickSort(a,p+1,r);
}
int partition(int[] a,int l,int r){
  int piv = a[r]; int i = l;
  for(int j=l;j<r;j++) if(a[j]<piv) { int t=a[i];a[i]=a[j];a[j]=t; i++; }
  int t=a[i];a[i]=a[r];a[r]=t; return i;
}
// Tempo médio: O(n log n), pior: O(n^2)
```

**Programação dinâmica**
- Reconhecer subproblemas sobrepostos e subestrutura ótima.

Exemplo: Fibonacci com memoização

```java
long fib(int n, Map<Integer,Long> memo){
  if(n<=1) return n;
  return memo.computeIfAbsent(n,k-> fib(n-1,memo)+fib(n-2,memo));
}
// Uso: fib(50, new HashMap<>());
```

**Algoritmos em Grafos**
- Dijkstra para caminhos mínimos com arestas não-negativas.

```java
import java.util.*;
class Dijkstra {
  static long[] dijkstra(Map<Integer,List<int[]>> g, int src, int n){
    long[] dist = new long[n]; Arrays.fill(dist, Long.MAX_VALUE);
    PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingLong(a->a[1]));
    dist[src]=0; pq.add(new int[]{src,0});
    while(!pq.isEmpty()){
      int[] cur = pq.remove(); int u = cur[0]; long du = dist[u];
      for(int[] e: g.getOrDefault(u, List.of())){
        int v=e[0], w=e[1]; if(dist[v] > du + w){ dist[v] = du + w; pq.add(new int[]{v,(int)dist[v]}); }
      }
    }
    return dist;
  }
}
```

---

## Boas Práticas e Ferramentas

- Testes: JUnit, testes unitários e de integração.
- Profiling: VisualVM, async-profiler.
- Gerenciamento de dependências: Maven ou Gradle.
- Documentação: Javadoc, README conciso.

## Conclusão

Este guia apresenta os conceitos centrais que conectam teoria e prática em Java. Para cada seção, recomendo aprofundar com exercícios: implementar estruturas (lista ligada, heap), escrever testes para algoritmos e medir desempenho com dados maiores.

---

## Referências Rápidas
- Oracle Java Docs, CLRS (algoritmos), Effective Java (Bloch).

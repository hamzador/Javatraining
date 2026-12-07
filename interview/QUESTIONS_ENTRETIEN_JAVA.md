# Session d'entretien Java

Questions **les plus posees** + **pieges**. Reponses "modele oral" : assez precises pour un entretien, assez courtes pour les retenir.

Comment s'en servir :

1. Lire la question, repondre a voix haute **sans** regarder.
2. Comparer avec la reponse modele.
3. Relire la section **Piege** : c'est souvent la question de suivi.

---

## 1. Java, JVM, JDK, JRE

### Q. Difference JDK / JRE / JVM ?

- **JVM** : machine virtuelle. Execute le bytecode. Garbage collector, JIT, gestion memoire. Spec, pas un seul produit (HotSpot, OpenJ9...).
- **JRE** : JVM + bibliotheques (`rt` / modules). Pour **lancer** un programme.
- **JDK** : JRE + outils de **dev** (`javac`, `javadoc`, `jdb`, `jlink`...). Pour **compiler**.

**Piege :** "Le JDK contient le JRE ?" Historiquement oui. Depuis Java 11, le JRE autonome n'est plus distribue : on packe avec `jlink` un runtime custom.

### Q. Java est compile ou interprete ?

Les deux. `javac` compile vers **bytecode** (independant de l'OS). La JVM **interprete** puis le **JIT** compile les hot spots en natif.

**Piege :** "Java est 100% interprete" = faux. "Compile comme le C" = faux aussi (pas vers machine code au `javac`).

### Q. Pourquoi `main` est `static` ?

La JVM doit appeler `main` **sans** instancier la classe (sinon poule/oeuf : quel constructeur, quels args ?). `static` = methode de classe.

**Piege :** "On peut lancer un programme sans `main` ?" Un `static {}` s'execute au chargement, mais depuis Java 7 la JVM exige `main` pour une classe lancee. Un `static` qui throw peut afficher une `ExceptionInInitializerError`.

---

## 2. Types, egalite, memoire des objets

### Q. Types primitifs vs wrappers ?

Primitifs (`int`, `boolean`...) : valeur brute, pas d'objet, pas de `null`, sur la pile (variables locales) ou inline dans l'objet.

Wrappers (`Integer`, `Boolean`...) : objets heap, `null` possible, methodes (`parseInt`, `compareTo`). Necessaires dans les collections (`List<Integer>`, jamais `List<int>` avant les primitives specialized / Valhalla).

**Piege NPE :** `Integer x = null; int y = x;` -> unboxing -> `NullPointerException`. Tres courant.

### Q. `==` vs `equals` ?

- `==` : identite pour les objets (meme reference). Valeur pour les primitifs.
- `equals` : egalite metier. Defaut dans `Object` = `==`. `String`, `Integer`, `List` l'overrident.

**Piege String pool :**

```java
String a = "hello";
String b = "hello";
String c = new String("hello");
a == b;      // true  (literal interned)
a == c;      // false
a.equals(c); // true
```

`new String("hello")` force un objet heap distinct. `intern()` le ramene au pool.

### Q. Contrat `hashCode` / `equals` ?

Si `a.equals(b)` alors `a.hashCode() == b.hashCode()`. La reciproque est **fausse** (collisions).

Si tu overrids `equals`, **override `hashCode`**. Sinon `HashMap`/`HashSet` cassent : deux cles "egales" atterrissent dans des buckets differents.

**Piege :** cle de `HashMap` **mutable**. Tu puts, tu mutes un champ utilise dans `hashCode`, tu ne retrouves plus l'entree (memory leak logique). Les cles doivent etre immutables (`String`, records, objets immuables).

### Q. Cache d'Integer ?

`Integer.valueOf(int)` (et l'autoboxing) reutilise un cache **-128..127**. Au-dela, nouvel objet.

```java
Integer a = 127;
Integer b = 127;
a == b; // true
Integer c = 128;
Integer d = 128;
c == d; // false  (sauf si -XX:AutoBoxCacheMax elargi)
```

**Piege d'entretien numero 1.** Toujours `equals` sur les wrappers.

### Q. Java est pass-by-value ou pass-by-reference ?

**Pass-by-value uniquement.** Pour un objet, on copie la **reference** (un pointeur). Reassigner le parametre ne change pas la variable de l'appelant. Muter l'objet, oui.

```java
void reassign(List<Integer> list) { list = new ArrayList<>(); }     // appelant inchange
void mutate(List<Integer> list)   { list.add(1); }                  // appelant mute
```

**Piege :** "Java passe les objets par reference" = formulation fausse. On passe la valeur de la reference.

---

## 3. String, StringBuilder, StringBuffer

### Q. Pourquoi `String` est immutable ?

Securite (mots de passe, classloading, HashMap keys), cache du hash, string pool, thread-safety. `final` class : on ne peut pas subclasser pour casser l'immutabilite.

`concat` / `+` cree une **nouvelle** String.

**Piege :** boucle `s = s + x` -> O(n^2) objets. Utiliser `StringBuilder`.

### Q. String vs StringBuilder vs StringBuffer ?

| | Thread-safe | Mutable | Usage |
|---|---|---|---|
| String | oui (immutable) | non | constantes, cles, messages |
| StringBuilder | **non** | oui | concatenation locale (99% des cas) |
| StringBuffer | oui (`synchronized`) | oui | legacy, rarement utile |

Depuis Java 9, `s + t` est souvent compile via `StringConcatFactory` (invokedynamic), plus via `StringBuilder` explicite, mais **en boucle** tu ecris encore `StringBuilder`.

### Q. `String s = "a" + "b"` compile-time ?

Si les deux sont des **constantes compile-time**, le compilateur fold -> `"ab"` dans le pool. Si une variable est impliquee, c'est runtime.

---

## 4. OOP

### Q. Les 4 piliers ?

- **Encapsulation** : etat prive, acces via methodes. Invariant protege.
- **Abstraction** : exposer le "quoi", cacher le "comment" (`interface`, `abstract`).
- **Heritage** : `extends`, reutilisation, relation *is-a*. Un seul `extends` (classes).
- **Polymorphisme** : une reference parent, comportement enfant (`override`). Overload = polymorphism **compile-time** (ad-hoc).

### Q. Abstract class vs interface ?

- Classe abstraite : etat (champs), constructeur, methodes concretes **et** abstraites. Un seul parent.
- Interface : contrat. Java 8 : `default` / `static`. Java 9 : `private`. Java 8+ : plusieurs interfaces, **diamond** resolu en overridant.

Quand classe abstraite ? Code partage + etat commun. Quand interface ? Capacite (`Comparable`, `Runnable`), API publique.

**Piege :** "interface = 100% abstrait" est faux depuis Java 8.

### Q. Overload vs override ?

- **Overload** : meme nom, **signatures differentes** (params). Resolve a la **compile** selon le type **statique** de la reference.
- **Override** : meme signature, classe enfant. Resolve au **runtime** (type dynamique). `@Override` pour se proteger.

**Pieges override :**

- `static` : on ne override pas, on **cache** (hiding). Appel selon le type de la reference.
- `private` : invisible, ce n'est pas un override.
- `final` : override interdit.
- Covariant return : autorise (`Number` -> `Integer`).
- Exception : l'override ne peut pas **elargir** les checked exceptions.

### Q. Overload + `null` (piege celebre) ?

```java
void m(Object o) {}
void m(String s) {}
m(null); // appelle m(String) : le type le plus specifique
```

Si tu ajoutes `m(Integer i)`, `m(null)` devient **ambigu** -> ne compile plus.

Autoboxing vs varargs : `m(int)` gagne sur `m(Integer)` qui gagne sur `m(int...)`. L'ordre de resolution est un piege d'examen.

### Q. `this` vs `super` ? Constructeurs ?

`this()` / `super()` : **premiere** instruction du constructeur. Pas les deux. Si tu n'ecris rien, le compilateur insere `super()`.

Ordre d'init : super constructeur -> init instance (champs + blocs `{}`) -> corps du constructeur. Static : au chargement de la classe, super-classe d'abord.

**Piege :** appeler une methode overridable dans un constructeur : l'enfant n'est pas encore initialise, ses champs sont a 0/`null`.

### Q. Access modifiers ?

`private` < *package-private* (default) < `protected` < `public`.

`protected` : package + sous-classes (meme hors package). Souvent mal recité.

---

## 5. Collections

### Q. List : ArrayList vs LinkedList vs Vector ?

- **ArrayList** : tableau dynamique. `get` O(1), `add` amorti O(1), insert milieu O(n). Choix par defaut.
- **LinkedList** : noeuds doublement chaines. Insert/delete aux bouts O(1), acces index O(n). En pratique **plus lente** (cache CPU) : rarement le bon choix.
- **Vector** : comme ArrayList mais `synchronized`. Legacy. Preferer `Collections.synchronizedList` ou une concurrent collection.

**Piege :** `LinkedList` "toujours O(1) insert" : seulement si tu **as deja** le noeud. `list.add(index, x)` est O(n).

### Q. HashMap : comment ca marche ?

Tableau de buckets. `hashCode` -> index. Collision : liste chainee, **depuis Java 8** treeifie en `TreeNode` (red-black) si une bucket depasse ~8 et la table est assez grande. Load factor 0.75 : rehash (double capacite) au-dela.

`null` key : **une** autorisee (bucket 0). `null` values : oui.

**Piege Java 8 :** "HashMap = toujours linked list" = faux. "HashMap est thread-safe" = faux. Resize concurrent en Java 7 pouvait creer une **boucle infinie** (CPU 100%). Java 8 a change le resize, mais les data races restent.

### Q. HashMap vs Hashtable vs ConcurrentHashMap ?

| | Null | Thread-safe | Perf |
|---|---|---|---|
| HashMap | 1 key null | non | meilleure single-thread |
| Hashtable | aucun null | oui, lock sur **toute** la table | lent, legacy |
| ConcurrentHashMap | aucun null | oui, lock fin (bins) / CAS | le choix concurrent |

CHM : `size()` est une estimation sous concurrence. Pas de `ConcurrentModificationException` sur iteration (weakly consistent).

### Q. HashSet vs TreeSet vs LinkedHashSet ?

`HashSet` = HashMap cles. O(1) moyen, pas d'ordre.

`LinkedHashSet` : ordre d'**insertion**.

`TreeSet` : `TreeMap`, ordre **trie** (`Comparable`/`Comparator`). O(log n). **Pas de null** (depuis Java 7, `null` premier cassait compare).

### Q. Fail-fast vs fail-safe ?

- Fail-fast (`ArrayList`, `HashMap`) : `modCount`. Un iterator voit une mutation structurelle -> `ConcurrentModificationException`. **Best effort**, pas un contrat dur (le check n'est pas synchronise).
- Fail-safe / weakly consistent (`ConcurrentHashMap`, `CopyOnWriteArrayList`) : snapshot ou vue concurrente, pas de CME.

**Piege :** `for (x : list) list.remove(x)` -> CME. `iterator.remove()` est la voie legale. `removeIf` aussi.

### Q. `ArrayList.remove(int)` vs `remove(Object)` ?

```java
List<Integer> l = new ArrayList<>(List.of(1, 2, 3));
l.remove(1);             // index 1 -> enleve 2
l.remove(Integer.valueOf(1)); // enleve la valeur 1
```

Piege classique avec `List<Integer>`.

### Q. `Arrays.asList` / `subList` ?

`Arrays.asList` : **vue fixe** sur le tableau. `add`/`remove` -> `UnsupportedOperationException`. `set` marche et mute le tableau original.

`list.subList(from, to)` : vue. Muter la liste d'origine rend la vue undefined.

`Collections.unmodifiableList` : wrapper, la liste **originale** reste mutable. Pas une vraie immutabilite (Java 9+ `List.of` est vraiment immuable, et refuse `null`).

---

## 6. Generics

### Q. Type erasure ?

Les generics existent a la compile. Au runtime, `List<String>` = `List`. D'ou :

- pas de `new T()`
- pas de `instanceof List<String>`
- un seul bytecode, bridges synthetiques pour override

**Heap pollution :** heap avec un raw type, `ClassCastException` plus tard.

### Q. PECS ?

*Producer Extends, Consumer Super.*

- `List<? extends Number>` : tu **lis** des `Number`, tu n'ajoutes rien (sauf `null`).
- `List<? super Integer>` : tu **ajoutes** des `Integer`, tu lis des `Object`.

---

## 7. Exceptions

### Q. Checked vs unchecked ?

- **Checked** (`IOException`, `SQLException`) : doivent etre catch ou declarees `throws`. Compile-time.
- **Unchecked** : `RuntimeException` (`NPE`, `IllegalArgumentException`, `ConcurrentModificationException`) et `Error` (`OutOfMemoryError`, `StackOverflowError`).

`Error` : JVM, tu ne catch **presque jamais**.

**Piege `finally` :**

```java
try { return 1; }
finally { return 2; } // renvoie 2, avale le return (et une exception du try)
```

Ne **jamais** `return` / `throw` dans `finally`. Le `try-with-resources` ferme dans le `finally` implicite ; les exceptions de `close` deviennent **suppressed**.

### Q. Catch order ?

Du plus specifique au plus general. `catch (Exception)` avant `catch (IOException)` ne compile pas.

Multi-catch Java 7 : `catch (IOException | SQLException e)` — `e` est `final`.

### Q. `final` vs `finally` vs `finalize` ?

- `final` : variable non reassignable, methode non overridable, classe non extendable.
- `finally` : bloc toujours execute (sauf `System.exit`, crash JVM, infinite loop).
- `finalize()` : **deprecated**, jamais fiabilise. Remplace par `Cleaner` / try-with-resources.

---

## 8. Multithreading

### Q. Thread vs Runnable vs Callable ?

- `Thread` : worker. Etendre `Thread` est rigide (plus d'extends).
- `Runnable` : `run()`, pas de retour, pas d'exception checked.
- `Callable<V>` : `call()` retourne V, peut throw. Avec `ExecutorService` + `Future`.

**Piege :** `thread.run()` execute **dans le thread courant**. C'est `start()` qui cree le vrai thread. `start()` deux fois -> `IllegalThreadStateException`.

### Q. `synchronized` vs `volatile` vs `atomic` ?

- `synchronized` : exclusion mutuelle **et** visibilite (happens-before a l'entree/sortie du monitor).
- `volatile` : **visibilite** seulement (et atomicite des rw 64 bits). PAS d'atomicite `i++`.
- `AtomicInteger` : CAS, `incrementAndGet` atomique sans bloquer.

`i++` sur volatile n'est **pas** thread-safe (read-modify-write).

### Q. `wait` / `notify` vs `sleep` ?

| | Relache le monitor | Reveille |
|---|---|---|
| `wait()` | **oui** | `notify`/`notifyAll` / timeout / spurious |
| `sleep()` | non | fin du temps / interrupt |
| `yield()` | non | hint scheduler |

`wait`/`notify` sont sur **Object**, et **doivent** etre dans un `synchronized` sur le meme objet. Sinon `IllegalMonitorStateException`.

Toujours `wait` dans un `while` (pas `if`) : **spurious wakeup** + condition peut redevenir fausse.

**Piege :** `notify` vs `notifyAll`. Un seul waiter "mauvais" reveille -> deadlock. Preferer `notifyAll` ou un `Lock` + `Condition`.

### Q. Deadlock ?

4 conditions Coffman : exclusion mutuelle, hold and wait, no preemption, attente circulaire.

Exemple : T1 lock A puis B, T2 lock B puis A.

Prevention : **meme ordre** de prises de locks, timeouts (`tryLock`), eviter locks imbriques, detecter via `jstack` / ThreadMXBean.

**Piege :** deadlock != livelock (threads actifs mais ne progressent pas) != starvation.

### Q. Etats d'un thread ?

`NEW` -> `RUNNABLE` -> `BLOCKED` / `WAITING` / `TIMED_WAITING` -> `TERMINATED`.

Pas d'`RUNNING` dans l'API Java (c'est `RUNNABLE`).

### Q. ExecutorService ?

Pool de threads. `Executors.newFixedThreadPool`, `newCachedThreadPool` (danger : unbounded), `newSingleThreadExecutor`. Preferer `ThreadPoolExecutor` explicite en prod (queue bornee, `CallerRunsPolicy`).

`shutdown()` : plus de taches, finit les courantes. `shutdownNow()` : interrupt. `awaitTermination`.

**Piege :** `FixedThreadPool` + queue unbounded = OOM si producteur trop vite. `CachedThreadPool` = trop de threads.

### Q. `ThreadLocal` ?

Copie par thread. Utilise pour user context, `SimpleDateFormat` (qui n'est pas thread-safe).

**Piege :** dans un pool, **remove()** a la fin de la tache sinon leak : la valeur du thread recycle "fuite" vers la requete suivante.

### Q. `CountDownLatch` vs `CyclicBarrier` vs `Semaphore` ?

- Latch : 1 shot, threads attendent que N evenements aient eu lieu. Non reset.
- Barrier : N threads s'attendent **entre eux**, reutilisable.
- Semaphore : N permis. Mutex = semaphore(1).

---

## 9. JVM, memoire, GC

### Q. Stack vs Heap vs Metaspace ?

- **Stack** (par thread) : frames, locales, references. `StackOverflowError` (recursion infinie).
- **Heap** : objets. `OutOfMemoryError: Java heap space`. Young (Eden + Survivor) + Old.
- **Metaspace** (Java 8+, native) : metadata de classes. Remplace PermGen. `OutOfMemoryError: Metaspace` si trop de classes genérées (proxies, leaks de classloader).

### Q. GC, idees a citer ?

Reachability : GC roots (stack, static, JNI). Soft / weak / phantom references.

Generational hypothesis : la plupart des objets meurent jeunes.

Noms a connaitre : Serial, Parallel, G1 (defaut moderne), ZGC, Shenandoah. CMS **removed**.

**Piege :** `System.gc()` n'est qu'un **hint**. `finalize` n'est pas un destructeur C++.

### Q. Memory leak en Java ?

Oui. GC ne collecte que l'inatteignable. Leaks : collections statiques, caches sans borne, `ThreadLocal` non remove, listeners non deregistres, cles mutables, intern() excessif, classloader leaks (tomcat).

---

## 10. Java 8+ (Streams, Optional, modern Java)

### Q. Lambda et functional interface ?

Une interface **un** seul methode abstraite (`@FunctionalInterface`). `Predicate`, `Function`, `Consumer`, `Supplier`, `BiFunction`...

Method references : `String::valueOf`, `obj::method`, `List::new`.

### Q. Stream : lazy ? parallel ?

Pipeline : sources + intermediaires **lazy** (`map`, `filter`, `flatMap`) + terminal **eager** (`collect`, `forEach`, `reduce`).

Rien ne s'execute avant le terminal. Un stream **une seule** fois.

`parallelStream()` : ForkJoinPool common. Utile CPU-bound + data large + operations independantes. Dangereux avec etat partage, IO, order.

**Pieges streams :**

- `filter` puis `map` vs l'inverse : filtrer tot.
- `peek` pour debug, pas de logique metier (peut etre elide).
- `Collectors.toMap` : duplicate key -> exception. Fournir un merge function.
- `forEach` parallel : **pas** d'ordre. `forEachOrdered` si besoin.
- checked exception dans lambda : il faut wrapper (les FI n'en declarent pas).

### Q. `Optional` ?

Boite 0 ou 1. Retour de methode "peut-etre vide". `of` vs `ofNullable`. Chainer `map` / `flatMap` / `orElse` / `orElseGet` / `orElseThrow`.

**Pieges :**

- `orElse(compute())` evalue **toujours** compute. Preferer `orElseGet`.
- `optional.get()` sans check -> `NoSuchElementException`.
- Optional en **champ** / param / collection : anti-pattern.
- `Optional.of(null)` -> NPE. `ofNullable`.

### Q. `map` vs `flatMap` ?

`map` : 1 vers 1 (`Stream<T>` -> `Stream<R>`).  
`flatMap` : 1 vers n, **aplatit** (`Stream<List<T>>` -> `Stream<T>`). Sur Optional : decomposer `Optional<Optional<T>>`.

### Q. Java 14–21 a citer (bonus) ?

Records (DTO immuable, `equals`/`hashCode` auto), text blocks, `var` (local only), switch expression + pattern matching, sealed classes, virtual threads (21, Project Loom) : threads legers pour IO.

**Piege records :** pas pour les JPA entities mutables. Canonical constructor, pas de setters.

---

## 11. Spring / Hibernate (si backend)

### Q. Injection, bean scopes ?

DI : constructor injection **preferee** (immuable, testable, pas de reflexion). `@Component` / `@Service` / `@Repository`. Scope `singleton` (defaut) vs `prototype` vs `request`.

**Piege :** injecter un prototype dans un singleton : tu n'as **qu'une** instance. Lookup / `ObjectFactory` / `@Lookup`.

### Q. `@Transactional` piege ?

Proxy AOP : un `this.method()` **interne** ne passe pas par le proxy -> pas de transaction. Self-injection ou factoriser dans un autre bean.

`checked exception` : par defaut **ne rollback pas**. `rollbackFor = Exception.class`.

### Q. LazyInitializationException ?

Session Hibernate fermee, tu touches une collection lazy. Fix : fetch join, DTO query, `@Transactional` assez large (pas dans la vue), `OpenSessionInView` (debatable).

---

# Questions pieges (session express)

A poser / a retenir. La "bonne" reponse est souvent un **nuance**.

| # | Question piege | Reponse attendue |
|---|---|---|
| 1 | `Integer a=127; Integer b=127; a==b` ? Et 128 ? | Cache -128..127. 127 true, 128 false. |
| 2 | `"ab"=="a"+"b"` | true si constantes compile-time. |
| 3 | Java pass-by-reference ? | Non, pass-by-value (de la reference). |
| 4 | `==` sur String | Pool vs `new String`. Utiliser `equals`. |
| 5 | Override `equals` sans `hashCode` | HashMap casse. Contrat viole. |
| 6 | `HashMap` thread-safe ? | Non. CHM ou synchro externe. |
| 7 | `ConcurrentHashMap` autorise `null` ? | Non (ambiguité : absent vs null). |
| 8 | `ArrayList` vs `LinkedList` en vrai | ArrayList gagne presque toujours. |
| 9 | `i++` sur `volatile` | Pas atomique. |
| 10 | `wait` sans `synchronized` | `IllegalMonitorStateException`. |
| 11 | `thread.run()` vs `start()` | `run` = meme thread. |
| 12 | `static` override | Hiding, pas override. |
| 13 | Constructeur `synchronized` | Illegal. |
| 14 | `return` dans `finally` | Ecrase le return/throw du try. |
| 15 | `int x = (Integer) null` | NPE unboxing. |
| 16 | `null instanceof String` | **false**, jamais NPE. |
| 17 | `List.of(null)` | NPE. `List.of` refuse null. |
| 18 | `Arrays.asList(...).add` | `UnsupportedOperationException`. |
| 19 | `TreeMap` null key | NPE (compareTo). |
| 20 | Double-checked locking sans `volatile` | Broken (reordering). |
| 21 | Singleton + serialisation | `readObject` cree un 2e exemplaire. Enum ou `readResolve`. |
| 22 | Greedy coin change | Faux en general. DP. |
| 23 | BST : checker seulement enfants | Faux. Intervalle min/max. |
| 24 | `String.hashCode` cache | Oui, `String` cache son hash (immutabilite). |
| 25 | `final` sur un objet | La **reference** est fixe, l'objet peut etre mute. |
| 26 | `StringBuilder` thread-safe | Non. `StringBuffer` oui, mais eviter. |
| 27 | `HashSet` d'objets mutables | Comme HashMap keys : disparition logique. |
| 28 | `for-each` + `remove` | CME. `removeIf` / iterator. |
| 29 | `Optional.orElse(costly())` | `costly()` toujours evalue. |
| 30 | `==` sur deux `double` 0.1+0.2 | 0.1+0.2 != 0.3. IEEE-754. `BigDecimal`. |
| 31 | `Integer.MAX_VALUE + 1` | Overflow silencieux vers `MIN_VALUE`. |
| 32 | `short s=1; s=s+1` | Ne compile pas (`s+1` est `int`). `s+=1` compile. |
| 33 | Methode `private` + enfant meme signature | Pas un override. Deux methodes separees. |
| 34 | Interface 2 `default` meme signature | La classe **doit** overrider (diamond). |
| 35 | `static {}` throw Exception checked | Doit catch, sinon wrapped `ExceptionInInitializerError`. |
| 36 | `try` sans `catch` | Oui, avec `finally` ou try-with-resources. |
| 37 | `String.substring` Java 7 vs avant | Avant : partageait le `char[]` (leak). Depuis 7u6 : copie. |
| 38 | `Comparable` vs `Comparator` | Naturel dans la classe vs externe / 2e ordre. `compare` doit etre coherent avec `equals` (sinon TreeSet "perd" des egaux). |
| 39 | `LinkedHashMap` accessOrder | `true` = LRU natif. Base d'un vrai LRU. |
| 40 | Virtual threads = plus rapides CPU ? | Non : pour **attendre** (IO). CPU-bound : meme cout. Ne pas pin avec `synchronized` long (amelioré, mais rester prudent). |

---

## Mini oral : "explique-moi HashMap"

Reponse 60 secondes :

> Tableau de buckets, index = hash de la cle. Collision : liste, treeifiee en Java 8. Load factor 0.75, resize x2. `equals` **et** `hashCode` doivent etre coherents. Une cle `null`. Pas thread-safe : en concurrent j'utilise `ConcurrentHashMap`, qui ne prend pas de null. Si j'en fais une cle, l'objet est immutable.

Si on pousse : treeify threshold 8, untreeify 6, hash spread (`hash ^ (hash >>> 16)`), fail-fast iterators.

## Mini oral : "explique-moi le GC"

> Heap generationnel. Eden, objets survivants vers Survivor puis Old. Jeunes collectes frequentes et cheap. Quand Old est pleine : collect plus large. G1 : regions, pause cible. Un "leak" Java = objets encore references que je n'utilise plus.

---

## Checklist veille d'entretien

- [ ] Ecrire Two Sum, reverse list, valid parentheses, binary search **sans** IDE
- [ ] `==` vs `equals`, Integer cache, String pool
- [ ] HashMap interne + contrat hashCode/equals
- [ ] ArrayList vs HashMap vs ConcurrentHashMap
- [ ] `synchronized` / `volatile` / deadlock
- [ ] `Optional` et 2 pieges streams
- [ ] Singleton enum + DCL volatile
- [ ] Complexites : ArrayList add, HashMap get, TreeMap put, heap vs quickselect

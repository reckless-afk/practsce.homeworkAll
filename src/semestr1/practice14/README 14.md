# Практична робота №14: Поглиблена робота з `Map` (ієрархія реалізацій, `LinkedHashMap`, `TreeMap`, `EnumMap`, `ConcurrentHashMap`), `Generics` та оцінка складності алгоритмів (Big-O Complexity)

> **Предмет:** «Прикладне програмування мовою Java» (ДУІКТ)  
> **Пакет для виконання:** `semester1.practice14`  
> **Основний клас:** `Practice14.java`

---

## 🎯 Мета роботи

- **Досконало вивчити ієрархію інтерфейсу `Map<K, V>` у Java Collections Framework:**
  - Чітко усвідомити архітектурну відмінність: `Map<K, V>` **не наслідує** інтерфейси `Collection<E>` та `Iterable<E>`, оскільки зберігає пари «ключ $\to$ значення» (`Map.Entry<K, V>`), а взаємодіє з колекціями через представлення `keySet()`, `values()` та `entrySet()`.
  - Опанувати всі ключові реалізації `Map`: **`HashMap`**, **`LinkedHashMap`**, **`TreeMap`**, **`EnumMap`**, **`WeakHashMap`**, **`IdentityHashMap`**, **`Hashtable`**, **`Properties`** та **`ConcurrentHashMap`** — розуміти їхню внутрішню будову, порядок ключів, правила щодо `null` та потокобезпечність.
- **Навчитися обґрунтовано обирати реалізацію `Map` під конкретну інженерну задачу:**
  - Використовувати **`LinkedHashMap`** у режимі збереження порядку вставки (`accessOrder = false`) та в режимі порядку останнього доступу (`accessOrder = true`) для побудови **LRU-кешу** (*Least Recently Used*) через перевизначення `removeEldestEntry(...)`.
  - Застосовувати **`TreeMap`** для автоматичного сортування ключів (`Comparable` / `Comparator`) та навігаційних операцій (`firstKey()`, `lastKey()`, `subMap()`, `ceilingKey()`, `floorKey()`).
  - Використовувати високопродуктивну спеціалізовану реалізацію **`EnumMap`** для ключів-перелічень (`enum`) та потокобезпечну **`ConcurrentHashMap`** з атомарними методами `putIfAbsent()`, `compute()`, `merge()`.
- **Закріпити практичне використання узагальнень (`Generics`) у поєднанні з `Map`:**
  - Проєктувати власні узагальнені класи (`Repository<K, V>`, `LruCache<K, V>`) та узагальнені методи з обмеженнями параметрів типу (*Bounded Type Parameters*, наприклад `<K extends Comparable<K>>`, `<V extends Number>`).
- **Опанувати аналіз складності алгоритмів (Big-O Notation):**
  - Розуміти асимптотичну оцінку масштабованості алгоритмів у найгіршому випадку (*Worst Case*) та знати всі **7 основних класів складності**: $O(1)$, $O(\log n)$, $O(n)$, $O(n \log n)$, $O(n^2)$, $O(2^n)$, $O(n!)$.
  - Вільно орієнтуватися у зведеній таблиці Big-O для всіх основних колекцій Java (`ArrayList`, `LinkedList`, `ArrayDeque`, `PriorityQueue`, `HashSet`, `LinkedHashSet`, `TreeSet`, `EnumSet`, `HashMap`, `LinkedHashMap`, `TreeMap`, `EnumMap`, `ConcurrentHashMap`) та розуміти поняття **амортизованого часу `O(1)*`**.
  - Вміти практично оптимізовувати алгоритми з $O(n^2)$ до $O(n)$ за допомогою хеш-таблиць (`HashMap` / `HashSet`) та підтверджувати прискорення експериментальними замірами `System.nanoTime()`.
- **Закріпити культуру розробки з Git, Maven та GitHub:** розв'язати **40 практичних завдань** (5 блоків по 8 завдань), перевірити компіляцію командою `mvn clean test-compile` і вчасно завантажити роботу у власний GitHub-репозиторій (**до початку наступної пари**).

---

## 📚 1. Теоретичні відомості

### 1.1. Інтерфейс `Map<K, V>` та повна ієрархія в Java Collections Framework

У попередніх практичних роботах ми розглянули гілку **`Iterable` $\to$ `Collection`** (`List`, `Set`, `Queue`), де кожна структура зберігає окремі елементи типу `E`. Натомість **`java.util.Map<K, V>`** (словник / асоціативний масив) призначений для зберігання **унікальних ключів `K`**, кожному з яких поставлено у відповідність певне **значення `V`**.

> [!IMPORTANT]
> **Фундаментальний факт архітектури JCF:**
> Інтерфейс **`Map<K, V>` НЕ наслідує `Collection<E>` та НЕ наслідує `Iterable<E>`!**
> Через це:
> - у `Map` немає методу `add(E e)` — замість нього використовується **`put(K key, V value)`**;
> - `Map` не можна напряму передати в цикл `for-each` (`for (var x : map)` — помилка компіляції!);
> - натомість `Map` надає три «колекційні представлення» (*Collection Views*):
>   - `Set<K> keySet()` — множина всіх ключів;
>   - `Collection<V> values()` — колекція всіх значень;
>   - `Set<Map.Entry<K, V>> entrySet()` — множина пар «ключ-значення» для ефективного обходу.

#### Повна ієрархія інтерфейсів та реалізацій `Map` у Java

```mermaid
classDiagram
    class Map~K, V~ {
        <<interface>>
        +put(K key, V value) V
        +get(Object key) V
        +remove(Object key) V
        +containsKey(Object key) boolean
        +keySet() Set~K~
        +values() Collection~V~
        +entrySet() Set~Entry~
    }
    class SortedMap~K, V~ {
        <<interface>>
        +firstKey() K
        +lastKey() K
        +subMap(K from, K to) SortedMap
    }
    class NavigableMap~K, V~ {
        <<interface>>
        +lowerKey(K key) K
        +floorKey(K key) K
        +ceilingKey(K key) K
        +higherKey(K key) K
    }
    class ConcurrentMap~K, V~ {
        <<interface>>
        +putIfAbsent(K key, V val) V
        +compute(K key, BiFunction) V
        +merge(K key, V val, BiFunction) V
    }
    class Dictionary~K, V~ {
        <<abstract / legacy>>
    }

    class HashMap~K, V~ {
        Хеш-таблиця (масив + список/дерево)
    }
    class LinkedHashMap~K, V~ {
        Хеш-таблиця + двозв'язний список
    }
    class TreeMap~K, V~ {
        Червоно-чорне дерево (Red-Black)
    }
    class EnumMap~K, V~ {
        Масив Object[] за enum.ordinal()
    }
    class WeakHashMap~K, V~ {
        Слабкі посилання WeakReference на ключі
    }
    class IdentityHashMap~K, V~ {
        Порівняння ключів за == (посиланням)
    }
    class Hashtable~K, V~ {
        Застаріла synchronized хеш-таблиця
    }
    class Properties {
        Конфігурація String -> String
    }
    class ConcurrentHashMap~K, V~ {
        CAS + блокування бакетів (Java 8+)
    }

    Map~K, V~ <|-- SortedMap~K, V~ : extends
    SortedMap~K, V~ <|-- NavigableMap~K, V~ : extends
    Map~K, V~ <|-- ConcurrentMap~K, V~ : extends

    Map~K, V~ <|.. HashMap~K, V~ : implements
    HashMap~K, V~ <|-- LinkedHashMap~K, V~ : extends
    NavigableMap~K, V~ <|.. TreeMap~K, V~ : implements
    Map~K, V~ <|.. EnumMap~K, V~ : implements
    Map~K, V~ <|.. WeakHashMap~K, V~ : implements
    Map~K, V~ <|.. IdentityHashMap~K, V~ : implements
    Dictionary~K, V~ <|-- Hashtable~K, V~ : extends
    Map~K, V~ <|.. Hashtable~K, V~ : implements
    Hashtable~K, V~ <|-- Properties : extends
    ConcurrentMap~K, V~ <|.. ConcurrentHashMap~K, V~ : implements
```

#### Порівняльна таблиця всіх реалізацій `Map`

| Реалізація | Внутрішня структура | Порядок ключів | `null`-ключ | `null`-значення | Потокобезпечність | Основне призначення |
| :--- | :--- | :--- | :---: | :---: | :---: | :--- |
| **`HashMap`** | Хеш-таблиця (масив бакетів + список / Red-Black дерево при $\ge 8$ колізіях) | Довільний (хаотичний) | ✅ (1 шт.) | ✅ | ❌ Ні | Універсальний вибір за замовчуванням ($O(1)$) |
| **`LinkedHashMap`** | Хеш-таблиця + двозв'язний список вузлів | Порядок додавання (`false`) або доступу (`true`) | ✅ (1 шт.) | ✅ | ❌ Ні | Збереження порядку, побудова LRU-кешів |
| **`TreeMap`** | Червоно-чорне дерево (*Red-Black Tree*) | Відсортований (`Comparable` / `Comparator`) | ❌ **NPE** | ✅ | ❌ Ні | Сортовані словники, діапазони (`subMap`, `ceilingKey`) |
| **`EnumMap`** | Внутрішній масив `Object[]` довжиною `Enum.values().length` | Порядок оголошення констант в `enum` | ❌ **NPE** | ✅ | ❌ Ні | Надшвидка та компактна мапа для `enum`-ключів |
| **`WeakHashMap`** | Хеш-таблиця зі слабкими посиланнями (`WeakReference`) на ключі | Довільний (хаотичний) | ✅ (1 шт.) | ✅ | ❌ Ні | Кеші метаданих: GC автоматично видаляє записи без сильних посилань на ключ |
| **`IdentityHashMap`** | Хеш-таблиця з відкритою адресацією; порівняння через **`==`** замість `equals()` | Довільний (хаотичний) | ✅ (1 шт.) | ✅ | ❌ Ні | Серіалізація графів об'єктів, проксі, де важлива саме ідентичність посилання |
| **`Hashtable`** | Застаріла хеш-таблиця (Java 1.0, `extends Dictionary`) | Довільний (хаотичний) | ❌ **NPE** | ❌ **NPE** | ✅ Так (`synchronized` на кожному методі) | **Legacy** — не рекомендується в новому коді через глобальне блокування |
| **`Properties`** | Спадкоємець `Hashtable<Object, Object>` | Довільний (хаотичний) | ❌ **NPE** | ❌ **NPE** | ✅ Так (успадковано) | Читання та збереження файлів налаштувань `.properties` (`String -> String`) |
| **`ConcurrentHashMap`** | Хеш-таблиця з CAS-операціями та блокуванням окремих бакетів | Довільний (хаотичний) | ❌ **NPE** | ❌ **NPE** | ✅ Так (висока конкурентність) | Сучасна потокобезпечна мапа для багатопотокових застосунків |

---

### 1.2. Критерії вибору реалізації `Map` та практичні приклади

Правильний вибір реалізації `Map` залежить від чотирьох головних питань: чи потрібна потокобезпечність, чи є ключі типом `enum`, чи потрібен певний порядок обходу, та чи допустимі `null`-значення.

```mermaid
flowchart TD
    Start{"Чи потрібна багатопотокова безпека?"}
    Start -->|"Так"| CHM["ConcurrentHashMap — CAS + bucket locks, без null"]
    Start -->|"Ні"| IsEnum{"Чи є ключі типом enum?"}
    IsEnum -->|"Так"| EM["EnumMap — масив за ordinal, без null-ключів"]
    IsEnum -->|"Ні"| NeedOrder{"Який порядок ключів потрібен?"}
    NeedOrder -->|"Порядок НЕ важливий"| HM["HashMap — найшвидший вибір за замовчуванням, O(1)"]
    NeedOrder -->|"Порядок вставки або LRU-доступу"| LHM["LinkedHashMap — accessOrder = false / true"]
    NeedOrder -->|"Відсортований порядок / діапазони"| TM["TreeMap — Red-Black Tree, O(log n), без null-ключів"]
```

#### Порівняння режимів порядку ключів на практиці

1. **Хаотичний порядок (`HashMap`):** позиція запису визначається хеш-кодом ключа (`hash(key) & (n - 1)`), тому порядок виведення не збігається ані з порядком вставки, ані з алфавітом.
2. **Порядок додавання або доступу (`LinkedHashMap`):**
   - `new LinkedHashMap<>()` (`accessOrder = false`, за замовчуванням) — ітерація суворо повторює порядок першого додавання ключів.
   - `new LinkedHashMap<>(16, 0.75f, true)` (`accessOrder = true`) — при кожному виклику `get(key)` або `put(key, val)` запис автоматично переміщується в кінець списку (як найсвіжіший). Це ідеальна база для **LRU-кешу** (*Least Recently Used*):
   ```java
   // Мінімалістичний LRU-кеш фіксованого розміру 3 на базі LinkedHashMap:
   Map<String, String> lruCache = new LinkedHashMap<>(4, 0.75f, true) {
       @Override
       protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
           return size() > 3; // Автоматично витісняє найдавніше невикористаний елемент!
       }
   };
   ```
3. **Відсортований порядок та навігація (`TreeMap`):**
   - Ключі завжди відсортовані за зростанням (`Comparable`) або за переданим `Comparator` (наприклад, `Collections.reverseOrder()` для спадання).
   - Підтримує навігаційні методи інтерфейсу `NavigableMap`: `firstKey()`, `lastKey()`, `subMap(from, to)`, `headMap(to)`, `tailMap(from)`, `floorKey(k)`, `ceilingKey(k)`.
4. **Порядок констант `enum` (`EnumMap`):**
   - Замість хешування використовує пряму індексацію масиву `vals[key.ordinal()]` — жодних колізій, мінімальне споживання пам'яті та гарантований порядок оголошення констант в `enum`.

> [!WARNING]
> **Чому `null`-ключі заборонені в `TreeMap`, `EnumMap` та `ConcurrentHashMap`?**
> - У **`TreeMap`** для визначення позиції ключа у дереві викликається `key.compareTo(...)`. Виклик методу на `null` негайно кидає **`NullPointerException`**.
> - У **`EnumMap`** індекс комірки обчислюється через `key.ordinal()` — `null` не має константи `enum` і кидає **`NullPointerException`**.
> - У **`ConcurrentHashMap`** (та legacy `Hashtable`) заборонені **і `null`-ключі, і `null`-значення**: у багатопотоковому середовищі повернення `null` із `map.get(k)` не дозволило б однозначно відрізнити ситуацію «ключа немає в мапі» від ситуації «ключ є, але його значення `null`», оскільки між перевіркою `containsKey(k)` і викликом `get(k)` інший потік міг змінити мапу!

#### Практичні приклади `EnumMap`, `ConcurrentHashMap` та `Generics`

```java
// 1. EnumMap: передаємо клас перелічення у конструктор
enum Severity { LOW, MEDIUM, HIGH, CRITICAL }
EnumMap<Severity, Integer> alertCounts = new EnumMap<>(Severity.class);
alertCounts.put(Severity.CRITICAL, 3);
alertCounts.put(Severity.LOW, 12);
// Ітерація завжди піде у порядку оголошення: LOW -> CRITICAL

// 2. ConcurrentHashMap: атомарні методи без ручного synchronized
ConcurrentHashMap<String, Integer> visits = new ConcurrentHashMap<>();
visits.putIfAbsent("/home", 1);                      // Додасть, лише якщо ключа ще немає
visits.merge("/home", 1, Integer::sum);              // Атомарно збільшить лічильник до 2
visits.compute("/api", (k, v) -> v == null ? 1 : v + 1); // Атомарне обчислення значення

// 3. Generics із обмеженням типу (Bounded Type Parameter):
// Тільки ключі, які вміють порівнювати себе (Comparable), можуть потрапити у TreeMap!
public static <K extends Comparable<K>, V> TreeMap<K, V> toSortedMap(Map<K, V> source) {
    return new TreeMap<>(source);
}
```

---

### 1.3. Аналіз складності алгоритмів (Big-O Notation)

**Big-O нотація ($O$-нотація)** — це математичний спосіб описати **масштабованість алгоритму**: як швидко зростає кількість елементарних операцій (часова складність) або обсяг пам'яті (просторова складність) при збільшенні розміру вхідних даних $n \to \infty$.

> [!NOTE]
> **Чому ми оцінюємо алгоритми через Big-O, а не лише в мілісекундах?**
> Час у мілісекундах залежить від процесора, навантаження ОС та роботи JIT-компілятора. **Big-O вимірює асимптотику у найгіршому випадку (*Worst Case*)**, відкидаючи константні множники та молодші доданки:
> - $3n + 15 \implies O(n)$
> - $2n^2 + 50n + 1000 \implies O(n^2)$
> - $500 \implies O(1)$

#### Ієрархія 7 основних класів складності (від найшвидшого до найповільнішого)

```mermaid
flowchart LR
    O1["O(1) — Константна (Ідеально)"] --> Olog["O(log n) — Логарифмічна (Дуже швидко)"]
    Olog --> On["O(n) — Лінійна (Добре)"]
    On --> Onlog["O(n log n) — Лінійно-логарифмічна (Прийнятно)"]
    Onlog --> On2["O(n²) — Квадратична (Повільно)"]
    On2 --> O2n["O(2ⁿ) — Експоненціальна (Небезпечно)"]
    O2n --> Onf["O(n!) — Факторіальна (Катастрофа)"]
```

#### Детальний розбір усіх 7 класів складності та приклади кількості операцій

| Клас Big-O | Назва | Типові приклади в Java | $n = 10$ | $n = 20$ | $n = 100$ | $n = 1\,000$ |
| :--- | :--- | :--- | ---: | ---: | ---: | ---: |
| **$O(1)$** | **Константна** | `array[i]`, `ArrayList.get(i)`, `HashMap.get(k)` (у середньому) | `1` | `1` | `1` | `1` |
| **$O(\log n)$** | **Логарифмічна** | `Arrays.binarySearch()`, `TreeMap.get(k)`, `TreeSet.contains(x)` | `~3` | `~4` | `~7` | `~10` |
| **$O(n)$** | **Лінійна** | Один цикл `for`, `ArrayList.contains(x)`, `LinkedList.get(i)` | `10` | `20` | `100` | `1 000` |
| **$O(n \log n)$** | **Лінійно-логарифмічна** | `Arrays.sort()`, `Collections.sort()` (TimSort / MergeSort) | `~33` | `~86` | `~664` | `~9 966` |
| **$O(n^2)$** | **Квадратична** | Вкладені цикли `for` у `for`, Bubble Sort, пошук пар у `List` | `100` | `400` | `10 000` | `1 000 000` |
| **$O(2^n)$** | **Експоненціальна** | Наївна рекурсія `fib(n)`, перебір усіх підмножин | `1 024` | `1 048 576` | $1.26 \times 10^{30}$ | $1.07 \times 10^{301}$ |
| **$O(n!)$** | **Факторіальна** | Повний перебір усіх перестановок, задача комівояжера (TSP) | `3 628 800` | $2.43 \times 10^{18}$ | $9.33 \times 10^{157}$ | $\infty$ (необчислювано) |

#### Як розпізнати клас складності у коді Java?

```java
// 1. O(1) — Константна: час не залежить від розміру n
int first = array[0];
Integer score = hashMap.get("Alice");

// 2. O(log n) — Логарифмічна: область пошуку ділиться навпіл на кожному кроці
int idx = Arrays.binarySearch(sortedArray, target);
String leader = treeMap.get(2500);

// 3. O(n) — Лінійна: один прохід по всіх n елементах
for (int x : array) {
    sum += x;
}

// 4. O(n log n) — Лінійно-логарифмічна: ефективне сортування
Collections.sort(list);

// 5. O(n^2) — Квадратична: вкладений цикл або лінійний пошук усередині циклу
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) { // n * n операцій!
        checkPair(i, j);
    }
}

// 6. O(2^n) — Експоненціальна: кожен виклик розгалужується на 2 рекурсивних виклики
static long fibNaive(int n) {
    if (n <= 1) return n;
    return fibNaive(n - 1) + fibNaive(n - 2);
}

// 7. O(n!) — Факторіальна: цикл усередині рекурсії, що перебирає всі перестановки
```

> [!TIP]
> **Класичний інженерний трюк оптимізації (Space-Time Tradeoff):**
> Якщо ви бачите вкладений цикл або виклик `list.contains(x)` усередині циклу по іншому списку — це **$O(n^2)$**. Якщо попередньо завантажити один зі списків у `HashSet` або `HashMap` за $O(n)$, а потім виконувати пошук за $O(1)$, загальна складність алгоритму впаде з **$O(n^2)$ до $O(n)$** — на $10\,000$ елементах це прискорення у **сотні та тисячі разів**!

---

### 1.4. Порівняльна таблиця Big-O для колекцій Java

Нижче наведено зведену довідкову таблицю асимптотичної складності ключових операцій для всіх основних колекцій Java Collections Framework:

| Колекція | Інтерфейс | Внутрішня будова | Порядок елементів | `get` / доступ | `contains` / пошук | `put` / `add` (вставка) | `remove` (видалення) |
| :--- | :--- | :--- | :--- | :---: | :---: | :---: | :---: |
| **`ArrayList`** | `List` | Динамічний масив `Object[]` | Порядок вставки (індекси) | $O(1)$ | $O(n)$ | $O(1)^*$ (в кінець)<br>$O(n)$ (в середину) | $O(n)$ (зсув)<br>$O(1)$ (з кінця) |
| **`LinkedList`** | `List`, `Deque` | Двозв'язний список вузлів `Node` | Порядок вставки | $O(n)$ (за індексом)<br>$O(1)$ (кінці) | $O(n)$ | $O(1)$ (кінці)<br>$O(n)$ (за індексом) | $O(1)$ (кінці/ітератор)<br>$O(n)$ (за значенням) |
| **`ArrayDeque`** | `Deque`, `Queue` | Кільцевий динамічний масив | Порядок FIFO / LIFO | $O(1)$ (`peekFirst/Last`) | $O(n)$ | $O(1)^*$ (`addFirst/Last`) | $O(1)$ (`pollFirst/Last`) |
| **`PriorityQueue`** | `Queue` | Двійкова купа (*Binary Min-Heap* у масиві) | Пріоритет (мін. елемент зверху) | $O(1)$ (`peek` мін.) | $O(n)$ | $O(\log n)$ | $O(\log n)$ (`poll`)<br>$O(n)$ (`remove(o)`) |
| **`HashSet`** | `Set` | Обгортка над `HashMap` | Довільний (хеш-порядок) | — (немає індексів) | $O(1)$ | $O(1)^*$ | $O(1)$ |
| **`LinkedHashSet`** | `Set` | Обгортка над `LinkedHashMap` | Порядок вставки | — | $O(1)$ | $O(1)^*$ | $O(1)$ |
| **`TreeSet`** | `NavigableSet` | Обгортка над `TreeMap` (Red-Black Tree) | Відсортований | $O(\log n)$ (`first/last`) | $O(\log n)$ | $O(\log n)$ | $O(\log n)$ |
| **`EnumSet`** | `Set` | Бітовий вектор (`long` / `long[]`) | Порядок оголошення `enum` | — | $O(1)$ | $O(1)$ | $O(1)$ |
| **`HashMap`** | `Map` | Хеш-таблиця (масив + список / дерево) | Довільний (хеш-порядок) | $O(1)$ | $O(1)$ (`containsKey`)<br>$O(n)$ (`containsValue`) | $O(1)^*$ | $O(1)$ |
| **`LinkedHashMap`** | `Map` | Хеш-таблиця + двозв'язний список | Порядок вставки / доступу | $O(1)$ | $O(1)$ (`containsKey`) | $O(1)^*$ | $O(1)$ |
| **`TreeMap`** | `NavigableMap` | Червоно-чорне дерево (*Red-Black Tree*) | Відсортований за ключем | $O(\log n)$ | $O(\log n)$ (`containsKey`) | $O(\log n)$ | $O(\log n)$ |
| **`EnumMap`** | `Map` | Прямий масив `Object[]` за `ordinal()` | Порядок оголошення `enum` | $O(1)$ | $O(1)$ (`containsKey`) | $O(1)$ | $O(1)$ |
| **`ConcurrentHashMap`** | `ConcurrentMap` | Хеш-таблиця з CAS + блокуванням бакетів | Довільний (хеш-порядок) | $O(1)$ | $O(1)$ (`containsKey`) | $O(1)^*$ | $O(1)$ |

> [!TIP]
> **Що означає зірочка `O(1)*` — амортизований константний час (*Amortized Constant Time*)?**
> У більшості викликів додавання елемента в кінець `ArrayList`, `ArrayDeque` або вставка у `HashMap` / `HashSet` виконується миттєво за **$O(1)$**. Проте час від часу внутрішній масив переповнюється:
> - в **`ArrayList`** при досягненні `capacity` відбувається розширення в $1.5$ раза і копіювання всіх $n$ елементів через `System.arraycopy` ($O(n)$);
> - у **`HashMap` / `LinkedHashMap` / `ConcurrentHashMap`** при перевищенні коефіцієнта завантаження (`loadFactor = 0.75`) таблиця подвоюється (**rehashing**) і всі записи перерозподіляються по нових бакетах ($O(n)$).
>
> Оскільки такі дорогі операції відбуваються експоненціально рідко (при $16, 32, 64, 128 \dots$), якщо «розмазати» їхню вартість на всі $n$ попередніх вставок, середня вартість однієї операції залишається константою — **`O(1)*`**.
> *(Примітка: у найгіршому теоретичному випадку тотальних хеш-колізій у `HashMap` складність одного пошуку стає $O(\log n)$ у Java 8+ завдяки перетворенню довгих ланцюжків $\ge 8$ на червоно-чорні дерева, або $O(n)$ для непорівнюваних ключів).*

---

### 1.5. Типові помилки та алгоритм здачі на GitHub

#### ⚠️ 6 найпоширеніших помилок при роботі з `Map`, `Generics` та Big-O

1. **Вставка `null`-ключа в `TreeMap`, `EnumMap` або `ConcurrentHashMap`:**
   ```java
   Map<String, Integer> sorted = new TreeMap<>();
   // sorted.put(null, 10); // 💥 NullPointerException!
   ```
2. **Зміна полів ключа після додавання в `HashMap`:**
   Якщо ви використали змінний (*mutable*) об'єкт як ключ у `HashMap`, а потім змінили поле, яке бере участь у `hashCode()`, мапа шукатиме ключ в іншому бакеті й «загубить» запис (`map.get(key)` поверне `null`). **Правило:** ключі в `Map` мають бути незмінними (*immutable* — `String`, `Integer`, `enum`, `record` або класи з `final`-полями).
3. **Пряме видалення з `Map` під час `for-each` по `entrySet()` / `keySet()`:**
   ```java
   // ❌ Викличе ConcurrentModificationException!
   for (String k : map.keySet()) {
       if (k.startsWith("OLD_")) map.remove(k);
   }
   // ✅ Правильно — через Iterator<Map.Entry<K, V>> або entrySet().removeIf(...):
   Iterator<Map.Entry<String, Integer>> it = map.entrySet().iterator();
   while (it.hasNext()) {
       if (it.next().getKey().startsWith("OLD_")) it.remove();
   }
   ```
4. **Неправильний порядок аргументів `subMap()` для `TreeMap` із `Collections.reverseOrder()`:**
   У `TreeMap` зі зворотним компаратором перший аргумент `fromKey` має бути **більшим** за `toKey` (`treeMap.subMap(100, 50)`), інакше виникне `IllegalArgumentException: fromKey > toKey`.
5. **Втрата типобезпеки `Generics` (`var map = new HashMap<>()` або сирі типи):**
   Комбінація `var` із порожнім `<>` виводить `HashMap<Object, Object>`. Завжди вказуйте типи або ліворуч (`Map<String, Integer> m = new HashMap<>();`), або праворуч (`var m = new HashMap<String, Integer>();`).
6. **Прихований $O(n^2)$ у циклах:**
   Виклик `list.contains(item)` або `map.containsValue(val)` усередині циклу на $n$ ітерацій непомітно перетворює алгоритм на квадратичний $O(n^2)$. Замість `containsValue()` створюйте зворотний індекс `HashMap` або використовуйте `HashSet`!

#### 🚀 Алгоритм здачі Практичної роботи №14 на GitHub

> [!IMPORTANT]
> - **Пакет виконання:** `semester1.practice14` (файл `Practice14.java`).
> - **⏰ Дедлайн здачі:** **до початку наступної пари**.
> - **Обов'язкова перевірка перед push:** переконайтеся, що проєкт компілюється без жодної помилки командою **`mvn clean test-compile`** (або через `Build Project` в IntelliJ IDEA).

```bash
mvn clean test-compile
git status
git add src/main/java/semester1/practice14/
git commit -m "feat(practice14): complete 40 tasks on Map hierarchy, Generics and Big-O complexity"
git push origin main
```
*(Якщо ваша структура проєкту зберігає вихідні файли у `src/semester1/practice14/` або основна гілка має назву `master`, адаптуйте шлях і назву гілки відповідно до вашого репозиторію.)*

---

## 💻 2. Практичні завдання (40 завдань)

Усі 40 завдань виконуються у пакеті **`semester1.practice14`** та викликаються послідовно з методу `main` класу **`Practice14.java`** (допоміжні класи й `enum` можна розмістити поруч у пакеті або як статичні вкладені класи). Завдання розбито на **5 тематичних блоків по 8 завдань** із поступовим зростанням складності:

- **Блок 1 (Завдання 1–8):** Порівняння `HashMap`, `LinkedHashMap` (включно з `accessOrder = true` для LRU-кешу) та `TreeMap` (`firstKey`, `lastKey`, `subMap`, `headMap`, `tailMap`, `descendingMap`, `ceilingKey`, `Comparator`, методи Java 8+).
- **Блок 2 (Завдання 9–16):** Спеціалізовані реалізації `EnumMap`, `ConcurrentHashMap` (`putIfAbsent`, `compute`, `merge`, заборона `null`, багатопотоковість), `WeakHashMap`, `IdentityHashMap`, `Properties`, `Hashtable` та контракт ключів.
- **Блок 3 (Завдання 17–24):** Практичне поєднання `Generics` із `Map`: узагальнені методи, узагальнений клас `Repository<K, V>`, обмеження `<K extends Comparable<K>>` та `<V extends Number>`, wildcards (`PECS`), злиття та фільтрація мап.
- **Блок 4 (Завдання 25–32):** Практичні задачі на оцінку та оптимізацію Big-O складності: перехід з $O(n^2)$ на $O(n)$ через `HashMap`/`LinkedHashMap`, бенчмарк `ArrayList.contains()` vs `HashMap.containsKey()`, дослідження $O(\log n)$ та мемоїзація $O(2^n) \to O(n)$.
- **Блок 5 (Завдання 33–40):** Комплексні прикладні задачі (зворотний індекс, LRU-кеш із метриками, багаторівневе групування, безпечне очищення через `Iterator`, групування анаграм, конфігураційний реєстр, підсумкова збірка `mvn clean test-compile` і `git push`).

---

### Блок 1: `HashMap`, `LinkedHashMap` (LRU `accessOrder = true`) та `TreeMap` (Завдання 1–8)

#### Завдання 1: Порівняння порядку ключів у `HashMap`, `LinkedHashMap` та `TreeMap`
1. Задайте масив пар місто $\to$ населення (6 записів): `Київ (2950)`, `Львів (720)`, `Одеса (1010)`, `Дніпро (980)`, `Харків (1420)`, `Вінниця (370)`.
2. Додайте ці самі пари в однаковому порядку до трьох структур через інтерфейс `Map<String, Integer>`:
   - `HashMap<String, Integer>`;
   - `LinkedHashMap<String, Integer>`;
   - `TreeMap<String, Integer>`.
3. Виведіть вміст кожної мапи у консоль і в коментарі поясніть різницю між хаотичним порядком (`HashMap`), порядком додавання (`LinkedHashMap`) та алфавітним сортуванням (`TreeMap`).

#### Завдання 2: `Map` не є `Collection` — три представлення (`keySet`, `values`, `entrySet`)
1. Створіть `LinkedHashMap<String, Double>` із 5 товарами та їхніми цінами.
2. Продемонструйте обхід мапи трьома способами:
   - через `keySet()` — вивести лише назви товарів;
   - через `values()` — порахувати сумарну вартість усіх товарів;
   - через `entrySet()` (`Map.Entry<String, Double>`) — знайти найдорожчий товар без повторних викликів `map.get(key)`.
3. Перевірте через `instanceof`, що `map instanceof Map` повертає `true`, а спроба присвоїти `Map` змінній типу `Collection` не компілюється.

#### Завдання 3: `LinkedHashMap` у режимі `accessOrder = true` (спостереження за порядком доступу)
1. Створіть `Map<String, String> accessMap = new LinkedHashMap<>(16, 0.75f, true);`.
2. Додайте 4 сторінки: `"home"`, `"catalog"`, `"cart"`, `"profile"`. Виведіть порядок ключів.
3. Виконайте послідовні читання `accessMap.get("home")` та `accessMap.get("catalog")`.
4. Знову виведіть `accessMap.keySet()` і переконайтеся, що `"home"` та `"catalog"` перемістилися в кінець (стали найсвіжішими), а `"cart"` став найстарішим елементом.

#### Завдання 4: Мінімальний LRU-кеш із перевизначенням `removeEldestEntry`
1. Створіть `LinkedHashMap<Integer, String>` із `accessOrder = true` та перевизначеним методом `removeEldestEntry(Map.Entry<Integer, String> eldest)`, який обмежує ємність кешу до **3 записів** (`return size() > 3;`).
2. Додайте ключі `1`, `2`, `3`. Прочитайте ключ `1` (`get(1)`), щоб «оновити» його свіжість.
3. Додайте ключ `4` і перевірте, що витіснився саме ключ `2` (найдавніше невикористаний), а не ключ `1`. Виведіть фінальний стан кешу.

#### Завдання 5: Навігаційні методи `TreeMap` (`firstKey`, `lastKey`, `subMap`, `ceilingKey`, `floorKey`)
1. Створіть `NavigableMap<Integer, String> timeline = new TreeMap<>();`, де ключ — рік історичної події Java (`1995`, `2004`, `2014`, `2018`, `2021`, `2023`), а значення — назва релізу (`Java 1.0`, `Java 5 (Generics)`, `Java 8 (Lambdas)`, `Java 11 LTS`, `Java 17 LTS`, `Java 21 LTS`).
2. Виведіть перший та останній ключі (`firstKey()`, `lastKey()`).
3. Знайдіть найближчий реліз до `2015` року знизу (`floorKey(2015)`) та зверху (`ceilingKey(2015)`).
4. Отримайте зріз подій із 2004 по 2021 рік включно за допомогою `subMap(2004, true, 2021, true)`.

#### Завдання 6: `TreeMap` із власним `Comparator` (сортування за спаданням і за довжиною ключа)
1. Створіть `TreeMap<Integer, String>` із компаратором **`Collections.reverseOrder()`** для збереження балів гравців від найбільшого до найменшого. Додайте 5 гравців і виведіть таблицю лідерів.
2. Отримайте діапазон балів від `2000` до `1500` через `subMap(2000, true, 1500, true)`, звернувши увагу на те, що при зворотному порядку `fromKey > toKey`.
3. Створіть другий `TreeMap<String, Integer>` із компаратором, що сортує рядки спочатку за довжиною, а при рівній довжині — за алфавітом (`Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder())`).

#### Завдання 7: Сучасні методи `Map` (`getOrDefault`, `putIfAbsent`, `computeIfAbsent`, `replaceAll`)
1. Створіть `HashMap<String, Integer> scores = new HashMap<>()` із балами 4 студентів.
2. Прочитайте бал наявного та відсутнього студента через `getOrDefault(name, 0)` без перевірок на `null`.
3. Додайте резервного студента через `putIfAbsent(...)`, створіть список оцінок через `computeIfAbsent(student, k -> new ArrayList<>()).add(grade)` та нарахуйте всім бонус `+5` балів одним викликом `scores.replaceAll((k, v) -> Math.min(100, v + 5))`.

#### Завдання 8: Зрізи `headMap`, `tailMap` та зворотне представлення `descendingMap` у `TreeMap`
1. Створіть `NavigableMap<Double, String> tariffs = new TreeMap<>()` із 6 тарифами за ціною (`99.0`, `149.0`, `249.0`, `399.0`, `599.0`, `899.0`).
2. Виведіть бюджетні тарифи дешевше `300.0` грн через `headMap(300.0, false)` та преміум-тарифи від `399.0` грн через `tailMap(399.0, true)`.
3. Отримайте зворотне представлення `tariffs.descendingMap()` і продемонструйте, що воно є «живим» відображенням оригінального `TreeMap` (зміна в ньому відбивається на оригіналі).

---

### Блок 2: Спеціалізовані реалізації `EnumMap`, `ConcurrentHashMap` та інші (Завдання 9–16)

#### Завдання 9: `EnumMap` для обліку статусів замовлень
1. Оголосіть `enum OrderStatus { NEW, PROCESSING, SHIPPED, DELIVERED, CANCELLED }`.
2. Створіть `EnumMap<OrderStatus, Integer> statusStats = new EnumMap<>(OrderStatus.class);` та ініціалізуйте всі статуси нулями, пройшовшись по `OrderStatus.values()`.
3. Напишіть метод оновлення статистики на основі масиву статусів 10 замовлень і виведіть підсумок — переконайтеся, що порядок виведення суворо відповідає оголошенню `enum`.

#### Завдання 10: `EnumMap<DayOfWeek, List<String>>` — розклад занять
1. Використайте стандартний `java.time.DayOfWeek` як ключ для `EnumMap<DayOfWeek, ArrayList<String>>`.
2. Додайте заняття для `WEDNESDAY`, `MONDAY`, `FRIDAY` у довільному порядку (через `computeIfAbsent(day, d -> new ArrayList<>()).add(subject)`).
3. Виведіть розклад і перевірте, що дні тижня автоматично виводяться у хронологічному порядку (`MONDAY` $\to$ `WEDNESDAY` $\to$ `FRIDAY`).

#### Завдання 11: Правила щодо `null` — експериментальна перевірка 4 реалізацій `Map`
1. Напишіть метод `public static void testNullSupport()`, який по черзі перевіряє вставку `null`-ключа та `null`-значення у:
   - `HashMap` (обидва дозволені);
   - `TreeMap` (`null`-ключ $\to$ `NullPointerException`, `null`-значення дозволене);
   - `EnumMap` (`null`-ключ $\to$ `NullPointerException`, `null`-значення дозволене);
   - `ConcurrentHashMap` (і `null`-ключ, і `null`-значення $\to$ `NullPointerException`).
2. Кожну небезпечну спробу обгорніть у `try-catch (NullPointerException e)` і виведіть наочну таблицю результатів у консоль.

#### Завдання 12: `ConcurrentHashMap` — атомарні методи `putIfAbsent`, `compute`, `merge`
1. Створіть `ConcurrentHashMap<String, Integer> wordFreq = new ConcurrentHashMap<>();`.
2. Задайте масив тегів із повторами: `{"java", "map", "generics", "java", "big-o", "map", "java"}`.
3. Продемонструйте роботу кожного з трьох методів:
   - `putIfAbsent("kotlin", 1)` (покажіть, що повторний `putIfAbsent("kotlin", 99)` не перезаписує значення!);
   - `merge(word, 1, Integer::sum)` для підрахунку частот усіх слів із масиву;
   - `compute("java", (k, v) -> v == null ? 0 : v * 10)` для масштабування лічильника.

#### Завдання 13: Знайомство з `Properties`, `IdentityHashMap` та `WeakHashMap`
1. **`Properties`:** створіть об'єкт `Properties`, задайте налаштування `"db.host"`, `"db.port"`, `"app.mode"` через `setProperty(...)` і прочитайте наявну та відсутню властивість через `getProperty(key, defaultValue)`.
2. **`IdentityHashMap`:** додайте два різні об'єкти `new String("KEY")` та `new String("KEY")` у звичайний `HashMap` (розмір стане `1`) і в `IdentityHashMap` (розмір стане `2`, бо порівнюються посилання `==`!).
3. **`WeakHashMap`:** у коментарі та короткому прикладі поясніть, чому для `WeakHashMap` ключ, створений через `new String("temp")` (без сильного посилання), може бути прибраний *Garbage Collector*-ом, а рядковий літерал `"temp"` — ні (бо зберігається у *String Pool*).

#### Завдання 14: Порівняння застарілого `Hashtable` та сучасного `ConcurrentHashMap`
1. Створіть `Hashtable<String, Integer>` та `ConcurrentHashMap<String, Integer>`.
2. Продемонструйте, що обидві структури відхиляють `null`-ключі та `null`-значення (`NullPointerException`).
3. Виміряйте час `100_000` операцій `put` + `get` у `Hashtable` проти `ConcurrentHashMap` і в коментарі поясніть, чому `ConcurrentHashMap` є сучасним стандартом замість legacy `Hashtable`.

#### Завдання 15: Багатопотоковий підрахунок подій у `ConcurrentHashMap`
1. Створіть `ConcurrentHashMap<String, Integer> endpointHits = new ConcurrentHashMap<>()`.
2. Запустіть `4` паралельні потоки (`Thread`), кожен із яких `10_000` разів атомарно збільшує лічильник ключа `"/api/orders"` через **`endpointHits.merge("/api/orders", 1, Integer::sum)`**.
3. Дочекайтеся завершення всіх потоків (`join()`) і переконайтеся, що фінальне значення дорівнює рівно **`40_000`** без втрат даних і без зовнішнього `synchronized`.

#### Завдання 16: Пастка змінного (mutable) ключа в `HashMap` та незмінні ключі
1. Створіть тестовий клас `MutableKey` із полем `String code`, яке бере участь у `equals()` та `hashCode()`.
2. Покладіть `MutableKey key = new MutableKey("A1")` у `HashMap<MutableKey, String>`, потім змініть `key.setCode("B2")` і покажіть, що `map.get(key)` тепер повертає **`null`** (запис «загубився» у старому бакеті!).
3. Покажіть правильне інженерне рішення: використання незмінного класу з `final`-полями або Java `record` як ключа `Map`.

---

### Блок 3: Практичне застосування `Generics` разом із `Map` (Завдання 17–24)

#### Завдання 17: Узагальнений клас `Repository<K, V>` на базі `LinkedHashMap`
1. Створіть узагальнений клас `Repository<K, V>` із приватним полем `private final Map<K, V> storage = new LinkedHashMap<>();`.
2. Реалізуйте методи:
   - `public void save(K id, V entity)` (із перевіркою `id != null && entity != null`);
   - `public V findById(K id)`;
   - `public boolean deleteById(K id)`;
   - `public Map<K, V> findAllSnapshot()` (повертає **захисну копію** `new LinkedHashMap<>(storage)`!).
3. Протестуйте `Repository<Integer, String>` (студенти) та `Repository<String, Double>` (курси валют).

#### Завдання 18: Узагальнений метод інвертування мапи `<K, V> Map<V, List<K>> invertMap(Map<K, V> source)`
1. Напишіть узагальнений статичний метод `public static <K, V> Map<V, List<K>> invertMap(Map<K, V> source)`, який міняє ключі та значення місцями (оскільки кілька ключів можуть мати однакове значення, значенням нової мапи стає `List<K>`).
2. Протестуйте метод на мапі `Map<String, String>` («студент $\to$ група»): `{"Анна":"ІПЗ-11", "Богдан":"ІПЗ-12", "Віра":"ІПЗ-11", "Денис":"ІПЗ-12"}` $\to$ `{"ІПЗ-11":["Анна","Віра"], "ІПЗ-12":["Богдан","Денис"]}`.

#### Завдання 19: Обмежений параметр типу `<K extends Comparable<K>>` — автосортування будь-якої `Map`
1. Напишіть узагальнений метод:
   ```java
   public static <K extends Comparable<K>, V> TreeMap<K, V> sortByKey(Map<K, V> input)
   ```
   який перетворює будь-яку передану `Map<K, V>` у відсортований `TreeMap<K, V>`.
2. Напишіть другий метод `public static <K extends Comparable<K>, V> K findMaxKey(Map<K, V> map)`, що знаходить найбільший ключ у будь-якій мапі через `compareTo`.
3. Протестуйте обидва методи з ключами типів `String` та `Integer`.

#### Завдання 20: Обмежений параметр типу `<V extends Number>` — універсальний калькулятор сум у `Map`
1. Напишіть узагальнений метод:
   ```java
   public static <K, V extends Number> double sumValues(Map<K, V> map)
   ```
   який приймає мапу з будь-якими числовими значеннями (`Integer`, `Double`, `Long`, `Float`) і повертає їхню суму як `double` через `value.doubleValue()`.
2. Додайте метод `public static <K, V extends Number> K findKeyWithMaxValue(Map<K, V> map)`.
3. Протестуйте обидва методи на `Map<String, Integer>` (продажі в штуках) та `Map<Integer, Double>` (суми транзакцій у гривнях).

#### Завдання 21: Узагальнений контейнер `FrequencyCounter<T>` на основі `HashMap<T, Integer>`
1. Спроєктуйте клас `FrequencyCounter<T>` із `Map<T, Integer> counts = new HashMap<>()`.
2. Реалізуйте методи `record(T item)` (через `merge(item, 1, Integer::sum)`), `getCount(T item)` (через `getOrDefault`), `getMostFrequent()` та статичний хелпер для перетворення у відсортований `TreeMap` (коли `T extends Comparable<T>`).
3. Протестуйте `FrequencyCounter<String>` на словах і `FrequencyCounter<Character>` на символах речення.

#### Завдання 22: Wildcards (`? extends` / `? super`) у методах із `Map`
1. Напишіть метод `public static void printNumericMap(Map<?, ? extends Number> map)`, який вміє друкувати `Map<String, Integer>`, `Map<Integer, Double>` та `Map<DayOfWeek, Long>` без помилок інваріантності дженериків.
2. Напишіть метод `public static <K, V> void copyEntries(Map<? extends K, ? extends V> source, Map<? super K, ? super V> target)` (принцип **PECS** — *Producer Extends, Consumer Super*).
3. Скопіюйте `Map<String, Integer>` у `Map<Object, Number>`, продемонструвавши гнучкість Wildcards.

#### Завдання 23: Узагальнений метод злиття двох мап із розв'язанням конфліктів (`BinaryOperator<V>`)
1. Напишіть узагальнений метод:
   ```java
   public static <K, V> Map<K, V> mergeMaps(Map<K, V> first, Map<K, V> second, BinaryOperator<V> resolver)
   ```
   який створює нову `LinkedHashMap<K, V>(first)` і додає всі записи з `second` через `result.merge(k, v, resolver)`.
2. Протестуйте метод на двох `Map<String, Integer>` (при збігу ключа — сума `Integer::sum`) та на двох `Map<String, String>` (при збігу ключа — об'єднання через `", "`).

#### Завдання 24: Узагальнена фільтрація `Map<K, V>` за умовою (`Predicate<Map.Entry<K, V>>`)
1. Напишіть узагальнений метод `public static <K, V> Map<K, V> filterMap(Map<K, V> source, Predicate<Map.Entry<K, V>> condition)`, який повертає нову `LinkedHashMap<K, V>`, що містить лише записи, які задовольняють умову `condition`.
2. Протестуйте метод на `Map<String, Double>` (відібрати товари дорожчі за `500.0` грн) та на `Map<Integer, String>` (відібрати парні ключі), перевіривши, що вихідна мапа не змінилася.

---

### Блок 4: Практичні задачі на оцінку та оптимізацію Big-O складності (Завдання 25–32)

#### Завдання 25: Класична задача *Two Sum* — оптимізація з $O(n^2)$ до $O(n)$ через `HashMap`
1. Дано масив цілих чисел `int[] nums` та цільову суму `int target`. Потрібно знайти індекси двох елементів, сума яких дорівнює `target`.
2. Реалізуйте обидва варіанти з підрахунком кількості виконаних операцій:
   - `twoSumNaive(int[] nums, int target)` — вкладений цикл $O(n^2)$;
   - `twoSumFast(int[] nums, int target)` — один прохід із `HashMap<Integer, Integer>` (значення $\to$ індекс) за **$O(n)$**.
3. Порівняйте кількість операцій на масиві з `5_000` елементів, де шукана пара стоїть наприкінці масиву.

#### Завдання 26: Бенчмарк пошуку — `ArrayList.contains()` ($O(n)$) проти `HashMap.containsKey()` ($O(1)$)
1. Заповніть `ArrayList<Integer>` та `HashMap<Integer, Boolean>` однаковими `50_000` числами (`0 .. 49_999`).
2. Виконайте `10_000` пошуків (`contains` / `containsKey`) для значень із другої половини діапазону та відсутніх значень, замірявши час через `System.nanoTime()`.
3. Виведіть час виконання в мілісекундах для обох структур та коефіцієнт прискорення; поясніть результат через Big-O ($O(m \cdot n)$ проти $O(m)$).

#### Завдання 27: Пошук перетину двох масивів без вкладених циклів ($O(n^2) \to O(n + m)$)
1. Згенеруйте два масиви ID користувачів по `20_000` елементів кожен.
2. Знайдіть спільні ID двома способами:
   - наївний підхід через вкладений цикл ($O(n \cdot m)$);
   - оптимізований підхід через `HashSet<Integer>` / `HashMap<Integer, Boolean>` ($O(n + m)$).
3. Переконайтеся, що кількість знайдених збігів ідентична, і виведіть порівняння часу виконання.

#### Завдання 28: Порівняння $O(1)$ (`HashMap`) проти $O(\log n)$ (`TreeMap`) на великих обсягах
1. Проведіть замір часу для `100_000` операцій `put` та `100_000` операцій `get` на `HashMap<Integer, Integer>` проти `TreeMap<Integer, Integer>`.
2. Продемонструйте різницю в часі та поясніть, за рахунок чого `HashMap` швидший на точковому пошуку ($O(1)$), але `TreeMap` виграє, коли потрібно отримати елементи у відсортованому діапазоні ($O(\log n)$ замість повного сортування $O(n \log n)$).

#### Завдання 29: Перевірка анаграм за лінійний час $O(n)$ через `HashMap<Character, Integer>`
1. Напишіть метод `public static boolean areAnagrams(String a, String b)`, який визначає, чи є два рядки анаграмами (наприклад, `"listen"` і `"silent"`, `"літо"` і `"тіло"`), не використовуючи сортування ($O(n \log n)$).
2. Використайте `HashMap<Character, Integer>`: інкрементуйте лічильники символів першого рядка, декрементуйте для другого і перевірте, що всі лічильники обнулилися — сумарна складність **$O(n)$**.

#### Завдання 30: Демонстрація вибухового зростання $O(2^n)$ vs мемоїзація в `HashMap` ($O(n)$)
1. Реалізуйте обчислення чисел Фібоначчі двома способами:
   - наївна рекурсія `fibNaive(int n)` зі складністю **$O(2^n)$** (підрахуйте кількість рекурсивних викликів для `n = 35`);
   - рекурсія з кешуванням (*Memoization*) у `HashMap<Integer, Long>` `fibMemo(int n, Map<Integer, Long> cache)` зі складністю **$O(n)$**.
2. Виведіть кількість викликів і час виконання для `n = 35` (наївний метод зробить понад `29` мільйонів викликів, а `HashMap`-мемоїзація — менше ніж `70`!).

#### Завдання 31: Перший неповторюваний символ у рядку за $O(n)$ через `LinkedHashMap`
1. Напишіть метод `public static Character findFirstUniqueChar(String text)`, який повертає перший символ, що зустрічається у рядку рівно один раз (наприклад, для `"abacabad"` $\to$ `'c'`, для `"swiss"` $\to$ `'w'`).
2. Використайте **`LinkedHashMap<Character, Integer>`** для підрахунку частот зі збереженням порядку появи символів (2 лінійні проходи $\implies$ **$O(n)$** замість наївного вкладеного циклу $O(n^2)$).

#### Завдання 32: Прихований $O(n)$ у `HashMap.containsValue()` та порівняння $O(\log n)$ бінарного пошуку проти $O(n)$
1. Заповніть `HashMap<Integer, String>` `50_000` парами (`i -> "VAL-" + i`) та порівняйте час `1_000` викликів `containsKey(...)` ($O(1)$) проти `1_000` викликів `containsValue(...)` ($O(n)$).
2. Окремо на відсортованому масиві `int[]` довжиною `1_000_000` порівняйте кількість ітерацій лінійного пошуку ($O(n)$) та власного/стандартного бінарного пошуку (`Arrays.binarySearch`, $O(\log n) \le 20$ кроків!).

---

### Блок 5: Комплексні прикладні задачі та фінальний push у GitHub (Завдання 33–40)

#### Завдання 33: Зворотний індекс текстових документів (`HashMap<String, Set<Integer>>`)
1. Дано 4 короткі документи (ID `1..4`) у `Map<Integer, String>`.
2. Побудуйте зворотний індекс (*Inverted Index*) — `Map<String, Set<Integer>>`, де кожному слову у нижньому регістрі відповідає відсортована множина `TreeSet<Integer>` ID документів, у яких це слово зустрічається.
3. Реалізуйте метод `searchWord(String word)`, що миттєво ($O(1)$) повертає номери всіх релевантних документів.

#### Завдання 34: Узагальнений `SimpleLruCache<K, V>` із лічильниками влучань (`hits`) та промахів (`misses`)
1. Створіть узагальнений клас `SimpleLruCache<K, V> extends LinkedHashMap<K, V>` із полем `maxCapacity`, режимом `accessOrder = true` та перевизначенням `removeEldestEntry`.
2. Додайте метод `V fetch(K key)`, який збільшує лічильник `hits` або `misses`, та метод `getHitRate()`.
3. Протестуйте кеш ємністю `3` на серії з `6` запитів і виведіть відсоток влучань (*Cache Hit Rate*).

#### Завдання 35: Багаторівневе групування даних (`EnumMap<Department, TreeMap<String, Double>>`)
1. Оголосіть `enum Department { ENGINEERING, DESIGN, MARKETING }`.
2. Побудуйте вкладену структуру `EnumMap<Department, TreeMap<String, Double>>`, яка групує працівників за відділами (у порядку `enum`), а всередині кожного відділу сортує їх за прізвищем (`TreeMap`) із зазначенням зарплати.
3. Обчисліть та виведіть фонд оплати праці кожного відділу та загальний бюджет компанії.

#### Завдання 36: Безпечна фільтрація та очищення `Map` через `Iterator<Map.Entry<K, V>>`
1. Створіть `LinkedHashMap<String, Integer> activeSessions` із 6 користувацькими сесіями (ключ — токен, значення — хвилин неактивності).
2. Спочатку у блоці `try-catch (ConcurrentModificationException e)` покажіть, чому `activeSessions.remove(k)` всередині `for-each` ламає обхід.
3. Потім безпечно видаліть усі прострочені сесії (`inactiveMinutes > 30`) за допомогою явного `Iterator<Map.Entry<String, Integer>>` та `it.remove()`.

#### Завдання 37: Комбінований аналітичний реєстр (швидкий пошук $O(1)$ + рейтинг $O(\log n)$)
1. Створіть міні-систему рейтингу товарів, що синхронно підтримує дві мапи:
   - `HashMap<String, Double> productPrices` — пошук ціни за артикулом за $O(1)$;
   - `TreeMap<Double, List<String>> priceIndex` — пошук товарів у ціновому діапазоні `subMap(minPrice, true, maxPrice, true)` за $O(\log n)$.
2. Додайте 6 товарів (включаючи 2 товари з однаковою ціною), перевірте миттєвий пошук за артикулом і вибірку всіх товарів у діапазоні `500.0 .. 1500.0` грн.

#### Завдання 38: Групування анаграм у кошики (`HashMap<String, List<String>>`)
1. Дано список слів: `List.of("eat", "tea", "tan", "ate", "nat", "bat", "tab")`.
2. Напишіть метод `public static Map<String, List<String>> groupAnagrams(List<String> words)`, який для кожного слова формує канонічний ключ (відсортовані символи слова через `Arrays.sort(chars)`) і додає слово у `HashMap<String, List<String>>` за допомогою `computeIfAbsent(...)`.
3. Виведіть усі згруповані набори анаграм та оцініть складність алгоритму ($O(n \cdot k \log k)$, де $k$ — максимальна довжина слова).

#### Завдання 39: Мультисередовищний менеджер конфігурацій (`EnumMap<Environment, ConcurrentHashMap<String, String>>`)
1. Оголосіть `enum Environment { DEV, STAGE, PROD }` та створіть клас `ConfigHub`, що всередині зберігає `EnumMap<Environment, ConcurrentHashMap<String, String>>`.
2. Реалізуйте методи `setConfig(Environment env, String key, String value)` (із перевіркою на `null`), `getConfig(Environment env, String key, String fallback)` та `exportAsProperties(Environment env)` (повертає об'єкт `java.util.Properties` — захисну копію конфігурації середовища).
3. Продемонструйте роботу для всіх трьох середовищ і підтвердіть ізоляцію налаштувань між `DEV` і `PROD`.

#### Завдання 40: Фінальна збірка, перевірка `mvn clean test-compile` та `git push` у GitHub
1. Переконайтеся, що всі 39 попередніх завдань структуровано викликаються з `Practice14.main`, консольний вивід охайно розділений заголовками блоків і програма завершується без неперехоплених винятків.
2. Запустіть перевірку компіляції проєкту:
   ```bash
   mvn clean test-compile
   ```
3. Зафіксуйте роботу в Git та відправте на GitHub **до початку наступної пари**:
   ```bash
   git status
   git add src/main/java/semester1/practice14/
   git commit -m "feat(practice14): complete 40 tasks on Map hierarchy, Generics and Big-O complexity"
   git push origin main
   ```
4. Переконайтеся у веб-інтерфейсі GitHub, що всі файли пакета `semester1.practice14` успішно завантажені.

---

## 📋 3. Чек-лист самоперевірки студента перед здачею

- [ ] **Ієрархія `Map`:** Я чітко розумію, чому `Map<K, V>` не наслідує `Collection<E>`, і вмію обходити мапу через `entrySet()`, `keySet()` та `values()`.
- [ ] **Вибір реалізації `Map`:** Я знаю відмінності між `HashMap`, `LinkedHashMap` (`accessOrder = false` і `true`), `TreeMap`, `EnumMap`, `WeakHashMap`, `IdentityHashMap`, `Hashtable`, `Properties` та `ConcurrentHashMap`.
- [ ] **Правила `null` та безпечна модифікація:** Я пам'ятаю, що `null`-ключі заборонені в `TreeMap`, `EnumMap`, `ConcurrentHashMap` і `Hashtable`, а видалення елементів під час обходу виконую виключно через `Iterator.remove()`.
- [ ] **Generics + `Map`:** Я не використовую сирі типи (`Map m = new HashMap()`) та `var m = new HashMap<>()`, вмію писати узагальнені класи `Repository<K, V>` і методи з `<K extends Comparable<K>>` та `<V extends Number>`.
- [ ] **Big-O Notation:** Я знаю всі 7 класів складності ($O(1)$, $O(\log n)$, $O(n)$, $O(n \log n)$, $O(n^2)$, $O(2^n)$, $O(n!)$), розумію значення амортизованого часу `O(1)*` і вмію прискорювати $O(n^2)$ алгоритми до $O(n)$ за допомогою `HashMap`.
- [ ] **Компіляція та GitHub:** Усі 40 завдань у `semester1.practice14` успішно проходять `mvn clean test-compile`, запушені у GitHub **до початку наступної пари**, а службові директорії (`target/`, `../../out`, `.idea/`) відсутні в репозиторії.

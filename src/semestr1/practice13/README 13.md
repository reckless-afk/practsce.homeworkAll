# Практична робота №13: Колекція `Map` у Java (Основний акцент — `HashMap`)

## 🎯 Мета роботи
- **Впевнено опанувати `HashMap<K, V>` — головну структуру даних формату «Ключ $\to$ Значення» у Java:**
  - Зрозуміти, коли потрібен саме `HashMap`, а не `ArrayList` чи `HashSet` (швидкий пошук значення за ключем за $O(1)$ замість перебору списку).
  - Навчитися виконувати всі ключові операції з `HashMap`: додавання й оновлення (`put`, `putIfAbsent`, `replace`), отримання (`get`, `getOrDefault`), перевірку наявності (`containsKey`, `containsValue`), видалення (`remove`, `clear`) та визначення розміру (`size`, `isEmpty`).
  - Опанувати всі три способи обходу `HashMap`: за ключами (`keySet()`), за значеннями (`values()`) та за парами «ключ–значення» (`entrySet()` і `Map.Entry<K, V>`), а також **безпечне видалення записів під час обходу** через `Iterator<Map.Entry<K, V>>`.
- **Освоїти базові практичні патерни роботи з `HashMap`:**
  - **Лічильники / частотний аналіз** (*Frequency Map*): підрахунок слів, символів, голосів, оцінок та кількості товарів за допомогою `getOrDefault(key, 0) + 1`.
  - **Індексація ООП-об'єктів за унікальним ключем:** зберігання об'єктів виду `HashMap<String, Student>` або `HashMap<String, Product>` для миттєвого пошуку за ID/артикулом.
  - **Групування даних:** побудова вкладених структур виду `HashMap<String, ArrayList<...>>` та `HashMap<String, HashSet<...>>`.
  - Розуміти роль методів **`equals()`** та **`hashCode()`** для ключів у `HashMap` і знати, чому ключ не можна змінювати після додавання в мапу.
- **Коротко ознайомитися з іншими видами `Map` для загальної картини:** розуміти, чим `LinkedHashMap` і `TreeMap` відрізняються від `HashMap`, і чому у переважній більшості реальних задач обирають саме **`HashMap`**.
- **Закріпити ООП у зв'язці з `HashMap`:** інкапсуляція (`private` мапи, захисна копія `new HashMap<>(...)`), композиція (`HAS-A`) та поліморфізм (`HashMap<String, БазовийКлас>`).
- **Закріпити роботу з Git та GitHub:** виконати практичні завдання і вчасно завантажити код у свій репозиторій (дедлайн — **до початку наступної пари**).

---

## 📚 1. Теоретичні відомості

### 1.1. Що таке `Map` і навіщо нам `HashMap`?

У попередніх роботах ви вже опанували:
- **`ArrayList`** — зберігає елементи за числовими індексами `0, 1, 2, ...`;
- **`HashSet`** — зберігає лише унікальні значення без дублікатів.

Але в реальних програмах дуже часто дані приходять **парами**:
- *Логін користувача* $\to$ *Об'єкт профілю* (`"alex_dev"` $\to$ `User(...)`)
- *Артикул товару* $\to$ *Ціна або кількість на складі* (`"SKU-101"` $\to$ `25`)
- *Назва предмету* $\to$ *Оцінка студента* (`"Java"` $\to$ `95`)
- *Англійське слово* $\to$ *Переклад українською* (`"apple"` $\to$ `"яблуко"`)

Якщо зберігати такі дані у `ArrayList`, то для пошуку оцінки з `"Java"` довелося б щоразу перебирати список циклом. А ось **`HashMap<K, V>`** (з пакету `java.util.HashMap`) дозволяє **миттєво** знайти значення за його ключем!

#### 📖 Аналогія з реального життя: Телефонна книга або гардероб із номерками
- **Ключ (`Key`)** — це ім'я контакту в телефоні або номерок від куртки в гардеробі. Ключі в одній `HashMap` **завжди унікальні** (не може бути двох різних записів під одним і тим самим ключем!).
- **Значення (`Value`)** — це номер телефону або сама куртка. Значення **можуть повторюватися** (різні люди можуть мати однаковий вік, різні товари — однакову ціну).
- Якщо ви робите `put(ключ, новеЗначення)` для ключа, який уже існує в мапі, **`HashMap` не створює дублікат, а перезаписує старе значення новим!**

```mermaid
flowchart LR
    subgraph HM ["HashMap&lt;String, Integer&gt; (Предмет → Оцінка)"]
        direction TB
        E1["'Java' ──▶ 95"]
        E2["'Math' ──▶ 88"]
        E3["'SQL'  ──▶ 95  (значення можуть повторюватись!)"]
        E4["'Git'  ──▶ 100"]
    end

    K["keySet() → Set&lt;String&gt;<br/>['Java', 'Math', 'SQL', 'Git']"]
    V["values() → Collection&lt;Integer&gt;<br/>[95, 88, 95, 100]"]
    ES["entrySet() → Set&lt;Map.Entry&lt;String, Integer&gt;&gt;<br/>Усі пари Ключ=Значення"]

    HM --> K
    HM --> V
    HM --> ES
```

> [!IMPORTANT]
> **`Map` — це НЕ нащадок інтерфейсу `Collection`!**
> У Java Collections Framework є дві окремі гілки:
> 1. `Collection<E>` (`ArrayList`, `HashSet`, `LinkedList`, `Queue`) — зберігають **поодинокі елементи**.
> 2. `Map<K, V>` (`HashMap`, `LinkedHashMap`, `TreeMap`) — зберігає **пари «ключ–значення»**.
>
> Тому в `HashMap` немає методу `add(...)` — замість нього використовується **`put(key, value)`**!

#### Порівняльна таблиця: `ArrayList` vs `HashSet` vs `HashMap`

| Критерій | `ArrayList<E>` | `HashSet<E>` | `HashMap<K, V>` |
| :--- | :--- | :--- | :--- |
| **Що зберігає?** | Елементи за індексом | Унікальні елементи | Пари **Ключ $\to$ Значення** |
| **Як додавати?** | `add(element)` | `add(element)` | **`put(key, value)`** |
| **Як шукати?** | `get(index)` або `contains(e)` ($O(n)$) | `contains(e)` ⚡ $O(1)$ | **`get(key)`**, **`containsKey(key)`** ⚡ $O(1)$ |
| **Дублікати** | Дозволені | Заборонені | Ключі — **унікальні**, значення — **можуть повторюватися** |
| **Порядок** | Зберігає порядок додавання | Не гарантований | Не гарантований |
| **Типове застосування** | Списки, черги, історія | Теги, чорний список, унікальні ID | Словники, кеш, підрахунок частот, пошук за ID |

---

### 1.2. Основні методи `HashMap` (шпаргалка напам'ять)

```java
import java.util.HashMap;

HashMap<String, Integer> scores = new HashMap<>();

// 1. Додавання та оновлення пар (ключ -> значення)
scores.put("Java", 90);
scores.put("Math", 85);
scores.put("Java", 95);          // Ключ "Java" вже є -> старе значення 90 заміниться на 95!
scores.putIfAbsent("Math", 100); // НЕ перезапише, бо ключ "Math" вже існує (залишиться 85)
scores.putIfAbsent("SQL", 88);   // Додасть "SQL" -> 88, бо такого ключа ще не було

// 2. Отримання значень
Integer javaScore = scores.get("Java");            // 95
Integer missing = scores.get("Physics");           // null (ключа немає!)
int safeScore = scores.getOrDefault("Physics", 0); // 0 (безпечно, без null!)

// 3. Перевірка наявності та розмір
boolean hasJava = scores.containsKey("Java");      // true  (миттєво O(1))
boolean has100 = scores.containsValue(100);        // false (повільніше O(n))
int count = scores.size();                         // 3
boolean empty = scores.isEmpty();                  // false

// 4. Видалення
Integer removed = scores.remove("Math");           // видаляє пару і повертає старе значення (85)
```

#### Зведена таблиця методів `HashMap<K, V>`

| Метод | Що робить | Що повертає |
| :--- | :--- | :--- |
| `put(K key, V value)` | Додає нову пару або перезаписує значення для існуючого ключа | Попереднє значення `V` (або `null`, якщо ключ був новий) |
| `putIfAbsent(K key, V value)` | Додає пару **лише якщо ключа ще немає** (або значення `null`) | Поточне значення `V` (або `null`, якщо успішно вставлено) |
| `get(Object key)` | Повертає значення за ключем | Значення `V` або **`null`**, якщо ключа немає |
| `getOrDefault(Object key, V def)` | Повертає значення за ключем або значення за замовчуванням `def` | Значення `V` або `def` (ідеально для лічильників!) |
| `containsKey(Object key)` | Перевіряє, чи існує такий ключ (⚡ $O(1)$) | `boolean` |
| `containsValue(Object value)` | Перевіряє, чи є таке значення серед усіх пар ($O(n)$) | `boolean` |
| `remove(Object key)` | Видаляє пару за ключем | Видалене значення `V` (або `null`, якщо ключа не було) |
| `replace(K key, V newValue)` | Замінює значення **лише якщо ключ вже існує** | Старе значення `V` або `null` |
| `size()` / `isEmpty()` / `clear()` | Кількість пар / перевірка на порожність / повне очищення | `int` / `boolean` / `void` |

> [!TIP]
> **Золотий прийом для підрахунку частот (`getOrDefault`):**
> Замість довгого `if (map.containsKey(word)) { ... } else { ... }` у Java достатньо **одного рядка**:
> ```java
> counts.put(word, counts.getOrDefault(word, 0) + 1);
> ```
> Якщо слова ще немає — `getOrDefault` поверне `0`, додасться `1`, і запишеться `1`. Якщо вже є (наприклад, `3`) — запишеться `4`!

---

### 1.3. Як обходити `HashMap` і як безпечно видаляти записи?

Оскільки `HashMap` не реалізує `Iterable`, написати `for (String x : map)` напряму **не можна**. Натомість мапа надає **три «вигляди»** для обходу:

```java
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

HashMap<String, Double> prices = new HashMap<>();
prices.put("Кава", 65.0);
prices.put("Чай", 45.0);
prices.put("Круасан", 80.0);

// Спосіб 1: Тільки ключі — keySet()
for (String product : prices.keySet()) {
    System.out.println("Товар: " + product);
}

// Спосіб 2: Тільки значення — values()
double sum = 0;
for (Double price : prices.values()) {
    sum += price;
}

// Спосіб 3 (НАЙКРАЩИЙ!): Пари ключ + значення — entrySet()
for (Map.Entry<String, Double> entry : prices.entrySet()) {
    String name = entry.getKey();
    Double price = entry.getValue();
    System.out.println(name + " -> " + price + " грн");
}
```

#### Безпечне видалення записів під час обходу (`Iterator` по `entrySet()`)

Як і в `ArrayList` / `HashSet`, викликати `map.remove(key)` всередині циклу `for-each` **заборонено** — це спричинить **`ConcurrentModificationException`**!
Щоб видалити записи за умовою під час обходу, використовуйте **`Iterator<Map.Entry<K, V>>`**:

```java
// ❌ ПОГАНИЙ КОД — кине ConcurrentModificationException!
/*
for (String key : prices.keySet()) {
    if (prices.get(key) < 50.0) {
        prices.remove(key); // 💥 Не можна змінювати мапу під час for-each!
    }
}
*/

// ✅ ПРАВИЛЬНИЙ КОД — безпечне видалення через Iterator по entrySet()
Iterator<Map.Entry<String, Double>> it = prices.entrySet().iterator();
while (it.hasNext()) {
    Map.Entry<String, Double> entry = it.next();
    if (entry.getValue() < 50.0) {
        it.remove(); // ✅ Безпечно видаляє пару "Чай -> 45.0" з HashMap!
    }
}
```

> [!TIP]
> **Чому `entrySet()` кращий за `keySet()` + `map.get(key)`?**
> Якщо в циклі вам потрібні **і ключ, і значення**, обхід через `entrySet()` бере обидва значення одразу без повторного пошуку `map.get(key)` на кожній ітерації — код працює швидше й виглядає чистіше!

---

### 1.4. Як `HashMap` працює «під капотом» і роль `equals()` / `hashCode()`

Всередині `HashMap` зберігає масив «комірок» (бакетів — *buckets*). Коли ви викликаєте `map.put(key, value)` або `map.get(key)`:
1. Java викликає **`key.hashCode()`** і за цим числом миттєво обчислює номер комірки (індекс масиву).
2. Якщо у комірці вже є записи (колізія), Java перевіряє ключі через **`key.equals(existingKey)`**.
3. Якщо ключ знайдено — повертає або оновлює значення; якщо ні — додає нову пару.

```mermaid
flowchart LR
    Key["Ключ: 'SKU-101'"] --> Hash["1. key.hashCode()<br/>обчислює номер комірки"]
    Hash --> Bucket["2. Комірка (Bucket) #5<br/>у внутрішньому масиві"]
    Bucket --> Eq["3. key.equals(...)<br/>перевіряє точний збіг ключа"]
    Eq --> Val["4. Миттєвий доступ до Value!<br/>Середня складність O(1)"]
```

> [!WARNING]
> **Правила вибору ключів для `HashMap`:**
> 1. У 95% випадків ключами роблять **`String`** або **`Integer`** — у них `equals()` та `hashCode()` вже ідеально реалізовані, і вони **незмінні** (*immutable*).
> 2. Якщо ви використовуєте **власний клас як ключ** (`HashMap<Point2D, String>`), ви **зобов'язані** перевизначити в ньому обидва методи `equals()` та `hashCode()`, а поля ключа зробити `final`!
> 3. **Ніколи не змінюйте поле ключа**, поки він лежить у `HashMap`, інакше зміниться його `hashCode()` і `map.get(key)` більше не знайде запис!

---

### 1.5. Інші різновиди `Map` (коротко для загального розвитку)

На практиці в комерційній розробці й навчальних проєктах **у ~90% випадків використовують саме `HashMap`**, тому саме на ньому ми зосередимо всі практичні завдання. Однак корисно знати, що в Java є ще дві реалізації `Map` для специфічних ситуацій:

| Реалізація | Порядок ключів | Швидкість `get`/`put` | Коли може знадобитися? |
| :--- | :--- | :---: | :--- |
| **`HashMap`** ⭐ *(основна)* | **Довільний** (не гарантований) | ⚡ $O(1)$ | **Вибір за замовчуванням** для 90%+ задач: максимальна швидкість і простота |
| `LinkedHashMap` | Зберігає **порядок додавання** | ⚡ $O(1)$ | Коли критично вивести ключі рівно в тому порядку, як їх додавали |
| `TreeMap` | **Відсортовані ключі** (за алфавітом / зростанням) | $O(\log n)$ | Коли потрібен постійно відсортований словник або пошук діапазонів ключів |

> [!NOTE]
> У всіх завданнях цієї практичної роботи працюйте саме з **`HashMap`** — впевнене володіння ним повністю закриває майже всі реальні задачі на мапи!

---

### 1.6. Повторення ООП разом із `HashMap`

`HashMap` чудово поєднується з трьома базовими принципами ООП:
1. **Інкапсуляція та захисна копія:** внутрішня мапа завжди `private`, а геттер повертає копію `new HashMap<>(this.data)`, щоб зовнішній код не зміг зробити `obj.getData().clear()`!
2. **Композиція (`HAS-A`):** клас-контейнер зберігає `HashMap<String, Student>` (швидкий пошук студента за номером квитка) або `HashMap<String, Integer>` (залишки товарів на складі).
3. **Поліморфізм:** в один **`HashMap<String, БазовийКлас>`** можна скласти об'єкти різних підкласів під унікальними ключами (наприклад, `HashMap<String, Shape>` або `HashMap<String, Account>`) і поліморфно обробляти їх через `values()` або `entrySet()`!

---

### 1.7. Поширені помилки новачків (і як їх уникнути)

1. **💥 `NullPointerException` при авторозпаковці `int x = map.get("missing")`:**
   - *Помилка:* `map.get("missing")` повертає `null`, а при записі в примітив `int` Java намагається викликати `null.intValue()` $\implies$ падіння програми!
   - *Виправлення:* використовуйте **`map.getOrDefault("missing", 0)`** або приймайте результат в `Integer` і перевіряйте `!= null`.
2. **💥 Видалення з `HashMap` усередині `for-each`:**
   - *Помилка:* `for (String k : map.keySet()) { if (...) map.remove(k); }` $\implies$ **`ConcurrentModificationException`**.
   - *Виправлення:* видаляйте через **`Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();`** та **`it.remove();`**.
3. **🔄 Непомітний перезапис значення через `put()`:**
   - *Помилка:* очікували, що `map.put("Ivan", 90)` збереже другу оцінку поруч із першою `80`, а воно просто затерло `80`!
   - *Виправлення:* якщо не хочете перезаписувати — використовуйте `putIfAbsent(...)` або `containsKey(...)`; якщо одному ключу відповідає кілька значень — використовуйте `HashMap<String, ArrayList<Integer>>`.
4. **👻 Забуті `equals()` / `hashCode()` для власного класу-ключа:**
   - *Помилка:* поклали `map.put(new Point(1, 2), "A")`, а потім `map.get(new Point(1, 2))` повертає `null`.
   - *Виправлення:* перевизначте `equals()` та `hashCode()` у класі ключа (або використовуйте простий `String`/`Integer` як ключ).
5. **🚫 Спроба написати `HashMap<String, int>` замість `HashMap<String, Integer>`:**
   - *Помилка:* колекції та мапи Java працюють тільки з об'єктами (класами-обгортками), не з примітивами!
   - *Виправлення:* `Integer`, `Double`, `Boolean`, `Character`.
6. **🔓 Повернення прямого посилання на внутрішню мапу в геттері:**
   - *Помилка:* `public HashMap<String, Integer> getGrades() { return grades; }` дозволяє сторонньому коду зламати стан об'єкта.
   - *Виправлення:* `return new HashMap<>(grades);`.

---

### 1.8. Робота з Git та GitHub (Алгоритм здачі)

> [!IMPORTANT]
> **Дедлайн здачі практичної та домашньої роботи на GitHub:** **до початку наступної пари**.
> Усі файли мають бути закомічені, запушені на GitHub і компілюватися без помилок (`mvn clean test-compile`).

```bash
# 1. Перевірити стан файлів
git status

# 2. Додати файли Практичної роботи №12
git add src/main/java/semester1/practice12/

# 3. Зробити коміт
git commit -m "feat(practice12): complete 30 HashMap tasks and OOP practice"

# 4. Відправити на GitHub
git push origin main
```

---

## 💻 2. Практичні завдання (30 завдань)

Розміщуйте розв'язання у пакеті `semester1.practice12` (у файлі `Practice12.java` або в окремих допоміжних класах поруч). Завдання розбиті на **5 логічних блоків по 6 завдань** із поступовим зростанням складності — від базового синтаксису `HashMap` до вкладених структур і ООП.

---

### Блок 1: Основи `HashMap` — створення, читання, оновлення, видалення (Завдання 1–6)

#### Завдання 1: Перший `HashMap` — Телефонна книга
1. Створіть `HashMap<String, String> phoneBook = new HashMap<>();`.
2. Додайте 4 контакти (`"Олег"`, `"Анна"`, `"Максим"`, `"Ірина"` $\to$ номери телефонів).
3. Виведіть номер `"Анни"` через `get("Анна")`, спробуйте отримати неіснуючий контакт `"Тарас"` (перевірте, що повернулося `null`), оновіть номер `"Олега"` через `put(...)` і видаліть `"Максима"` через `remove(...)`.
4. Виведіть розмір мапи (`size()`) та її вміст.

#### Завдання 2: Безпечне читання з `getOrDefault()` та перевірки `containsKey` / `containsValue`
1. Створіть `HashMap<String, Double> currencyRates` із курсами: `"USD" -> 41.2`, `"EUR" -> 44.8`, `"GBP" -> 52.1`.
2. Напишіть метод `public static double convertToUah(HashMap<String, Double> rates, String currency, double amount)`:
   - якщо валюти немає (`!rates.containsKey(currency)`), виведіть попередження і поверніть `0.0`;
   - інакше поверніть `amount * rates.get(currency)`.
3. Окремо продемонструйте `rates.getOrDefault("PLN", 0.0)` та `rates.containsValue(44.8)`.

#### Завдання 3: `put()` проти `putIfAbsent()` і `replace()`
1. Створіть `HashMap<String, String> settings = new HashMap<>();` і додайте `"theme" -> "dark"`, `"lang" -> "uk"`.
2. Викличте `settings.putIfAbsent("theme", "light")` і `settings.putIfAbsent("fontSize", "14")` — виведіть результат кожного виклику та стан мапи.
3. Викличте `settings.replace("lang", "en")` та `settings.replace("missingKey", "123")` — переконайтеся, що `replace` оновлює лише існуючі ключі й не додає нових!

#### Завдання 4: Міні-перекладач слів (регістронезалежний пошук)
1. Створіть `HashMap<String, String> dict` на 6 англійсько-українських пар (ключі зберігайте в нижньому регістрі: `"apple" -> "яблуко"`, `"book" -> "книга"` тощо).
2. Напишіть метод `public static String translate(HashMap<String, String> dict, String word)`:
   - якщо `word == null` — повертає `"Невідомо"`;
   - нормалізує ключ `word.trim().toLowerCase()`;
   - повертає `dict.getOrDefault(normalized, "Переклад не знайдено")`.
3. Протестуйте на `"Apple"`, `"  BOOK  "`, `"unknown"`, `null`.

#### Завдання 5: Перевірка логіна та пароля (проста авторизація)
1. Створіть `HashMap<String, String> credentials` (`login -> password`) для 4 користувачів.
2. Напишіть метод `public static String login(HashMap<String, String> db, String user, String pass)`:
   - якщо `!db.containsKey(user)` $\to$ повернути `"Користувача не знайдено"`;
   - якщо `db.get(user).equals(pass)` $\to$ повернути `"Вхід успішний"`;
   - інакше $\to$ повернути `"Невірний пароль"`.
3. Протестуйте всі 3 сценарії.

#### Завдання 6: Оновлення балансу клієнтів у кав'ярні (бонусні бали)
1. Створіть `HashMap<String, Integer> bonuses` (`clientName -> points`).
2. Напишіть два методи:
   - `public static void addPoints(HashMap<String, Integer> map, String client, int points)` — додає `points` до поточного балансу через `map.put(client, map.getOrDefault(client, 0) + points)` (лише якщо `points > 0`);
   - `public static boolean spendPoints(HashMap<String, Integer> map, String client, int cost)` — списує бали, якщо у клієнта достатньо балів, і повертає `true`/`false`.
3. Протестуйте нарахування новому клієнту, повторне нарахування та спробу списати більше балів, ніж є.

---

### Блок 2: Обхід `HashMap` (`keySet`, `values`, `entrySet`) та безпечне видалення (Завдання 7–12)

#### Завдання 7: Три способи обходу `HashMap`
1. Створіть `HashMap<String, Integer> grades` із 5 предметами та оцінками (`0..100`).
2. Виведіть:
   - усі назви предметів через **`keySet()`**;
   - суму та середній бал через **`values()`**;
   - красиву таблицю `"Предмет: оцінка"` через **`entrySet()`** (`Map.Entry<String, Integer>`).

#### Завдання 8: Пошук найдорожчого та найдешевшого товару в `HashMap`
1. Створіть `HashMap<String, Double> menu` на 6 позицій (назва страви $\to$ ціна).
2. Пройдіть `menu.entrySet()` одним циклом і знайдіть:
   - назву і ціну найдорожчої страви;
   - назву і ціну найдешевшої страви;
   - середню ціну по меню.

#### Завдання 9: Масове оновлення цін (підвищення на відсоток)
1. Створіть `HashMap<String, Double> prices` із 5 товарами.
2. Напишіть метод `public static void applyPercentChange(HashMap<String, Double> prices, double percent)`, який обходить `prices.entrySet()` і змінює значення кожного товару на `oldPrice * (1 + percent / 100.0)` (використовуючи `entry.setValue(...)`!).
3. Підвищте всі ціни на `+10%`, а потім знизьте на `-5%` і виведіть результат.

#### Завдання 10: Демонстрація `ConcurrentModificationException` та правильне видалення через `Iterator`
1. Створіть `HashMap<String, Integer> stock` із 6 товарами (серед них 2 товари мають залишок `0`).
2. У блоці `try { ... } catch (ConcurrentModificationException e)` покажіть, що `stock.remove(k)` усередині `for (String k : stock.keySet())` кидає виняток.
3. Напишіть правильне очищення через **`Iterator<Map.Entry<String, Integer>> it = stock.entrySet().iterator();`**, яке видаляє всі позиції із залишком `<= 0` через `it.remove()`.

#### Завдання 11: Фільтрація студентів за прохідним балом (повернення нової мапи)
1. Створіть `HashMap<String, Integer> results` (прізвище $\to$ бал за іспит, 7 студентів).
2. Напишіть метод `public static HashMap<String, Integer> filterPassed(HashMap<String, Integer> all, int minScore)`, який повертає **новий** `HashMap` лише з тими студентами, у кого бал `>= minScore` (не змінюючи вихідну мапу `all`!).
3. Виведіть розмір вихідної мапи та список тих, хто склав іспит (`minScore = 60`).

#### Завдання 12: Пошук усіх ключів за заданим значенням
1. Дано `HashMap<String, String> countryByCity`: `"Київ" -> "Україна"`, `"Львів" -> "Україна"`, `"Варшава" -> "Польща"`, `"Краків" -> "Польща"`, `"Берлін" -> "Німеччина"`.
2. Напишіть метод `public static ArrayList<String> findCitiesByCountry(HashMap<String, String> map, String targetCountry)`, який проходить `entrySet()` і збирає в `ArrayList<String>` усі міста вказаної країни.
3. Виведіть усі міста для `"Україна"` та `"Польща"`.

---

### Блок 3: Класичні патерни `HashMap` — частоти, аналітика, об'єднання (Завдання 13–18)

#### Завдання 13: Підрахунок частоти слів у реченні (*Word Frequency*)
1. Дано рядок: `"Java це мова і Java це інструмент і Java це круто"`.
2. Переведіть рядок у нижній регістр, розбийте `split(" ")` та порахуйте, скільки разів зустрічається кожне слово у `HashMap<String, Integer>`.
3. Знайдіть слово, яке зустрічається найчастіше, і виведіть усю таблицю частот.

#### Завдання 14: Підрахунок частоти літер у слові та перевірка анаграм
1. Напишіть метод `public static HashMap<Character, Integer> countChars(String text)`, який ігнорує пробіли, переводить текст у нижній регістр і рахує кількість кожної літери (`char` $\to$ `Character`).
2. Напишіть метод `public static boolean areAnagrams(String a, String b)`, який просто порівнює `countChars(a).equals(countChars(b))`!
3. Перевірте на парах `("listen", "silent")`, `("Java", "avaj")`, `("hello", "world")`.

#### Завдання 15: Система голосування за старосту групи
1. Дано `ArrayList<String> ballots` із 12 голосами (імена кандидатів повторюються).
2. Підрахуйте голоси у `HashMap<String, Integer> tally`.
3. Виведіть для кожного кандидата кількість голосів і його відсоток від усіх голосів, а також оголосіть переможця.

#### Завдання 16: Підсумування продажів за категоріями товарів
1. Дано два паралельні масиви:
   - `String[] categories = {"Їжа", "Техніка", "Їжа", "Одяг", "Техніка", "Їжа"};`
   - `double[] amounts = {250.0, 12000.0, 180.5, 1500.0, 4500.0, 320.0};`
2. За один прохід зберіть у `HashMap<String, Double> totalByCategory` загальну суму витрат по кожній категорії (через `getOrDefault(cat, 0.0) + amount`).
3. Визначте категорію з найбільшими витратами.

#### Завдання 17: Об'єднання двох складів (`mergeMaps`)
1. Дано два `HashMap<String, Integer>`: `warehouseA` та `warehouseB` (назва товару $\to$ кількість; частина товарів є на обох складах).
2. Напишіть метод `public static HashMap<String, Integer> mergeStocks(HashMap<String, Integer> a, HashMap<String, Integer> b)`, який створює нову мапу, де для спільних товарів кількості **сумуються**, а вихідні мапи `a` і `b` не змінюються!
3. Перевірте результат у консолі.

#### Завдання 18: Перевірка наявності товарів для замовлення (кошик vs склад)
1. Дано `HashMap<String, Integer> warehouse` (товар $\to$ залишок на складі) і `HashMap<String, Integer> order` (товар $\to$ скільки хоче купити клієнт).
2. Напишіть метод `public static boolean canFulfillOrder(HashMap<String, Integer> warehouse, HashMap<String, Integer> order)`:
   - перевіряє для кожної пари в `order.entrySet()`, чи є достатньо товару на складі (`warehouse.getOrDefault(item, 0) >= needed`).
3. Якщо замовлення можна виконати — спишіть товари зі складу та виведіть залишки; інакше виведіть, яких саме товарів не вистачає!

---

### Блок 4: `HashMap` + ООП — Об'єкти, Ключі, Інкапсуляція, Композиція, Поліморфізм (Завдання 19–24)

#### Завдання 19: Довідник студентів за номером квитка (`HashMap<String, Student>`)
1. Створіть клас `Student` (`private String id`, `private String fullName`, `private double gpa`).
2. Створіть `HashMap<String, Student> registry`, де ключ — це `student.getId()`, а значення — сам об'єкт `Student`.
3. Додайте 4 студентів, знайдіть студента за ID `"ST-102"`, оновіть його `gpa`, і через `Iterator` видаліть усіх студентів із `gpa < 60.0`.

#### Завдання 20: Власний клас як ключ у `HashMap` (`Point2D` з `equals()` і `hashCode()`)
1. Створіть незмінний клас `Point2D` (`private final int x`, `private final int y`) з перевизначеними `equals()`, `hashCode()` (`Objects.hash(x, y)`) та `toString()`.
2. Створіть `HashMap<Point2D, String> mapCells` (координати клітинки на карті $\to$ тип місцевості: `"Ліс"`, `"Річка"`, `"Місто"`).
3. Покладіть 4 клітинки і перевірте, що `mapCells.get(new Point2D(2, 3))` коректно знаходить `"Місто"`.
4. Поясніть у коментарі, чому поля `x` і `y` оголошено як `final`.

#### Завдання 21: Інкапсуляція та захисна копія `HashMap` (`ConfigManager`)
1. Створіть клас `ConfigManager` із приватним полем `private HashMap<String, String> params = new HashMap<>();`.
2. Додайте методи:
   - `setParam(String key, String value)` (ігнорує `null` або порожні ключі);
   - `getParam(String key, String defaultValue)` (через `getOrDefault`);
   - `getAllParamsCopy()` — повертає **`new HashMap<>(params)`**.
3. У `main` отримайте копію `HashMap<String, String> copy = cfg.getAllParamsCopy();`, викличте `copy.clear();` і доведіть, що всередині `cfg` налаштування не зникли!

#### Завдання 22: Композиція — Інтернет-магазин (`StoreCatalog` + `Product`)
1. Створіть клас `Product` (`private String sku`, `private String name`, `private double price`).
2. Створіть клас `StoreCatalog`, який містить `private HashMap<String, Product> productsBySku = new HashMap<>();`.
3. Реалізуйте методи:
   - `addProduct(Product p)` (повертає `false`, якщо товар із таким `sku` вже є — перевірка через `containsKey`);
   - `findBySku(String sku)`;
   - `removeExpensive(double maxPrice)` — видаляє товари дорожчі за `maxPrice` через `Iterator<Map.Entry<String, Product>>`;
   - `getAveragePrice()`.

#### Завдання 23: Поліморфізм — Реєстр геометричних фігур (`HashMap<String, Shape>`)
1. Створіть `abstract class Shape` (`private String id`, абстрактний метод `double getArea()`).
2. Реалізуйте підкласи `Circle` (`radius`) та `Rectangle` (`width`, `height`).
3. Помістіть 4 фігури в `HashMap<String, Shape> canvas` (ключ — `id` фігури).
4. Знайдіть фігуру за ключем `"C-1"`, поліморфно обчисліть сумарну площу всіх фігур через `canvas.values()`, та видаліть фігури з площею `< 15.0` через `Iterator`.

#### Завдання 24: Поліморфізм — Обробники команд (`HashMap<String, Command>`)
1. Створіть інтерфейс `Command` з одним методом `void execute()`.
2. Реалізуйте 3 класи: `HelpCommand`, `StatusCommand`, `VersionCommand`, які виводять різні повідомлення.
3. Зареєструйте їх у `HashMap<String, Command> commands`: `"/help" -> new HelpCommand()`, `"/status" -> new StatusCommand()`, `"/version" -> new VersionCommand()`.
4. Пройдіть масив команд `String[] input = {"/help", "/status", "/unknown", "/version"}` і для кожної викликайте `cmd.execute()` без жодного `if-else` / `switch` (лише `commands.get(name)` + перевірка `!= null`)!

---

### Блок 5: Вкладені колекції (`Map` + `ArrayList`/`HashSet`) та прикладні задачі (Завдання 25–30)

#### Завдання 25: Групування студентів за номером групи (`HashMap<String, ArrayList<String>>`)
1. Напишіть метод `public static void addStudentToGroup(HashMap<String, ArrayList<String>> groups, String groupName, String studentName)`:
   - якщо групи ще немає в `groups` (`!groups.containsKey(groupName)`), створює новий `new ArrayList<>()` і кладе в мапу;
   - додає `studentName` у список цієї групи.
2. Додайте 6 студентів у 3 групи (`"КН-11"`, `"КН-12"`, `"ІПЗ-11"`).
3. Виведіть кожну групу, її список студентів та кількість студентів у ній.

#### Завдання 26: Теги статей та унікальні учасники подій (`HashMap<String, HashSet<String>>`)
1. Створіть `HashMap<String, HashSet<String>> eventVisitors` (назва події $\to$ множина унікальних імен відвідувачів).
2. Напишіть метод `registerVisitor(HashMap<String, HashSet<String>> map, String event, String visitor)`, який гарантує, що один і той самий гість не буде порахований двічі на одну подію.
3. Зареєструйте гостей (з навмисними дублікатами) на `"Java Meetup"` і `"Hackathon"` та знайдіть спільних відвідувачів обох подій (перетин двох `HashSet` із мапи!).

#### Завдання 27: Математичний аналіз — Словник довжин векторів (`HashMap<String, Vector2D>`)
1. Створіть клас `Vector2D` (`private double x`, `private double y`, метод `double length()` = $\sqrt{x^2 + y^2}$).
2. Помістіть 5 іменованих векторів (`"v1"`, `"v2"`, ..., `"v5"`) у `HashMap<String, Vector2D>`.
3. Знайдіть вектор із максимальною довжиною та створіть другу мапу `HashMap<String, Double> lengths`, де кожному імені вектора відповідає його обчислена довжина.

#### Завдання 28: Аналітика банківських транзакцій по клієнтах
1. Створіть клас `Transaction` (`private String client`, `private double amount` — додатна для поповнення, від'ємна для списання).
2. Дано `ArrayList<Transaction>` із 8 операцій від 3 клієнтів.
3. За один прохід побудуйте `HashMap<String, Double> finalBalances` (клієнт $\to$ підсумковий баланс) і `HashMap<String, Integer> txCounts` (клієнт $\to$ кількість операцій).
4. Виведіть звіт по кожному клієнту та визначте клієнта з найбільшим балансом.

#### Завдання 29: Ігровий інвентар та рецепти крафту (`HashMap<String, Integer>`)
1. Створіть `HashMap<String, Integer> inventory`: `"Wood" -> 5`, `"Iron" -> 3`, `"Coal" -> 2`.
2. Створіть `HashMap<String, Integer> swordRecipe`: `"Iron" -> 2`, `"Wood" -> 1`.
3. Напишіть метод `public static boolean craftItem(HashMap<String, Integer> inv, HashMap<String, Integer> recipe)`:
   - перевіряє, чи вистачає всіх інгредієнтів у `inv`;
   - якщо так — віднімає потрібну кількість кожного інгредієнта, через `Iterator` прибирає ключі з кількістю `0`, і повертає `true`;
   - інакше не змінює інвентар і повертає `false`.
4. Протестуйте крафт 2 мечів підряд (перший має вдатися, на другий не вистачить `"Iron"`).

#### Завдання 30: Фінальний підсумок практики та Push у GitHub
1. Створіть у `Practice12.java` метод `runFinalSummary()`, який в одному короткому сценарії об'єднує всі навички теми:
   - створення `HashMap<String, Product>` (індексація об'єктів за ключем) та `HashMap<String, Integer>` (частотний лічильник через `getOrDefault`);
   - обхід мапи через `entrySet()` і безпечне видалення через `Iterator<Map.Entry<...>>`;
   - інкапсуляцію із захисною копією `new HashMap<>(...)` та короткий приклад поліморфізму у `HashMap`.
2. Перевірте компіляцію всього проєкту:
   ```bash
   mvn clean test-compile
   ```
3. Зафіксуйте всі файли в Git та відправте на GitHub **до початку наступної пари**:
   ```bash
   git status
   git add src/main/java/semester1/practice12/
   git commit -m "feat(practice12): complete 30 HashMap and OOP tasks"
   git push origin main
   ```

---

## 📋 3. Чек-лист самоперевірки студента перед здачею

- [ ] Проєкт успішно компілюється без жодної помилки (`mvn clean test-compile`).
- [ ] Для підрахунків та безпечного читання використовується `getOrDefault(...)` (програма не падає з `NullPointerException`).
- [ ] Видалення записів із `HashMap` під час обходу виконується **тільки через `Iterator<Map.Entry<K, V>>` та `it.remove()`**, а не через `map.remove(...)` у `for-each`.
- [ ] Якщо власний клас використовується як ключ у `HashMap`, у ньому перевизначені `equals()` та `hashCode()`, а поля ключа не змінюються.
- [ ] Усі поля-мапи в ООП-класах є `private`, а геттери повертають захисну копію (`new HashMap<>(...)`).
- [ ] Код закомічений і запушений у GitHub (`git push origin main`) **до початку наступної пари**.

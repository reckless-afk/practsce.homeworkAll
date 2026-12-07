# Домашнє завдання до Практичної роботи №13
## Тема: Колекція `HashMap` та комплексне застосування ООП

---

## 📌 Загальна інформація та правила виконання

### 🎯 Мета завдання
Закріпити на компактних прикладних задачах поєднання **`HashMap<K, V>`** з основними принципами **ООП**:
- **Базова робота з `HashMap`:** індексація об'єктів за ключем (`HashMap<String, Product>`, `HashMap<String, Account>`), підрахунок і накопичення через `getOrDefault(...)`, обхід через `entrySet()` / `values()`.
- **Безпечне видалення записів:** очищення `HashMap` за умовою через **`Iterator<Map.Entry<K, V>>`** та `it.remove()` без `ConcurrentModificationException`.
- **ООП без зайвої громіздкості:** інкапсуляція (`private` поля, валідація, захисне копіювання `new HashMap<>(...)`), композиція (`HAS-A`) та поліморфізм (`abstract class` + 2 компактні підкласи в одному `HashMap`).

---

### ⏰ Дедлайн та обов'язкова здача через GitHub-репозиторій

> [!IMPORTANT]
> - **Спосіб здачі:** Робота здається **виключно через ваш GitHub-репозиторій** (`git add`, `git commit`, `git push`).
> - **Кінцевий термін (Дедлайн):** **до початку наступної пари**.
> - Переконайтеся, що всі файли обраних завдань закомічені, запушені на GitHub та компілюються без помилок (`mvn clean test-compile`).

#### Покроковий алгоритм відправки ДЗ на GitHub:
1. Реалізуйте обрані завдання у пакеті `semester1.practice13.homework` (або `semester1.practice13`).
2. Запустіть метод `main` кожного виконаного завдання і звірте виведення у консолі з очікуваним результатом.
3. Відкрийте термінал в IntelliJ IDEA (`Alt + F12` / `Option + F12`) та виконайте:
   ```bash
   git status
   git add src/main/java/semester1/practice13/
   git commit -m "feat(hw12): implement HashMap and OOP homework"
   git push origin main
   ```
4. Перевірте у браузері на GitHub, що ваші файли з'явилися у репозиторії **до початку наступної пари**.

---

### ⚖️ Правила оцінювання та вибору завдань

1. **Максимальна оцінка за домашню роботу — 5 балів.**
2. **Обов'язковий мінімум:** виконати **хоча б 1 завдання** на власний вибір та завантажити його на GitHub до початку наступної пари.
3. **Гнучке сумування балів:**
   - Кожне завдання має фіксовану вартість (від 2 до 5 балів).
   - Бали за кілька виконаних завдань **сумуються** (підсумкова оцінка в журнал обмежена **5 балами**; додаткові завдання слугують «подушкою безпеки»).
4. **Варіанти стратегій виконання:**
   - 🥉 **Базовий рівень (2–3 бали):** тільки **Завдання 1** (2 бали) або тільки **Завдання 2** (3 бали).
   - 🥈 **Рівень «Добре» (4 бали):** тільки **Завдання 3** (4 бали).
   - 🥇 **Рівень «Відмінно» (5 балів):**
     - *Шлях 1:* **Завдання 4** (5 балів, Банківські рахунки) **АБО** творче **Завдання 5** (5 балів, Інвентар та Крафт).
     - *Шлях 2 (Комбінація легших):* **Завдання 1 + Завдання 2** ($2 + 3 = 5$ балів).
     - *Шлях 3 (Із запасом):* **Завдання 1 + Завдання 3** ($2 + 4 = 6 \to 5$ балів).

---

### 📂 Організація класів та пакетів

- **Пакет:** розміщуйте класи у `semester1.practice12.homework` (або `semester1.practice12`).
- **Окремий клас запуску:** створіть `.java` файл із назвою з таблиці нижче та методом `main`. Допоміжні класи можна тримати в тому ж файлі (без `public`) або поруч у пакеті.

**Закріплені назви класів для завдань:**
| Завдання | Вартість | Назва класу | Напрямок | Короткий зміст |
|:---:|:---:|:---|:---|:---|
| **Завдання 1** | **2 бали** | `Task1StudentGradeBook` | 🎓 Освіта / Базове ООП | Клас `StudentGradeBook` з `HashMap<String, Integer>`, `getOrDefault`, захисна копія, очищення через `Iterator` |
| **Завдання 2** | **3 бали** | `Task2WarehouseInventory` | 📦 Склад / Композиція | `Product` + `Warehouse`: `HashMap<String, Product>` + `HashMap<String, Integer>`, поповнення, продаж, очищення нулів |
| **Завдання 3** | **4 бали** | `Task3GeometryRegistry` | 📐 Геометрія / Поліморфізм | `Shape` (`Circle`, `Rectangle`) у `HashMap<String, Shape>`, групування площ за типом і підрахунок за кольором |
| **Завдання 4** | **5 балів** | `Task4BankAccountHub` | 💳 Фінанси / Поліморфізм | `Account` (`StandardAccount`, `SavingsAccount`) у `Bank` (`HashMap`), перекази, лічильник операцій, баланс по власниках |
| **Завдання 5** | **5 балів** | `Task5MinecraftCraftingHub` | 🎮 **Творче (Minecraft / RPG)** | Поліморфні `GameItem`, `Recipe` (`HashMap` інгредієнтів), `PlayerInventory` з крафтом, очищенням слотів і вагою по категоріях |

---

## 🧠 5 компактних домашніх завдань на вибір (4 технічні + 1 творче)

---

### Рівень 1: Базовий (2 бали) — Інкапсуляція та `HashMap<String, Integer>`
#### 📝 Завдання 1: Електронний журнал студента (`StudentGradeBook`)

- **Клас для виконання:** `Task1StudentGradeBook` (файл `Task1StudentGradeBook.java`)
- **Пакет:** `semester1.practice12.homework` (або `semester1.practice12`)
- **Бали:** **2 бали**
- **Ключові теми:** інкапсуляція, `HashMap<String, Integer>`, `getOrDefault`, захисна копія `new HashMap<>(...)`, обхід `entrySet()`, безпечне видалення через `Iterator<Map.Entry<String, Integer>>`.

**Контекст:** Потрібно створити компактний клас `StudentGradeBook`, який зберігає оцінки одного студента у вигляді пари `Назва предмету -> Бал (0..100)`, уміє знаходити найкращий предмет, рахувати середній бал і видаляти нескладені предмети (`< 60`) через ітератор.

```mermaid
classDiagram
    class StudentGradeBook {
        -String studentName
        -HashMap~String, Integer~ grades
        +StudentGradeBook(String studentName)
        +setGrade(String subject, int score) boolean
        +getGrade(String subject) int
        +getAverageGrade() double
        +getBestSubject() String
        +removeFailingSubjects(int minPassScore) int
        +getGradesCopy() HashMap~String, Integer~
    }
    class Task1StudentGradeBook {
        +main(String[] args)$ void
    }
    Task1StudentGradeBook ..> StudentGradeBook : використовує
```

**Що необхідно зробити:**
1. **Створіть клас `StudentGradeBook`:**
   - Приватні поля: `private String studentName;` та `private HashMap<String, Integer> grades = new HashMap<>();`.
   - `boolean setGrade(String subject, int score)`: якщо `subject` не порожній і `0 <= score <= 100`, зберігає пару в `grades` і повертає `true`; інакше повертає `false`.
   - `int getGrade(String subject)`: повертає `grades.getOrDefault(subject, 0)`.
   - `double getAverageGrade()`: рахує середній бал по `grades.values()` (якщо мапа порожня — повертає `0.0`).
   - `String getBestSubject()`: через `entrySet()` знаходить предмет із найвищим балом (або `"Немає"`, якщо порожньо).
   - `int removeFailingSubjects(int minPassScore)`: через **`Iterator<Map.Entry<String, Integer>>`** видаляє всі предмети з балом `< minPassScore` і повертає кількість видалених.
   - `HashMap<String, Integer> getGradesCopy()`: повертає **захисну копію** `new HashMap<>(grades)`.
2. **У `main` протестуйте сценарій:**
   - Студент: `"Олександр Коваленко"`.
   - Додайте оцінки: `"Java" -> 95`, `"Алгоритми" -> 82`, `"Вища математика" -> 54`, `"Бази даних" -> 89`, `"Фізика" -> 48`.
   - Спробуйте записати некоректну оцінку `"Java" -> 120` (має відхилитися!).
   - Виведіть середній бал, найкращий предмет та `getGrade("Англійська")` (має бути `0`).
   - Викличте `removeFailingSubjects(60)`, виведіть кількість видалених і новий середній бал.
   - Отримайте `copy = book.getGradesCopy()`, викличте `copy.clear()` і переконайтеся, що в `book` залишилось `3` предмети.

**Очікуваний результат у консолі:**
```text
================ 🎓 ЕЛЕКТРОННИЙ ЖУРНАЛ СТУДЕНТА ================
Студент: Олександр Коваленко
  ⚠️ Відхилено некоректну оцінку: Java -> 120

--- Стан до відсіву (5 предметів) ---
  • Середній бал:      73.60
  • Найкращий предмет: Java (95)
  • Оцінка з "Англійська" (getOrDefault): 0

--- Очищення нескладених предметів (< 60) через Iterator ---
  🗑️ Видалено предметів: 2 (Вища математика, Фізика)
  • Залишилось предметів: 3
  • Новий середній бал:   88.67

--- Перевірка захисної копії ---
  Розмір copy після clear(): 0 | Розмір у журналі: 3 ✅
================================================================
```

---

### Рівень 2: Середній (3 бали) — Композиція та дві `HashMap`
#### 📝 Завдання 2: Склад товарів (`Product` + `Warehouse`)

- **Клас для виконання:** `Task2WarehouseInventory` (файл `Task2WarehouseInventory.java`)
- **Пакет:** `semester1.practice12.homework` (або `semester1.practice12`)
- **Бали:** **3 бали**
- **Ключові теми:** композиція (`HAS-A`), інкапсуляція, `HashMap<String, Product>` + `HashMap<String, Integer>`, `getOrDefault`, захисна копія, `Iterator<Map.Entry<...>>`.

**Контекст:** Склад інтернет-магазину веде облік товарів за унікальним артикулом (`sku`). Усередині класу `Warehouse` працюють дві компактні мапи: `catalog` (`sku -> Product`) для миттєвого доступу до назви й ціни товару, та `stock` (`sku -> кількість`) для обліку залишків.

```mermaid
classDiagram
    class Product {
        -String sku
        -String name
        -double price
        +Product(String sku, String name, double price)
        +getSku() String
        +getName() String
        +getPrice() double
    }
    class Warehouse {
        -HashMap~String, Product~ catalog
        -HashMap~String, Integer~ stock
        +addProduct(Product p, int initialQty) boolean
        +restock(String sku, int amount) boolean
        +sell(String sku, int qty) boolean
        +removeOutOfStock() int
        +getTotalInventoryValue() double
        +getStockCopy() HashMap~String, Integer~
    }
    Warehouse o-- Product : catalog (HashMap)
```

**Що необхідно зробити:**
1. **Створіть клас `Product`:** приватні поля `sku`, `name`, `price` (перевірка `price > 0`), конструктор, геттери й `toString()`.
2. **Створіть клас `Warehouse`:**
   - Приватні поля: `HashMap<String, Product> catalog` та `HashMap<String, Integer> stock`.
   - `boolean addProduct(Product p, int initialQty)`: додає товар, якщо `p != null`, `initialQty >= 0` і такого `sku` ще немає в `catalog`.
   - `boolean restock(String sku, int amount)`: якщо `catalog.containsKey(sku)` і `amount > 0`, збільшує кількість у `stock` через `stock.getOrDefault(sku, 0) + amount`.
   - `boolean sell(String sku, int qty)`: якщо `qty > 0` і `stock.getOrDefault(sku, 0) >= qty`, зменшує залишок і повертає `true`; інакше повертає `false`.
   - `int removeOutOfStock()`: через **`Iterator<Map.Entry<String, Integer>>`** по `stock.entrySet()` видаляє всі товари із залишком `== 0` (і прибирає цей `sku` з `catalog`!), повертає кількість видалених позицій.
   - `double getTotalInventoryValue()`: сума `catalog.get(sku).getPrice() * qty` по всіх парах `stock.entrySet()`.
   - `HashMap<String, Integer> getStockCopy()`: повертає `new HashMap<>(stock)`.
3. **У `main` проведіть демонстрацію:**
   - Додайте 4 товари:
     - `SKU-1` ("Ноутбук Lenovo", `28000.0`, к-сть `3`);
     - `SKU-2` ("Мишка Logitech", `1200.0`, к-сть `5`);
     - `SKU-3` ("Клавіатура Keychron", `3500.0`, к-сть `2`);
     - `SKU-4` ("Кабель USB-C", `250.0`, к-сть `4`).
   - Виконайте: `restock("SKU-2", 3)`, `sell("SKU-1", 1)`, `sell("SKU-3", 2)`, `sell("SKU-4", 10)` (має відхилитися!), `sell("SKU-4", 4)`.
   - Викличте `removeOutOfStock()` і виведіть фінальну вартість складу.

**Очікуваний результат у консолі:**
```text
================ 📦 СКЛАД ТОВАРІВ (WAREHOUSE) ================
Початкова вартість складу (4 позиції): 98000.00 грн

--- Операції руху товарів ---
  ➕ Поповнення SKU-2 (+3 шт.) -> залишок: 8
  ✅ Продаж SKU-1 (-1 шт.)     -> залишок: 2
  ✅ Продаж SKU-3 (-2 шт.)     -> залишок: 0
  ⚠️ Відхилено продаж SKU-4 (10 шт.) — на складі лише 4 шт.!
  ✅ Продаж SKU-4 (-4 шт.)     -> залишок: 0

--- Очищення нульових залишків через Iterator ---
  🗑️ Видалено позицій із залишком 0: 2 (SKU-3, SKU-4)
  • Активних позицій залишилось: 2
  • SKU-1 (Ноутбук Lenovo): 2 шт. x 28000.00 = 56000.00 грн
  • SKU-2 (Мишка Logitech): 8 шт. x 1200.00  = 9600.00 грн
  💰 Підсумкова вартість складу: 65600.00 грн
==============================================================
```

---

### Рівень 3: Поглиблений (4 бали) — Поліморфізм + Аналітика в `HashMap`
#### 📝 Завдання 3: Реєстр геометричних фігур (`ShapeRegistry`)

- **Клас для виконання:** `Task3GeometryRegistry` (файл `Task3GeometryRegistry.java`)
- **Пакет:** `semester1.practice12.homework` (або `semester1.practice12`)
- **Бали:** **4 бали**
- **Ключові теми:** поліморфізм (`abstract class Shape` + `Circle`, `Rectangle`), композиція, `HashMap<String, Shape>`, групування площ і кількостей у нові `HashMap`, видалення через `Iterator`.

**Контекст:** У графічному редакторі фігури зберігаються у `ShapeRegistry` у мапі `HashMap<String, Shape>` за їхнім унікальним `id`. Редактор уміє миттєво знаходити фігуру за `id`, видаляти надто малі фігури та будувати зведені звіти (сумарна площа по кожному типу фігур і кількість фігур кожного кольору).

```mermaid
classDiagram
    class Shape {
        <<abstract>>
        -String id
        -String color
        +Shape(String id, String color)
        +getId() String
        +getColor() String
        +getType()* String
        +getArea()* double
    }
    class Circle {
        -double radius
        +getType() String
        +getArea() double
    }
    class Rectangle {
        -double width
        -double height
        +getType() String
        +getArea() double
    }
    class ShapeRegistry {
        -HashMap~String, Shape~ shapesById
        +addShape(Shape s) boolean
        +findById(String id) Shape
        +removeSmallShapes(double minArea) int
        +getTotalArea() double
        +getAreaByType() HashMap~String, Double~
        +countByColor() HashMap~String, Integer~
        +getShapesCopy() HashMap~String, Shape~
    }
    Shape <|-- Circle
    Shape <|-- Rectangle
    ShapeRegistry o-- Shape : shapesById (HashMap)
```

**Що необхідно зробити:**
1. **Створіть `abstract class Shape`** (приватні `id`, `color`; абстрактні `getType()` і `getArea()`) та **2 компактні підкласи**:
   - `Circle` (`radius > 0`): `getType()` $\to$ `"Коло"`, `getArea()` $\to \pi r^2$;
   - `Rectangle` (`width > 0`, `height > 0`): `getType()` $\to$ `"Прямокутник"`, `getArea()` $\to w \cdot h$.
2. **Створіть клас `ShapeRegistry`:**
   - `private HashMap<String, Shape> shapesById = new HashMap<>();`.
   - `boolean addShape(Shape s)`: додає, лише якщо `s != null` і ключа `s.getId()` ще немає.
   - `Shape findById(String id)`: повертає `shapesById.get(id)`.
   - `int removeSmallShapes(double minArea)`: через **`Iterator<Map.Entry<String, Shape>>`** видаляє всі фігури з `getArea() < minArea` і повертає кількість видалених.
   - `double getTotalArea()`: сумарна площа всіх фігур через `shapesById.values()`.
   - `HashMap<String, Double> getAreaByType()`: групує та підсумовує площі за `shape.getType()` через `getOrDefault(..., 0.0) + area`.
   - `HashMap<String, Integer> countByColor()`: рахує кількість фігур кожного кольору через `getOrDefault(..., 0) + 1`.
   - `HashMap<String, Shape> getShapesCopy()`: захисна копія `new HashMap<>(shapesById)`.
3. **У `main` додайте 5 фігур (+ 1 дублікат ID):**
   - `C-1`: `Circle("C-1", "Синій", 3.0)` (площа `28.27`)
   - `C-2`: `Circle("C-2", "Червоний", 1.5)` (площа `7.07`)
   - `R-1`: `Rectangle("R-1", "Синій", 5.0, 4.0)` (площа `20.00`)
   - `R-2`: `Rectangle("R-2", "Зелений", 2.0, 3.0)` (площа `6.00`)
   - `R-3`: `Rectangle("R-3", "Червоний", 6.0, 3.0)` (площа `18.00`)
   - Дублікат: `Circle("C-1", "Жовтий", 10.0)` (має бути відхилений!).
   - Викличте `removeSmallShapes(10.0)` і виведіть оновлену статистику (`getAreaByType()`, `countByColor()`).

**Очікуваний результат у консолі:**
```text
================ 📐 РЕЄСТР ГЕОМЕТРИЧНИХ ФІГУР ================
  ⚠️ Відхилено дублікат ID: C-1 вже існує в реєстрі!
  До очищення: 5 фігур | Загальна площа: 79.34
  Пошук за ID "R-1": Прямокутник [Синій, площа = 20.00]

--- Очищення малих фігур (площа < 10.0) через Iterator ---
  🗑️ Видалено фігур: 2 (C-2, R-2)
  Залишилось фігур: 3 | Загальна площа: 66.27

--- Зведена аналітика (HashMap) ---
  Площа за типом:   {Коло=28.27, Прямокутник=38.00}
  Кількість кольорів: {Синій=2, Червоний=1}
==============================================================
```

---

### Рівень 4: Високий (5 балів) — Поліморфна фінансова система з `HashMap`
#### 📝 Завдання 4: Міні-система банківських рахунків (`Bank`)

- **Клас для виконання:** `Task4BankAccountHub` (файл `Task4BankAccountHub.java`)
- **Пакет:** `semester1.practice12.homework` (або `semester1.practice12`)
- **Бали:** **5 балів**
- **Ключові теми:** поліморфізм (`abstract class Account` + `StandardAccount`, `SavingsAccount`), композиція, `HashMap<String, Account>` + `HashMap<String, Integer>` (лічильник операцій), агрегація балансу по власниках (`HashMap<String, Double>`), `Iterator`.

**Контекст:** Компактне ядро банку зберігає рахунки у `HashMap<String, Account>` за номером IBAN і веде лічильник успішних операцій по кожному рахунку. Різні типи рахунків мають власні правила зняття коштів (поліморфізм!), а банк уміє робити перекази, закривати порожні рахунки й підсумовувати капітал кожного клієнта (у клієнта може бути кілька рахунків!).

```mermaid
classDiagram
    class Account {
        <<abstract>>
        -String iban
        -String owner
        #double balance
        +Account(String iban, String owner, double initialBalance)
        +deposit(double amount) boolean
        +withdraw(double amount)* boolean
        +getAccountType()* String
    }
    class StandardAccount {
        +withdraw(double amount) boolean
        +getAccountType() String
    }
    class SavingsAccount {
        +withdraw(double amount) boolean
        +getAccountType() String
    }
    class Bank {
        -HashMap~String, Account~ accounts
        -HashMap~String, Integer~ txCountByIban
        +openAccount(Account acc) boolean
        +transfer(String fromIban, String toIban, double amount) boolean
        +closeZeroBalanceAccounts() int
        +getBalanceByOwner() HashMap~String, Double~
        +getTxCountsCopy() HashMap~String, Integer~
    }
    Account <|-- StandardAccount
    Account <|-- SavingsAccount
    Bank o-- Account : accounts (HashMap)
```

**Що необхідно зробити:**
1. **Створіть `abstract class Account`** (`iban`, `owner`, `protected double balance`, `deposit(double amount)`, абстрактні `withdraw(double amount)` та `getAccountType()`).
2. **Створіть 2 підкласи:**
   - **`StandardAccount`:** при знятті береться комісія **1%** (`total = amount * 1.01`). Якщо `amount > 0 && balance >= total` — списує `total` і повертає `true`, інакше `false`.
   - **`SavingsAccount`:** комісія **0%**, але після зняття на рахунку має залишитися щонайменше **`1000.0` грн** (`balance - amount >= 1000.0`).
3. **Створіть клас `Bank`:**
   - Приватні поля: `HashMap<String, Account> accounts` та `HashMap<String, Integer> txCountByIban`.
   - `boolean openAccount(Account acc)`: додає рахунок, якщо такого `iban` ще немає; записує `txCountByIban.put(iban, 0)`.
   - `boolean transfer(String fromIban, String toIban, double amount)`:
     - перевіряє, що обидва рахунки існують і `fromIban` не дорівнює `toIban`;
     - викликає `from.withdraw(amount)` — якщо `true`, зараховує `to.deposit(amount)` і збільшує лічильник `txCountByIban` на `+1` для обох рахунків через `getOrDefault(..., 0) + 1`.
   - `int closeZeroBalanceAccounts()`: через **`Iterator<Map.Entry<String, Account>>`** видаляє рахунки з `balance == 0.0` (і видаляє їх із `txCountByIban`), повертає кількість закритих.
   - `HashMap<String, Double> getBalanceByOwner()`: обходить `accounts.values()` і сумує баланси всіх рахунків кожного власника через `getOrDefault(owner, 0.0) + balance`.
   - `HashMap<String, Integer> getTxCountsCopy()`: захисна копія `new HashMap<>(txCountByIban)`.
4. **У `main` проведіть тестовий сценарій:**
   - Відкрийте 4 рахунки:
     - `UA-01`: `StandardAccount("UA-01", "Ірина", 5050.0)`
     - `UA-02`: `SavingsAccount("UA-02", "Ірина", 3000.0)`
     - `UA-03`: `StandardAccount("UA-03", "Богдан", 2000.0)`
     - `UA-04`: `StandardAccount("UA-04", "Олег", 0.0)`
   - Виконайте 3 перекази:
     1. `transfer("UA-01", "UA-03", 1000.0)` (успіх! з `UA-01` спишеться `1010.00` грн);
     2. `transfer("UA-02", "UA-03", 2500.0)` (відмова! порушення залишку `>= 1000.0`);
     3. `transfer("UA-02", "UA-01", 1500.0)` (успіх! 0% комісії).
   - Викличте `closeZeroBalanceAccounts()` і виведіть `getBalanceByOwner()` та `getTxCountsCopy()`.

**Очікуваний результат у консолі:**
```text
================ 💳 БАНКІВСЬКА СИСТЕМА (HASHMAP + ООП) ================
--- Виконання переказів ---
  ✅ Переказ UA-01 -> UA-03 на 1000.00 грн виконано (з комісією 1%: списано 1010.00)
  ❌ Відхилено переказ UA-02 -> UA-03 на 2500.00 грн (порушення мін. залишку 1000.00)
  ✅ Переказ UA-02 -> UA-01 на 1500.00 грн виконано (Savings: комісія 0%)

--- Закриття порожніх рахунків через Iterator ---
  🗑️ Закрито рахунків із балансом 0.00: 1 (UA-04)

--- Активні рахунки та лічильники операцій ---
  • UA-01 [Standard | Ірина]:  5540.00 грн | Операцій: 2
  • UA-02 [Savings  | Ірина]:  1500.00 грн | Операцій: 1
  • UA-03 [Standard | Богдан]: 3000.00 грн | Операцій: 1

--- Сумарний капітал по власниках (HashMap) ---
  • Ірина:  7040.00 грн
  • Богдан: 3000.00 грн
  💰 Загальний фонд банку: 10040.00 грн
========================================================================
```

---

### Рівень 5: Творчий (5 балів) 🎮 — Ігровий симулятор на `HashMap` + ООП
#### 📝 Завдання 5: Minecraft / RPG — Інвентар та Крафт-стіл (`PlayerInventory`)

- **Клас для виконання:** `Task5MinecraftCraftingHub` (файл `Task5MinecraftCraftingHub.java`)
- **Пакет:** `semester1.practice12.homework` (або `semester1.practice12`)
- **Бали:** **5 балів**
- **Ключові теми:** поліморфізм (`GameItem` $\to$ `ResourceItem`, `CraftedItem`), композиція (`Recipe` + `PlayerInventory`), робота з кількома `HashMap`, крафт за рецептом, `Iterator`, групування ваги по категоріях.

> [!TIP]
> **Повна творча свобода сетингу!**
> Ви можете залишити всесвіт **Minecraft** або замінити його на будь-яку улюблену гру чи аніме (**Відьмак 3** — трави та алхімічні еліксири, **S.T.A.L.K.E.R. 2** — деталі та апгрейди, **Dota 2** — базові предмети й збірка артефактів, **Terraria** / **Genshin Impact**), зберігши структуру класів, `HashMap`, `Iterator` і принципи ООП!

**Контекст:** В інвентарі гравця зберігаються ресурси (`Деревина`, `Залізний злиток`, `Вугілля`) та скрафчене спорядження (`Залізний меч`, `Смолоскип`). Кожен рецепт (`Recipe`) описується через **`HashMap<String, Integer>`** (`ID ресурсу -> потрібна кількість`). Перед крафтом система перевіряє наявність усіх інгредієнтів, списує їх, додає готовий предмет у рюкзак, очищає порожні слоти через `Iterator` і рахує вагу інвентаря по категоріях.

```mermaid
classDiagram
    class GameItem {
        <<abstract>>
        -String id
        -String name
        -double unitWeight
        +getId() String
        +getName() String
        +getUnitWeight() double
        +getCategory()* String
    }
    class ResourceItem {
        +getCategory() String
    }
    class CraftedItem {
        -int power
        +getPower() int
        +getCategory() String
    }
    class Recipe {
        -String recipeId
        -CraftedItem result
        -HashMap~String, Integer~ ingredients
        +getResult() CraftedItem
        +getIngredientsCopy() HashMap~String, Integer~
    }
    class PlayerInventory {
        -HashMap~String, GameItem~ catalog
        -HashMap~String, Integer~ quantities
        -HashMap~String, Recipe~ recipes
        +addItem(GameItem item, int count) void
        +registerRecipe(Recipe recipe) void
        +canCraft(String recipeId) boolean
        +craft(String recipeId) boolean
        +cleanEmptySlots() int
        +getWeightByCategory() HashMap~String, Double~
    }
    GameItem <|-- ResourceItem
    GameItem <|-- CraftedItem
    Recipe --> CraftedItem : створює
    PlayerInventory o-- GameItem : catalog
    PlayerInventory o-- Recipe : recipes
```

**Що необхідно зробити:**
1. **Створіть `abstract class GameItem`** (`id`, `name`, `unitWeight > 0`, абстрактний `getCategory()`) і **2 компактні підкласи**:
   - `ResourceItem` $\to$ `getCategory()` повертає `"Ресурс"`;
   - `CraftedItem` (додаткове поле `int power`) $\to$ `getCategory()` повертає `"Спорядження"`.
2. **Створіть клас `Recipe`:** `recipeId`, `CraftedItem result`, `HashMap<String, Integer> ingredients` (з методом `addIngredient(String itemId, int qty)` та захисною копією `getIngredientsCopy()`).
3. **Створіть клас `PlayerInventory`:**
   - `addItem(GameItem item, int count)`: додає предмет у `catalog` і збільшує кількість у `quantities` через `getOrDefault`.
   - `registerRecipe(Recipe recipe)`: зберігає рецепт у `recipes`.
   - `boolean canCraft(String recipeId)`: перевіряє кожну пару `entrySet()` рецепта, чи `quantities.getOrDefault(id, 0) >= needed`.
   - `boolean craft(String recipeId)`: якщо `canCraft`, віднімає всі інгредієнти з `quantities`, додає `1` одиницю `recipe.getResult()` через `addItem(...)` і повертає `true`; інакше не змінює інвентар і повертає `false`.
   - `int cleanEmptySlots()`: через **`Iterator<Map.Entry<String, Integer>>`** видаляє з `quantities` усі ключі з кількістю `<= 0` і повертає кількість очищених слотів.
   - `HashMap<String, Double> getWeightByCategory()`: обходить `quantities.entrySet()`, бере предмет із `catalog`, викликає поліморфний `item.getCategory()` і накопичує вагу `item.getUnitWeight() * qty` у новій `HashMap<String, Double>`.
4. **У `main` запустіть сценарій:**
   - Стартові ресурси: `WOOD` ("Деревина", `0.5` кг) $\times 4$, `IRON` ("Залізний злиток", `1.2` кг) $\times 3$, `COAL` ("Вугілля", `0.3` кг) $\times 2$.
   - Рецепти:
     - `R-SWORD` $\to$ `CraftedItem("SWORD", "Залізний меч", 2.0, 45)`: `IRON: 2, WOOD: 1`;
     - `R-TORCH` $\to$ `CraftedItem("TORCH", "Смолоскип", 0.4, 10)`: `COAL: 2, WOOD: 1`.
   - Спроби крафту по черзі: `craft("R-SWORD")` $\to$ `craft("R-SWORD")` (не вистачить заліза!) $\to$ `craft("R-TORCH")`.
   - Викличте `cleanEmptySlots()` і виведіть вагу інвентаря по категоріях.

**Очікуваний результат у консолі:**
```text
================ ⛏️ MINECRAFT: ІНВЕНТАР ТА КРАФТ-СТІЛ ⛏️ ================
--- 1. Крафт предметів ---
  ✅ Скрафчено: Залізний меч [Сила: 45] (витрачено IRON x2, WOOD x1)
  ❌ Неможливо скрафтити R-SWORD: не вистачає ресурсів (IRON залишилось 1, потрібно 2)
  ✅ Скрафчено: Смолоскип [Сила: 10] (витрачено COAL x2, WOOD x1)

--- 2. Очищення порожніх слотів через Iterator ---
  🗑️ Очищено порожніх слотів: 1 (COAL -> 0)

--- 3. Стан інвентаря ---
  • [Ресурс]      Деревина:        2 шт. (1.00 кг)
  • [Ресурс]      Залізний злиток: 1 шт. (1.20 кг)
  • [Спорядження] Залізний меч:    1 шт. (2.00 кг)
  • [Спорядження] Смолоскип:       1 шт. (0.40 кг)

--- 4. Вага за категоріями (HashMap) ---
  • Ресурс:      2.20 кг
  • Спорядження: 2.40 кг
  🎒 Загальна вага рюкзака: 4.60 кг
========================================================================
```

---

## 📊 Інструкція для викладача: Методика оцінювання

### 1. Зведена таблиця балів та компетенцій

| Завдання | Клас для перевірки | Макс. бал | Напрям | Які компетенції теми №12 перевіряються |
|:---|:---|:---:|:---|:---|
| **Завдання 1** | `Task1StudentGradeBook` | **2** | 🎓 Базове ООП | Інкапсуляція, `HashMap<String, Integer>`, `getOrDefault`, захисна копія, `Iterator` по `entrySet()` |
| **Завдання 2** | `Task2WarehouseInventory` | **3** | 📦 Склад | Композиція (`Product` + `Warehouse`), дві узгоджені `HashMap`, `Iterator.remove()`, розрахунок вартості |
| **Завдання 3** | `Task3GeometryRegistry` | **4** | 📐 Геометрія | Поліморфізм (`Shape`), `HashMap<String, Shape>`, групування площ і кольорів у `HashMap`, `Iterator` |
| **Завдання 4** | `Task4BankAccountHub` | **5** | 💳 Фінанси | Поліморфізм (`Account`), `HashMap` рахунків + лічильник операцій, перекази, агрегація по власниках |
| **Завдання 5** | `Task5MinecraftCraftingHub` | **5** | 🎮 **Творче (RPG)** | Поліморфізм (`GameItem`), `Recipe` з `HashMap` інгредієнтів, крафт, `Iterator`, вага за категоріями |

---

### 2. Формула підсумкової оцінки та приклади розрахунку

$$\text{Підсумкова оцінка} = \min\left(5,\; \sum \text{Бали за виконані завдання} - \text{Штрафи}\right)$$

- **Приклад А:** Студент виконав **Завдання 4** (5 балів) або **Завдання 5** (5 балів) чисто $\implies \mathbf{5.0\text{ балів}}$.
- **Приклад Б:** Студент виконав **Завдання 1** (2 бали) + **Завдання 2** (3 бали) $= \mathbf{5.0\text{ балів}}$.
- **Приклад В:** Студент виконав **Завдання 1** (2 бали) + **Завдання 3** (4 бали), але забув захисну копію (штраф $-0.5$) $\implies \min(5, 2 + 4 - 0.5) = \mathbf{5.0\text{ балів}}$.

---

### 3. Експрес-алгоритм перевірки GitHub-репозиторію (1–2 хвилини)

1. **Крок 1. GitHub та компіляція:** перевірте дедлайн коміту та запустіть `mvn clean test-compile`.
2. **Крок 2. `HashMap` та `getOrDefault`:** переконайтеся, що пошук/накопичення зроблені через `HashMap` (`getOrDefault`, `containsKey`, `entrySet()`), без NPE на відсутніх ключах.
3. **Крок 3. Безпечне видалення:** перевірте, що очищення мапи виконується через **`Iterator<Map.Entry<K, V>>`** та **`it.remove()`**, а не `map.remove(...)` у `for-each`.
4. **Крок 4. ООП та запуск `main`:** перевірте `private` поля, захисні копії `new HashMap<>(...)`, поліморфізм і звірте числа в консолі з контрольними тестами.

---

### 4. Чек-поінти по кожному завданню

#### 🔍 Завдання 1 (`Task1StudentGradeBook`):
- [ ] Поля `private`; `setGrade` валідує `0..100`; `getGrade` використовує `getOrDefault`.
- [ ] `removeFailingSubjects` видаляє через `Iterator<Map.Entry<String, Integer>>` і `it.remove()`.
- [ ] `getGradesCopy()` повертає `new HashMap<>(grades)` (тест `copy.clear()` проходить).

#### 🔍 Завдання 2 (`Task2WarehouseInventory`):
- [ ] `Warehouse` зберігає `catalog` (`HashMap<String, Product>`) та `stock` (`HashMap<String, Integer>`).
- [ ] `sell()` перевіряє достатність залишку; `removeOutOfStock()` видаляє нулі через `Iterator` із обох мап.
- [ ] `getStockCopy()` повертає захисну копію; підсумкова вартість порахована правильно.

#### 🔍 Завдання 3 (`Task3GeometryRegistry`):
- [ ] `Shape` — `abstract class`, `Circle` і `Rectangle` коректно обчислюють площі.
- [ ] `addShape` відхиляє дублікат `id`; `removeSmallShapes` працює через `Iterator`.
- [ ] `getAreaByType()` і `countByColor()` будують зведені `HashMap` через `getOrDefault`.

#### 🔍 Завдання 4 (`Task4BankAccountHub`):
- [ ] `StandardAccount` списує комісію 1%, `SavingsAccount` контролює незнижуваний залишок `1000.0` грн.
- [ ] `transfer` оновлює `txCountByIban` лише при успішному переказі; `closeZeroBalanceAccounts` використовує `Iterator`.
- [ ] `getBalanceByOwner()` коректно сумує баланси кількох рахунків одного власника.

#### 🔍 Завдання 5 (`Task5MinecraftCraftingHub`):
- [ ] Поліморфні `ResourceItem` і `CraftedItem`; `Recipe` повертає захисну копію `ingredients`.
- [ ] `canCraft` і `craft` перевіряють усі інгредієнти до списання (при нестачі інвентар не псується!).
- [ ] `cleanEmptySlots()` видаляє нульові слоти через `Iterator`; `getWeightByCategory()` сумує вагу поліморфно.

---

### 5. Штрафна шкала (Penalty Guide)

| Порушення | Штраф | Причина застосування |
|:---|:---:|:---|
| **Код не компілюється або не завантажений на GitHub до початку пари** | **0 за роботу** | Базова вимога здачі ДЗ |
| **Видалення з `HashMap` без `Iterator.remove()` або `ConcurrentModificationException`** | **-1.5** | Порушення безпечної роботи з мапою під час обходу |
| **Падіння з `NullPointerException` при відсутньому ключі** | **-1.0** | Некоректна робота з `get()` замість `getOrDefault()` / перевірки |
| **Відсутня захисна копія `new HashMap<>(...)` або `public` поля** | **-0.5** | Порушення базової інкапсуляції |
| **Замість поліморфізму використано `if/else` за типом об'єкта (Завдання 3–5)** | **-1.0** | Порушення принципу поліморфізму ООП |
| **Залито службові теки `target/` або `.idea/` у GitHub** | **-0.5** | Порушення гігієни Git-репозиторію |

---

### 6. Контрольні тестові випадки (Test Cases) для швидкої перевірки

1. **Завдання 1 (`Task1StudentGradeBook`):**
   - До очищення (5 предметів): середній = **`73.60`**, найкращий = **`Java (95)`**, `getGrade("Англійська")` = **`0`**.
   - Після `removeFailingSubjects(60)`: видалено **`2`**, залишилось **`3`**, новий середній = **`88.67`**.
2. **Завдання 2 (`Task2WarehouseInventory`):**
   - Початкова вартість = **`98000.00 грн`**; `sell("SKU-4", 10)` відхилено.
   - `removeOutOfStock()` видаляє **`2`** позиції (`SKU-3`, `SKU-4`); залишок = `SKU-1 (2)`, `SKU-2 (8)`; фінальна вартість = **`65600.00 грн`**.
3. **Завдання 3 (`Task3GeometryRegistry`):**
   - До очищення (5 фігур): площа = **`79.34`**.
   - Після `removeSmallShapes(10.0)`: видалено **`2`** (`C-2`, `R-2`), залишилось **`3`**, площа = **`66.27`**.
   - `getAreaByType()`: `Коло=28.27`, `Прямокутник=38.00`; `countByColor()`: `Синій=2`, `Червоний=1`.
4. **Завдання 4 (`Task4BankAccountHub`):**
   - Переказ 1 успішний (`UA-01` списано `1010.00`), переказ 2 відхилений, переказ 3 успішний (`UA-02` списано `1500.00`).
   - Закрито **`1`** порожній рахунок (`UA-04`); операцій: `UA-01=2, UA-02=1, UA-03=1`.
   - Баланс по власниках: **`Ірина = 7040.00 грн`**, **`Богдан = 3000.00 грн`**, разом = **`10040.00 грн`**.
5. **Завдання 5 (`Task5MinecraftCraftingHub`):**
   - 1-й крафт меча — ✅, 2-й крафт меча — ❌, крафт смолоскипа — ✅; очищено порожніх слотів: **`1`** (`COAL`).
   - Вага: **`Ресурс = 2.20 кг`**, **`Спорядження = 2.40 кг`**, разом = **`4.60 кг`**.

---

### 7. Шаблони швидкого зворотного зв'язку (Feedback Snippets)

- 🌟 **Відмінно (5/5):** *«Чудова, чиста й компактна робота! Впевнено використано `HashMap` (`getOrDefault`, `entrySet()`, безпечне видалення через `Iterator`), коректно реалізовано інкапсуляцію із захисними копіями та поліморфізм. Оцінка: 5/5!»*
- 👍 **Добре (з незначними зауваженнями):** *«Основну бізнес-логіку та роботу з `HashMap` реалізовано правильно. Зверніть увагу: повертайте захисну копію `new HashMap<>(...)` у геттерах і використовуйте `getOrDefault(...)` для безпечного читання.»*
- ⚠️ **Потребує доопрацювання:** *«Є критичне зауваження: видалення елементів із `HashMap` під час обходу виконується без `Iterator.remove()` (або код падає з NPE на відсутньому ключі). Виправте ці моменти та оновіть коміт у GitHub.»*

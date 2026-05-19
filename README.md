# SI_2026_lab2_237016

**Студент:** Горан Николов  
**Број на индекс:** 237016  
**Предмет:** Софтверско инженерство 2026  

---

## Control Flow Graphs (CFG)

### 1. searchBookByTitle

```mermaid
flowchart TD
    N1["N1: result = new ArrayList()"] --> N2
    N2{"N2: for — has next book?"} -->|"Yes"| N3
    N2 -->|"No"| N5
    N3{"N3: book.getTitle().equalsIgnoreCase(title)\n&& !book.isBorrowed()?"} -->|"True"| N4
    N3 -->|"False"| N2
    N4["N4: result.add(book)"] --> N2
    N5{"N5: result.isEmpty()?"} -->|"True"| N6
    N5 -->|"False"| N7
    N6["N6: return null"]
    N7["N7: return result"]
```

| Јазол | Опис |
|-------|------|
| N1 | Иницијализација на листа `result` |
| N2 | Услов на јамката (for-each) |
| N3 | Услов: наслов се совпаѓа И книгата не е изнајмена |
| N4 | Додавање на книга во `result` |
| N5 | Проверка дали `result` е празна |
| N6 | Враќање на `null` |
| N7 | Враќање на `result` |

---

### 2. borrowBook

```mermaid
flowchart TD
    N1["N1: Start (title, author)"] --> N2
    N2{"N2: title.isEmpty()\n|| author.isEmpty()?"} -->|"True"| N3
    N2 -->|"False"| N4
    N3["N3: throw IllegalArgumentException"]
    N4{"N4: for — has next book?"} -->|"Yes"| N5
    N4 -->|"No"| N7
    N5{"N5: title matches AND author matches\nAND !isBorrowed()?"} -->|"True"| N6
    N5 -->|"False"| N4
    N6["N6: book.setBorrowed(true) / return"]
    N7["N7: End (implicit return)"]
```

| Јазол | Опис |
|-------|------|
| N1 | Влезни параметри `title`, `author` |
| N2 | Проверка за празни параметри |
| N3 | Фрла `IllegalArgumentException` |
| N4 | Услов на јамката (for-each) |
| N5 | Наслов, автор се совпаѓаат И книгата не е изнајмена |
| N6 | Постави `borrowed = true`, врати се |
| N7 | Крај — книгата не е пронајдена |

---

## Цикломатска комплексност

### searchBookByTitle

**Граф:** 6 јазли (N1–N5 + EXIT), 8 рабови

| Раб | Извор → Цел |
|-----|------------|
| e1  | N1 → N2 |
| e2  | N2 → N3 (has next) |
| e3  | N2 → N5 (no next) |
| e4  | N3 → N4 (condition true) |
| e5  | N3 → N2 (condition false) |
| e6  | N4 → N2 (loop back) |
| e7  | N5 → EXIT (isEmpty true) |
| e8  | N5 → EXIT (isEmpty false) |

**Формула:** V(G) = E − N + 2P = **8 − 6 + 2·1 = 4**

**Алтернативна формула (предикати + 1):**
- Предикат 1: јамка `for` (N2)
- Предикат 2: `if (title matches && !borrowed)` (N3)
- Предикат 3: `if (result.isEmpty())` (N5)
- V(G) = 3 + 1 = **4**

> Цикломатската комплексност е **4**, односно постојат 4 линеарно независни патишта низ функцијата.

---

### borrowBook

**Граф:** 5 јазли (N1–N2, N4, N5 + EXIT), 7 рабови

| Раб | Извор → Цел |
|-----|------------|
| e1  | N1 → N2 |
| e2  | N2 → EXIT (isEmpty true – throw) |
| e3  | N2 → N4 (isEmpty false) |
| e4  | N4 → N5 (has next) |
| e5  | N4 → EXIT (no next) |
| e6  | N5 → EXIT (condition true – setBorrowed, return) |
| e7  | N5 → N4 (condition false – loop back) |

**Формула:** V(G) = E − N + 2P = **7 − 5 + 2·1 = 4**

**Алтернативна формула (предикати + 1):**
- Предикат 1: `if (title.isEmpty() || author.isEmpty())` (N2)
- Предикат 2: јамка `for` (N4)
- Предикат 3: `if (title matches && author matches && !borrowed)` (N5)
- V(G) = 3 + 1 = **4**

> Цикломатската комплексност е **4**, односно постојат 4 линеарно независни патишта.

---

## Тест случаи

### Барање 5 — Every Statement за `searchBookByTitle`

Минималниот број на тест случаи за покривање на сите изрази е **2**.

| # | Тест случај | Влез | Очекуван резултат | Покриени линии |
|---|-------------|------|-------------------|----------------|
| 1 | Книга постои, не е изнајмена | library = [("Clean Code", не изнајмена)] | Не-null листа со 1 елемент | N1, N2(true), N3(true), N4, N2(false), N5(false), N7 |
| 2 | Книга постои, но е изнајмена | library = [("Clean Code", изнајмена)] | `null` | N1, N2(true), N3(false), N2(false), N5(true), N6 |

**Покриеност:** Тест 1 ги покрива сите изрази освен `return null`. Тест 2 го покрива `return null`. Заедно — 100% statement coverage.

---

### Барање 7 — Every Branch за `borrowBook`

Минималниот број на тест случаи за покривање на сите гранки е **3**.

| # | Тест случај | Влез | Очекуван резултат | Покриени гранки |
|---|-------------|------|-------------------|-----------------|
| 1 | Празен наслов | `borrowBook("", "Robert C. Martin")` | `IllegalArgumentException` | N2 → true (throw) |
| 2 | Книга не постои во библиотеката | `borrowBook("Effective Java", "Joshua Bloch")` на библиотека само со "Clean Code" | Без исклучок, ниедна книга не е изнајмена | N2 → false, N4 → true (loop), N5 → false, N4 → false (exit) |
| 3 | Книга постои и не е изнајмена | `borrowBook("Clean Code", "Robert C. Martin")` | `book.isBorrowed() == true` | N2 → false, N4 → true, N5 → true (setBorrowed) |

---

### Барање 9 — Multiple Condition критериум

#### 9a. `searchBookByTitle` — услов: `book.getTitle().equalsIgnoreCase(title) && !book.isBorrowed()`

Нека: **A** = `title matches`, **B** = `!isBorrowed()`  
Минимален број тест случаи: **4** (2² комбинации)

| # | A | B | A && B | Влез | Очекувано |
|---|---|---|--------|------|-----------|
| 1 | T | T | T | "Clean Code", не изнајмена | не-null листа |
| 2 | T | F | F | "Clean Code", изнajмена | `null` |
| 3 | F | T | F | "Effective Java", не изнajмена, барање за "Clean Code" | `null` |
| 4 | F | F | F | "Effective Java", изнajмена, барање за "Clean Code" | `null` |

#### 9b. `borrowBook` — услов: `title.isEmpty() || author.isEmpty()`

Нека: **A** = `title.isEmpty()`, **B** = `author.isEmpty()`  
Минимален број тест случаи: **4** (2² комбинации)

| # | A | B | A \|\| B | Влез | Очекувано |
|---|---|---|----------|------|-----------|
| 1 | T | T | T | `("", "")` | `IllegalArgumentException` |
| 2 | T | F | T | `("", "Robert C. Martin")` | `IllegalArgumentException` |
| 3 | F | T | T | `("Clean Code", "")` | `IllegalArgumentException` |
| 4 | F | F | F | `("Clean Code", "Robert C. Martin")` | Нема исклучок, книгата е изнajмена |

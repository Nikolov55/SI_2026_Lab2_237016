# SI_2026_lab2_237016

**Студент:** Горан Николов  
**Број на индекс:** 237016  
**Предмет:** Софтверско инженерство 2026  

---

## Control Flow Graphs (CFG)

### 1. searchBookByTitle

```mermaid
flowchart TD
    N1{"N1: title.isEmpty()?"} -->|"TRUE"| N2["N2: throw IllegalArgumentException"]
    N1 -->|"FALSE"| N3["N3: results = new ArrayList()"]
    N3 --> N4{"N4: for — has next book?"}
    N4 -->|"YES"| N5{"N5: title.equalsIgnoreCase(title)\n&& !book.isBorrowed()?"}
    N4 -->|"NO"| N7{"N7: results.isEmpty()?"}
    N5 -->|"TRUE"| N6["N6: results.add(book)"]
    N5 -->|"FALSE"| N4
    N6 --> N4
    N7 -->|"TRUE"| N8["N8: return null"]
    N7 -->|"FALSE"| N9["N9: return results"]
```

| Јазол | Опис |
|-------|------|
| N1 | Проверка дали насловот е празен |
| N2 | Фрла `IllegalArgumentException("Invalid title")` |
| N3 | Иницијализација на листата `results` |
| N4 | Услов на for-each јамката |
| N5 | Наслов се совпаѓа И книгата не е изнajмена |
| N6 | Додавање книга во `results` |
| N7 | Проверка дали `results` е празна |
| N8 | Враќање `null` |
| N9 | Враќање `results` |

---

### 2. borrowBook

```mermaid
flowchart TD
    N1{"N1: title.isEmpty()\n|| author.isEmpty()?"} -->|"TRUE"| N2["N2: throw IllegalArgumentException"]
    N1 -->|"FALSE"| N3{"N3: for — has next book?"}
    N3 -->|"YES"| N4{"N4: title matches\n&& author matches?"}
    N3 -->|"NO"| N8["N8: throw RuntimeException\n(Book not found)"]
    N4 -->|"FALSE"| N3
    N4 -->|"TRUE"| N5{"N5: !book.isBorrowed()?"}
    N5 -->|"TRUE"| N6["N6: setBorrowed(true)\nprint / return"]
    N5 -->|"FALSE"| N7["N7: throw RuntimeException\n(already borrowed)"]
```

| Јазол | Опис |
|-------|------|
| N1 | Проверка за празни параметри |
| N2 | Фрла `IllegalArgumentException("Invalid search query")` |
| N3 | Услов на for-each јамката |
| N4 | Наслов И автор се совпаѓаат |
| N5 | Книгата не е веќе изнajмена |
| N6 | `setBorrowed(true)`, принт, `return` |
| N7 | Фрла `RuntimeException("Book is already borrowed.")` |
| N8 | Фрла `RuntimeException("Book not found")` |

---

## Цикломатска комплексност

### searchBookByTitle — V(G) = 5

**Јазли (со единствен EXIT):** N1, N3, N4, N5, N6, N7, EXIT = **7 јазли**  
**Рабови:**

| Раб | Извор → Цел | Опис |
|-----|-------------|------|
| e1 | N1 → EXIT | isEmpty = TRUE (throw) |
| e2 | N1 → N3 | isEmpty = FALSE |
| e3 | N3 → N4 | |
| e4 | N4 → N5 | has next = TRUE |
| e5 | N4 → N7 | has next = FALSE |
| e6 | N5 → N6 | condition = TRUE |
| e7 | N5 → N4 | condition = FALSE |
| e8 | N6 → N4 | loop back |
| e9 | N7 → EXIT | isEmpty = TRUE |
| e10 | N7 → EXIT | isEmpty = FALSE |

**E = 10, N = 7, P = 1**  
**V(G) = E − N + 2P = 10 − 7 + 2 = 5**

**Алтернативно (предикати + 1):**
- P1: `if (title.isEmpty())`
- P2: for јамка
- P3: `if (title.equalsIgnoreCase(title) && !book.isBorrowed())`
- P4: `if (results.isEmpty())`

**V(G) = 4 + 1 = 5** ✓

> Постојат **5 линеарно независни патишта** низ функцијата.

---

### borrowBook — V(G) = 5

**Јазли (со единствен EXIT):** N1, N3, N4, N5, EXIT = **5 јазли**  
**Рабови:**

| Раб | Извор → Цел | Опис |
|-----|-------------|------|
| e1 | N1 → EXIT | isEmpty = TRUE (throw IAE) |
| e2 | N1 → N3 | isEmpty = FALSE |
| e3 | N3 → N4 | has next = TRUE |
| e4 | N3 → EXIT | has next = FALSE (throw "not found") |
| e5 | N4 → N5 | title && author match = TRUE |
| e6 | N4 → N3 | title && author match = FALSE |
| e7 | N5 → EXIT | !borrowed = TRUE (setBorrowed, return) |
| e8 | N5 → EXIT | !borrowed = FALSE (throw "already borrowed") |

**E = 8, N = 5, P = 1**  
**V(G) = E − N + 2P = 8 − 5 + 2 = 5**

**Алтернативно (предикати + 1):**
- P1: `if (title.isEmpty() || author.isEmpty())`
- P2: for јамка
- P3: `if (title.equalsIgnoreCase() && author.equalsIgnoreCase())`
- P4: `if (!book.isBorrowed())`

**V(G) = 4 + 1 = 5** ✓

> Постојат **5 линеарно независни патишта** низ функцијата.

---

## Тест случаи

### Барање 5 — Every Statement за `searchBookByTitle`

**Минималниот број на тест случаи: 3**

| # | Назив | Влез | Очекуван резултат | Покриени изрази |
|---|-------|------|-------------------|-----------------|
| 1 | Празен наслов | `searchBookByTitle("")` | `IllegalArgumentException` | N1(TRUE), N2 — throw |
| 2 | Книга постои, не е изнajмена | library=[Clean Code, не позajмена], `searchBookByTitle("Clean Code")` | Lista со 1 книга | N1(FALSE), N3, N4(YES), N5(TRUE), N6, N4(NO), N7(FALSE), N9 |
| 3 | Книга постои, но е изнajмена | library=[Clean Code, позajмена], `searchBookByTitle("Clean Code")` | `null` | N4(YES), N5(FALSE), N4(NO), N7(TRUE), N8 |

**Образложение:** Тест 1 е единствениот начин да се покрие `throw IllegalArgumentException` (N2). Тест 2 е единствениот начин да се покрие `results.add(book)` (N6) и `return results` (N9). Тест 3 е единствениот начин да се покрие `return null` (N8).

---

### Барање 7 — Every Branch за `borrowBook`

**Минималниот број на тест случаи: 4**

| # | Назив | Влез | Очекуван резултат | Покриени гранки |
|---|-------|------|-------------------|-----------------|
| 1 | Празен наслов | `borrowBook("", "Robert C. Martin")` | `IllegalArgumentException` | N1 → TRUE |
| 2 | Книга не е пронajдена | library=[Effective Java], `borrowBook("Clean Code", "Robert")` | `RuntimeException("Book not found")` | N1→FALSE, N3→YES, N4→FALSE, N3→NO |
| 3 | Книга постои, не е позajмена | library=[Clean Code, не позajмена], `borrowBook("Clean Code", "Robert C. Martin")` | `isBorrowed() == true` | N1→FALSE, N3→YES, N4→TRUE, N5→TRUE |
| 4 | Книга веќе позajмена | library=[Clean Code, веќе позajмена], `borrowBook("Clean Code", "Robert C. Martin")` | `RuntimeException("already borrowed")` | N1→FALSE, N3→YES, N4→TRUE, N5→FALSE |

---

### Барање 9 — Multiple Condition критериум

#### 9а — `searchBookByTitle`: `book.getTitle().equalsIgnoreCase(title) && !book.isBorrowed()`

**A** = наслов се совпаѓа | **B** = книгата не е изнajмена | **Минимален број тест случаи: 4**

| # | A | B | A && B | Влез | Очекувано |
|---|---|---|--------|------|-----------|
| 1 | T | T | **T** | "Clean Code", не позajмена → барање "Clean Code" | Не-null листа со 1 елемент |
| 2 | T | F | **F** | "Clean Code", позajмена → барање "Clean Code" | `null` |
| 3 | F | T | **F** | "Effective Java", не позajмена → барање "Clean Code" | `null` |
| 4 | F | F | **F** | "Effective Java", позajмена → барање "Clean Code" | `null` |

#### 9б — `borrowBook`: `title.isEmpty() \|\| author.isEmpty()`

**A** = `title.isEmpty()` | **B** = `author.isEmpty()` | **Минимален број тест случаи: 4**

| # | A | B | A \|\| B | Влез | Очекувано |
|---|---|---|----------|------|-----------|
| 1 | T | T | **T** | `("", "")` | `IllegalArgumentException` |
| 2 | T | F | **T** | `("", "Robert C. Martin")` | `IllegalArgumentException` |
| 3 | F | T | **T** | `("Clean Code", "")` | `IllegalArgumentException` |
| 4 | F | F | **F** | `("Clean Code", "Robert C. Martin")` | Книгата е успешно позajмена |

<p align="center">
  <img src="banner.svg" alt="The Hamburger Stand banner" width="100%">
</p>

<h1 align="center">The Hamburger Stand</h1>
<p align="center"><b>Decorator</b> + <b>Factory</b> design patterns in Java</p>

<p align="center">
  <img alt="language" src="https://img.shields.io/badge/language-Java-orange">
  <img alt="patterns" src="https://img.shields.io/badge/patterns-Decorator%20%7C%20Factory-c1440e">
  <img alt="status" src="https://img.shields.io/badge/status-complete-brightgreen">
</p>

---

## 🇮🇱 עברית

### על הפרויקט

מערכת הזמנת המבורגרים קטנה אך היא דוגמה נקייה במיוחד לתבנית **Decorator**:
לקוח בוחר המבורגר בסיס, ואז יכול "לעטוף" אותו בכל כמות תוספות שירצה, בכל
סדר שירצה — מבלי שהמחלקות של ההמבורגרים הבסיסיים ידעו בכלל שהתוספות קיימות.

### תבניות העיצוב

- **Factory** — שתי מפעלים נפרדים: `HamburgerFactory` בונה המבורגר בסיס
  לפי קוד דו-אותיות (`cl`, `sp`, `la`, `hm`), ו-`ToppingFactory` עוטף
  המבורגר קיים בתוספת לפי קוד (`ch`, `or`, `sa`, `fe`). כך קוד הלקוח (ה-
  `Main`) אף פעם לא קורא ל-`new` ישירות על אף אחת ממחלקות ההמבורגר/תוספת.
- **Decorator** — `HamburgerDecorator` המופשטת עוטפת `Hamburger` קיים
  ומיישמת את אותו הממשק בדיוק, כך שאפשר לעטוף עוד תוספת מעל תוספת קודמת ללא
  הגבלה — כל תוספת "לא יודעת" מה מתחתיה, היא רק מוסיפה את הטקסט שלה לתוצאה
  של מי שעטפה.

### מה סופק ע"י הקורס ומה מימשתי בעצמי

| קובץ | מקור |
|---|---|
| `Hamburger.java` | סופק ע"י הקורס (הממשק) |
| `ClassicHamburger`, `SpicyHamburger`, `LambHamburger`, `HomemadeHamburger` | סופקו ע"י הקורס במלואם |
| `HamburgerDecorator.java` וכל התוספות (`Chips`, `OnionRings`, `Salad`, `FriedEgg`) | מימשתי בעצמי (התבנית Decorator) |
| `HamburgerFactory.java` | שלד שסופק + הושלם על ידי |
| `ToppingFactory.java` | מימשתי בעצמי במלואו |
| `Main.java` | שלד שסופק + הושלם על ידי (התפריט האינטראקטיבי) |

### איך מריצים

```bash
javac -d out src/*.java
java -cp out Main
```

### דוגמת הרצה

```
Choose from the following hamburgers:
cl: classic
sp: spicy
la: lamb
hm: homemade
sp
Choose from the following options:
a: add topping
s: serve
a
...
fe
a
sa
a
or
a
ch
a
fe
s
SpicyHamburger with fried egg with salad with onion rings with chips with fried egg
```

### הדגמה חזותית — `demo.html`

[`demo.html`](demo.html) הוא בנאי המבורגרים אינטראקטיבי — בוחרים המבורגר,
מוסיפים תוספות בלחיצת כפתור, והמבורגר "נבנה" חזותית שכבה על גבי שכבה, בדיוק
לפי סדר העטיפות של ה-Decorator. לחיצה על `serve()` מציגה את המחרוזת הסופית,
זהה למה שה-Java האמיתי מדפיס.

**להרצה:** הורידו את `demo.html` ופתחו בדפדפן, או הפעילו GitHub Pages על
הריפו הזה כדי לקבל קישור חי.

### מבנה הפרויקט

```
.
├── src/
│   ├── Hamburger.java
│   ├── ClassicHamburger.java
│   ├── SpicyHamburger.java
│   ├── LambHamburger.java
│   ├── HomemadeHamburger.java
│   ├── HamburgerDecorator.java
│   ├── Chips.java
│   ├── OnionRings.java
│   ├── Salad.java
│   ├── FriedEgg.java
│   ├── HamburgerFactory.java
│   ├── ToppingFactory.java
│   └── Main.java
├── demo.html
└── README.md
```

---

## 🇬🇧 English

### About

This small hamburger-ordering system is a clean, focused example of the
**Decorator** pattern: a customer picks a base hamburger, then "wraps" it in
any number of toppings, in any order — without the base hamburger classes
ever needing to know toppings exist.

### Design patterns

- **Factory** — two separate factories: `HamburgerFactory` builds a base
  hamburger from a two-letter code (`cl`, `sp`, `la`, `hm`), and
  `ToppingFactory` wraps an existing hamburger with a topping by code (`ch`,
  `or`, `sa`, `fe`). Client code (`Main`) never calls `new` directly on any
  hamburger or topping class.
- **Decorator** — the abstract `HamburgerDecorator` wraps an existing
  `Hamburger` and implements the exact same interface, so toppings can be
  stacked on top of each other with no limit — each topping doesn't know
  what's underneath it, it just appends its own text to whatever it wraps.

### Provided vs. self-implemented

| File | Source |
|---|---|
| `Hamburger.java` | Provided by the course (the interface) |
| `ClassicHamburger`, `SpicyHamburger`, `LambHamburger`, `HomemadeHamburger` | Fully provided by the course |
| `HamburgerDecorator.java` and every topping (`Chips`, `OnionRings`, `Salad`, `FriedEgg`) | Implemented by me (the Decorator pattern) |
| `HamburgerFactory.java` | Skeleton provided + completed by me |
| `ToppingFactory.java` | Fully implemented by me |
| `Main.java` | Skeleton provided + completed by me (the interactive menu) |

### How to run

```bash
javac -d out src/*.java
java -cp out Main
```

### Sample run

```
Choose from the following hamburgers:
cl: classic
sp: spicy
la: lamb
hm: homemade
sp
Choose from the following options:
a: add topping
s: serve
a
...
s
SpicyHamburger with fried egg with salad with onion rings with chips with fried egg
```

### Visual walkthrough — `demo.html`

[`demo.html`](demo.html) is an interactive burger builder — pick a burger,
click toppings on, and watch the burger get built up visually, layer by
layer, in the exact order the Decorator chain wraps it. Hitting `serve()`
prints the final string, identical to what the real Java program outputs.

**To view it:** download `demo.html` and open it in a browser, or enable
GitHub Pages on this repo for a live link.

### Project structure

```
.
├── src/
│   ├── Hamburger.java
│   ├── ClassicHamburger.java
│   ├── SpicyHamburger.java
│   ├── LambHamburger.java
│   ├── HomemadeHamburger.java
│   ├── HamburgerDecorator.java
│   ├── Chips.java
│   ├── OnionRings.java
│   ├── Salad.java
│   ├── FriedEgg.java
│   ├── HamburgerFactory.java
│   ├── ToppingFactory.java
│   └── Main.java
├── demo.html
└── README.md
```

---

<p align="center"><sub>Object-Oriented Design for Engineering — assignment on Decorator &amp; Factory design patterns.</sub></p>

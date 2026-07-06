<h1 align="center">🍔 The Hamburger Stand</h1>
<p align="center"><b>Decorator</b> + <b>Factory</b> design patterns in Java</p>

<p align="center">
  <img alt="language" src="https://img.shields.io/badge/language-Java-orange">
  <img alt="patterns" src="https://img.shields.io/badge/patterns-Decorator%20%7C%20Factory-e8492a">
  <img alt="status" src="https://img.shields.io/badge/status-complete-brightgreen">
</p>

<p align="center">
  <img src="preview.gif" alt="Interactive demo preview" width="720">
</p>

<p align="center"><b><a href="index.html">▶ Open the live interactive demo</a></b> — click it on GitHub, then use "Raw" or download once, or enable GitHub Pages on this repo for a permanent one-click link (Settings → Pages → Deploy from branch → root). Once enabled it lives at <code>https://&lt;your-username&gt;.github.io/&lt;repo-name&gt;/index.html</code>.</p>

---

## About

This small hamburger-ordering system is a clean, focused example of the **Decorator** pattern: a customer picks a base hamburger, then "wraps" it in any number of toppings, in any order — without the base hamburger classes ever needing to know toppings exist.

## Design patterns

- **Factory** — two separate factories: `HamburgerFactory` builds a base hamburger from a two-letter code (`cl`, `sp`, `la`, `hm`), and `ToppingFactory` wraps an existing hamburger with a topping by code (`ch`, `or`, `sa`, `fe`). Client code (`Main`) never calls `new` directly on any hamburger or topping class.
- **Decorator** — the abstract `HamburgerDecorator` wraps an existing `Hamburger` and implements the exact same interface, so toppings can be stacked on top of each other with no limit — each topping doesn't know what's underneath it, it just appends its own text to whatever it wraps.

## UML

<p align="center">
  <img src="uml.svg" alt="Decorator + Factory UML class diagram" width="100%">
</p>

## How to run

```bash
javac -d out src/*.java
java -cp out Main
```

## Sample run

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

## The interactive demo

[`index.html`](index.html) is an interactive burger builder — pick a burger, click toppings on, and watch the burger get built up visually, layer by layer, in the exact order the Decorator chain wraps it. Hitting `serve()` prints the final string, identical to what the real Java program outputs.

## Project structure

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
├── index.html
├── uml.svg
└── README.md
```

---

<p align="center"><sub>Object-Oriented Design for Engineering — assignment on Decorator &amp; Factory design patterns.</sub></p>

# Day 4 – List vs Set (Shopping List Demo)

## Project Overview
This project is a small practice program to understand the difference between
**List (ArrayList)** and **Set (HashSet)** using one simple real-life scenario:
a **shopping list**.

User enters items using keyboard, and the program stores the same data in:

* A List → keeps order and allows duplicates
* A Set → removes duplicates automatically

This shows how behavior changes even when data is same.

## What Problem This Solves
In real life:
* Sometimes we want to keep everything as entered (even repeated items)
* Sometimes we want only unique values

Example:
User may type:
Milk
Bread
Milk
Rice

Question:
* Should system keep both “Milk” entries?
* Or only one “Milk”?

This depends on which collection we use.

---

## Why We Used One Scenario
We used only **one shopping example** for both List and Set because:

* Story stays same
* Only behavior changes
* Easy to compare
* No confusion of multiple examples

Same input → different result → clear learning.

---

## Concepts Used

### List (ArrayList)

* Order matters
* Duplicates allowed
* Used when:

  * History matters
  * Repeated values are allowed
  * Sequence is important

### Set (HashSet)

* No duplicates
* Order not guaranteed
* Used when:

  * Only unique values needed
  * Avoid repetition
  * Like email IDs, usernames, item names

---

## How Program Works

1. User types shopping items
2. Types `done` to stop
3. Program stores each item in:

   * One ArrayList
   * One HashSet
4. Prints both results
5. User clearly sees difference

---

## What I Learned

* Same data behaves differently in List and Set
* List = keeps everything
* Set = filters duplicates automatically
* Choosing right collection is important in real projects

---

## Interview Explanation Line

> “I used one shopping scenario and stored the same input in both List and Set.
> This clearly shows how List keeps order and duplicates, while Set removes duplicates automatically.
> It helped me understand when to use which collection in real projects.”

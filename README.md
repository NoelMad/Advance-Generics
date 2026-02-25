# Advanced Java Generics Assignment

## Overview

This assignment demonstrates advanced use of **Java generics**. It includes:

* Generic methods that operate on collections (`ArrayList`, `Vector`, etc.)
* Bounded generics to restrict types (`T extends Comparable<T>` and `T extends Number`)
* Wildcards (`?`, `? extends`, `? super`)
* Generic classes and container structures
* Implementation of generic data structures (Stack, PairMap, Binary Search Tree)

By completing this assignment, you gain **type-safe, reusable, and flexible code** using generics.

---

## Files and Exercises

### 1. `GenericCollectionUtils.java`

**Purpose:** Implements generic utility methods for collections.

**Methods:**

* `swap(List<T> list, int index1, int index2)` – Swaps two elements in any list.
* `findMax(List<T> list)` – Finds the maximum element using `Comparable`.
* `countMatches(List<T> list, T target)` – Counts occurrences of a target element.
* `reverse(List<T> list)` – Reverses a list in-place.

**Example Usage:**

```java
ArrayList<String> words = new ArrayList<>(Arrays.asList("apple", "banana", "cherry"));
GenericCollectionUtils.swap(words, 0, 2);  // [cherry, banana, apple]
System.out.println(GenericCollectionUtils.findMax(Arrays.asList(5, 2, 8)));  // 8
System.out.println(GenericCollectionUtils.countMatches(words, "apple"));  // 1
GenericCollectionUtils.reverse(words);  // [apple, banana, cherry]
```

---

### 2. `BoundedGenerics.java`

**Purpose:** Demonstrates bounded generics with numeric operations.

**Methods:**

* `sum(List<T> numbers)` – Returns the sum of a list of `Number`.
* `average(List<T> numbers)` – Returns the average.
* `filterAbove(List<T> numbers, T threshold)` – Filters numbers above a threshold (multi-bound generics).

**Example Usage:**

```java
ArrayList<Integer> ints = new ArrayList<>(Arrays.asList(10, 20, 30));
System.out.println(BoundedGenerics.sum(ints));        // 60.0
System.out.println(BoundedGenerics.average(ints));    // 20.0
System.out.println(BoundedGenerics.filterAbove(ints, 15));  // [20, 30]
```

---

### 3. `GenericContainer.java`

**Purpose:** Implements a generic container class that wraps an `ArrayList`.

**Features:**

* Add, remove, retrieve items
* Clear, check empty, contains
* Add all from collection or another container (`<U extends T>` constraint)
* Optional sorting (`T extends Comparable<T>`)

**Example Usage:**

```java
Container<String> container = new Container<>();
container.add("Hello");
container.add("World");
System.out.println(container.size());  // 2
container.sort();
```

---

### 4. `WildcardExamples.java`

**Purpose:** Demonstrates **wildcards** in generics.

**Methods:**

* `printNumbers(List<? extends Number> numbers)` – Upper bounded, read-only.
* `sumNumbers(List<? extends Number> numbers)` – Sum elements.
* `addNumbers(List<? super Integer> list)` – Lower bounded, can add integers.
* `printList(List<?> list)` – Unbounded wildcard, generic printing.

---

### 5. `GenericPairMap.java`

**Purpose:** Implements a generic `Pair` and a map-like `PairMap` structure.

**Features:**

* `Pair<K, V>` class: generic key-value pair.
* `PairMap<K, V>` class: stores pairs in an `ArrayList`.
* Put, get, remove, check key, retrieve all keys/values.

---

### 6. `GenericStack.java`

**Purpose:** Generic stack implementation using `ArrayList`.

**Operations:**

* `push(T item)`, `pop()`, `peek()`
* `isEmpty()`, `size()`, `clear()`
* Bonus: `contains(T item)` and `pushAll(Collection<? extends T>)`

---

### 7. `GenericChallenge.java` (Optional)

**Purpose:** Implements a generic **Binary Search Tree node**.

**Features:**

* Insert elements
* Check if an element exists
* In-order traversal to get sorted list

---

## Requirements

* Java 8 or higher
* No external libraries required
* Compile and run each file individually to test methods

---

## How to Run

1. Compile:

```bash
javac GenericCollectionUtils.java
javac BoundedGenerics.java
javac GenericContainer.java
javac WildcardExamples.java
javac GenericPairMap.java
javac GenericStack.java
javac GenericChallenge.java
```

2. Run:

```bash
java GenericCollectionUtils
java BoundedGenerics
java GenericContainer
java WildcardExamples
java GenericPairMap
java GenericStack
java GenericChallenge
```

---

## Learning Outcomes

* Deep understanding of **generic methods** and **generic classes**
* Use of **bounded generics** (`<T extends ...>`, `<T super ...>`)
* Understanding **wildcards** for flexible type usage
* Implementation of **real-world data structures** using generics
* Writing **type-safe, reusable, and maintainable Java code**

---

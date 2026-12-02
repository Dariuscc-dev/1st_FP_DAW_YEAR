# Unit 6: Introduction to Object-Oriented Programming

## Overview & Contents
From organizing algorithms into methods to modeling data and behavior as objects: classes, objects, references, attributes, methods, constructors and memory.

- Block 1: Introduction to OOP and abstraction
- Block 2: Classes, objects and instantiation
- Block 3: References, identity and `null`
- Block 4: Attributes and methods
- Block 5: Constructors and overloading
- Block 6: Memory and the garbage collector
- Block 7: Full application (`BankAccount`)
- Cheat Sheet, Common Mistakes, Solved Exercises, Exam Checklist

---

## Block 1: Introduction to OOP

### From modular programming to OOP

| Modular programming | Object-oriented programming |
| :--- | :--- |
| The program is split into functions/methods | Data and related operations are grouped in one structure: the **class** |
| Data travels between methods via parameters and return values | Focus on **objects** that have state and behavior |
| Focus on algorithms and operations | |

> OOP doesn't remove methods: it puts them inside classes, next to the data they work with.

### What programming with objects means
OOP is a paradigm that organizes software around **objects**. Each object combines:
- **State:** data that describes it (attributes).
- **Behavior:** operations it can do (methods).

Example, a bank account:

| State | Behavior |
| :--- | :--- |
| holder, balance, IBAN... | `deposit()`, `withdraw()`, `checkBalance()`... |

### An object represents an entity of the problem
A real customer (Ana López, ID, phone, email) becomes an object `customerAna` in the program:
- Attributes store the relevant data.
- Methods are the allowed operations.
- We don't copy all of reality, only what the problem needs.

> A software object is a simplified digital model of an entity or concept.

### Advantages of OOP

| Advantage | Why |
| :--- | :--- |
| Encapsulation | Controls access to data and reduces dependencies |
| Reuse | One class creates many objects and shares behavior |
| Maintenance | Each responsibility lives in one place in the code |
| Teamwork | Classes are pieces with defined responsibilities and interfaces |
| Understanding | The model is close to real domain concepts |
| Testing | Each component can be tested in isolation |

### Abstraction
Represent reality keeping **only** the features and operations relevant to the problem.

| Object | What we model | What we ignore |
| :--- | :--- | :--- |
| Car (to drive) | Steering wheel, pedals, gear, speed | Every screw in the engine |
| Traffic light | Its color and how to react | Its internal circuit |
| Account | Holder, balance, transactions | Everything not needed by the bank app |
| Book (library app) | ISBN, title, author, available, `lend()`, `giveBack()` | Paper weight, ink chemistry, warehouse temperature |

> Abstraction depends on the problem: the same real object can be modeled differently in different applications.

---

## Block 2: Classes and Objects

### Class ≠ object

| Class | Object |
| :--- | :--- |
| Abstract definition of a set of objects with the same attributes and methods | Concrete instance created from a class |
| Template or mold | An item made with the mold |
| `Person` | `ana`, `luis`, `maria` |

All `Person` objects have `name` and `age`, but each one stores different values:

```
Class Person                 Object ana        Object luis
  String name                  name = "Ana"      name = "Luis"
  int age                      age = 20          age = 23
  haveBirthday()
  showData()
```

### First class of our own

```java
class LightBulb {
    String state;                 // attribute

    public void turnOn() {        // method
        state = "On";
    }

    public void turnOff() {       // method
        state = "Off";
    }
}
```

### Predefined vs own classes

| Predefined (Java API) | Own (written by us) |
| :--- | :--- |
| `String`, `Scanner`, `Random`, `Date`, `ArrayList` (later) | `Person`, `Product`, `BankAccount`, `LightBulb`, `Order` |
| We use their API without programming them | We define their attributes and methods |

### Declaring a reference doesn't create the object

```java
LightBulb bulb01;   // a variable of type LightBulb, but NO object yet
```

A variable of an object type stores a **reference**. Declaring the variable and creating the object are different operations.

### Instantiation with `new`

```java
LightBulb bulb01 = new LightBulb();
```

| Part | Meaning |
| :--- | :--- |
| `LightBulb` | Type of the reference |
| `bulb01` | Variable name |
| `new` | Creates a new instance |
| `LightBulb()` | Calls the constructor |

**Instantiate** = create a concrete object of a class.

### `Scanner` was already OOP

```java
import java.util.Scanner;

Scanner keyboard = new Scanner(System.in);
int number = keyboard.nextInt();
```

- `Scanner` → the class.
- `keyboard` → a reference to a `Scanner` object.
- `nextInt()` → a method of the object.

---

## Block 3: References, Identity and `null`

### Two references, one object

```java
LightBulb b1 = new LightBulb();
LightBulb b2 = b1;   // no new object, just a second reference
```

> Counting variables doesn't count objects. Here: 2 references, 1 object (only one `new`).

### Changing it through one reference is visible from the other

```java
LightBulb b1 = new LightBulb();
LightBulb b2 = b1;

b1.state = "On";
b2.state = "Off";
System.out.println(b1.state);   // Off
```

### Same state ≠ same object

```java
LightBulb b1 = new LightBulb();
LightBulb b2 = new LightBulb();   // two new → two different objects
```

Both can have `state = "Off"` and still be different objects. **Identity ≠ state.**

### `null`
A reference that doesn't point to any object.

```java
LightBulb b = null;
// b.turnOn();   // NullPointerException
```

- `null` is not an "empty object", it's the absence of a reference.
- Accessing an attribute or method through `null` throws `NullPointerException`.

### `==` with references

```java
LightBulb b1 = new LightBulb();
LightBulb b2 = b1;
System.out.println(b1 == b2);   // true: same object
```

- With references, `==` checks whether both point to the **same object**.
- To compare `String` content, still use `equals()`, not `==`.

---

## Block 4: Attributes and Methods

| Attribute | Method |
| :--- | :--- |
| Property whose value is part of the object's state | Operation defined in a class; can read or change attributes |
| `name`, `age`, `email` | `haveBirthday()`, `changeEmail()`, `showData()` |

```java
class Person {
    String name;
    int age;

    void haveBirthday() {
        age++;          // changes the state of the object it's called on
    }
}
```

### The dot operator (`.`)

```java
Person ana = new Person();
ana.name = "Ana";          // object.attribute
ana.age = 20;
ana.haveBirthday();        // object.method()
System.out.println(ana.age);   // 21
```

### Methods we already used

| `String` methods | `Scanner` methods |
| :--- | :--- |
| `text.length()`, `text.charAt(0)`, `text.toUpperCase()`, `text.equals("Hello")` | `keyboard.nextInt()`, `keyboard.nextDouble()`, `keyboard.nextLine()` |

Now we understand these as calls (messages) sent to objects.

### `length` vs `length()`

```java
int[] data = new int[5];
System.out.println(data.length);   // 5 → property of the array, no parentheses

String text = "Hello";
System.out.println(text.length()); // 5 → method of String, with parentheses
```

### Why control access to attributes

```java
ana.age = -500;   // allowed if the attribute is public → inconsistent object
```

**Encapsulation** hides the data and controls how it's read or changed through methods. Covered in the next unit.

---

## Block 5: Constructors

### What happens with `new`

```java
LightBulb bulb = new LightBulb();
```

- `new` asks for a new instance.
- `LightBulb()` calls the **constructor**.
- `bulb` receives the reference to the created object.

**Constructor:** special method that initializes an object when it's created.

### Syntax

```java
class LightBulb {
    String state;

    public LightBulb() {     // same name as the class, NO return type
        state = "Off";
    }
}
```

- Same name as the class.
- No return type (not even `void`).
- Every `LightBulb` starts as `"Off"`.

### Constructor with parameters

```java
class LightBulb {
    String state;

    public LightBulb(String initialState) {
        state = initialState;
    }
}

LightBulb b = new LightBulb("On");
```

### Constructor overloading
Same name, different parameter list (the same idea as Unit 5).

```java
public LightBulb() {
    state = "Off";
}

public LightBulb(String initialState) {
    state = initialState;
}

new LightBulb();       // uses the no-arg constructor
new LightBulb("On");   // uses the String constructor
```

### Default constructor
- If you don't write **any** constructor, Java gives you an implicit no-arg one.
- As soon as you declare at least one constructor, the implicit one **disappears**.

```java
class LightBulb {
    public LightBulb(String state) {
        // ...
    }
}

// LightBulb b1 = new LightBulb();   // ERROR: LightBulb() no longer exists
LightBulb b2 = new LightBulb("Off"); // OK
```

Fix: if you want both, declare both constructors.

### Constructor vs normal method

| Normal method | Constructor |
| :--- | :--- |
| Any name | Same name as the class |
| Returns a value or `void` | No return type |
| Runs when we call it | Runs when the object is created with `new` |
| `turnOn()` | `new LightBulb()` |

> Exam trap: `public void LightBulb()` is NOT a constructor. It's a method called `LightBulb` that returns `void`.

---

## Block 6: Memory and Life Cycle

### Simplified memory model

| Stack | Heap |
| :--- | :--- |
| Local variables and references while methods run | Objects created with `new` |
| `LightBulb b` → stores a reference | `new LightBulb()` → lives while it's reachable |

(The JVM handles more details internally; this model is enough for 1st year.)

### When an object becomes unreachable

```java
LightBulb b = new LightBulb();
b = null;
// If no other reference exists, the object can't be used anymore
// → candidate for garbage collection
```

```java
LightBulb b1 = new LightBulb();
LightBulb b2 = b1;
b1 = null;
// Still reachable through b2 → can't be collected
```

### Garbage collector
- Java manages object memory automatically: the garbage collector finds unreachable objects and can free their memory.
- We don't free objects manually.
- We can't decide exactly **when** it runs.

### Destructors?
- Some languages have explicit destructors.
- In Java we don't write a destructor to free memory.
- Don't confuse **freeing memory** with **closing external resources**: a `Scanner`, file or connection may still need `close()`.

---

## Block 7: Full Application: `BankAccount`

| State | Behavior |
| :--- | :--- |
| `String holder` | `deposit(double amount)` |
| `double balance` | `withdraw(double amount)` |

```java
class BankAccount {
    String holder;
    double balance;

    public BankAccount(String initialHolder) {
        holder = initialHolder;
        balance = 0;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
}
```

### Create and use

```java
BankAccount account = new BankAccount("Ana");
account.deposit(500);
account.withdraw(120);
System.out.println(account.holder);   // Ana
System.out.println(account.balance);  // 380.0
```

`new` creates the object → the constructor initializes it → methods change its state.

### Aliasing check

```java
BankAccount c1 = new BankAccount("Ana");
BankAccount c2 = c1;
c2.deposit(100);
System.out.println(c1.balance);   // 100.0 → one object, two references
```

---

## Cheat Sheet

| Term | Meaning |
| :--- | :--- |
| Class | Template that defines attributes and methods |
| Object | Concrete instance of a class |
| Attribute | Data that is part of the state |
| Method | Operation defined in a class |
| Instantiate | Create an object, usually with `new` |
| Constructor | Initializes the object when it's created |
| Reference | What an object variable stores |
| `null` | Reference that points to no object |
| `==` (objects) | Same object? (not same content) |
| Garbage collector | Frees memory of unreachable objects |

---

## Common Mistakes

| Mistake | Correct idea |
| :--- | :--- |
| Mixing up class and object | `Person` is the class; `ana` is a `Person` object |
| Thinking `Person p;` creates the object | Only `new` creates it |
| Counting references as objects | `a = b` doesn't create a second object |
| Calling a method on `null` | `p.method()` with `p == null` → `NullPointerException` |
| `public void Person()` as constructor | That's a method, not a constructor |
| Assuming `Person()` always exists | It disappears once you declare your own constructors |

---

## Solved Exercises

### 1. Identify the parts of a class

```java
class Product {
    String name;
    double price;

    public Product(String n, double p) {
        name = n;
        price = p;
    }
}
```
- Class: `Product`
- Attributes: `name`, `price`
- Constructor: `Product(String, double)`

### 2. Reasoning with references

```java
Product p1 = new Product("Mouse", 20);
Product p2 = p1;
p2.price = 25;
System.out.println(p1.price);
```
Prints `25.0`: there's only one `new`, so `p1` and `p2` point to the same object.

### 3. Does it compile?

```java
class Product {
    public Product(String name) {
        // ...
    }
}

// Product p = new Product();
```
No. `Product(String)` exists, so Java doesn't generate `Product()`. Fix: use `new Product("...")` or declare `Product()` too.

### 4. Write a class
Write a `Student` class with `name` and `grade`, a constructor that receives both, and a method `isPassed()`.

```java
class Student {
    String name;
    double grade;

    public Student(String studentName, double studentGrade) {
        name = studentName;
        grade = studentGrade;
    }

    public boolean isPassed() {
        return grade >= 5;
    }
}

Student s = new Student("Luis", 6.5);
System.out.println(s.isPassed());   // true
```

---

## Exam Checklist
- [ ] Explain the difference between modular programming and OOP.
- [ ] Define abstraction with your own example.
- [ ] Distinguish class, object and reference.
- [ ] Explain exactly what `new` does.
- [ ] Explain what happens after `b2 = b1;`.
- [ ] Explain what `null` means and when `NullPointerException` happens.
- [ ] Distinguish attribute and method; use the dot operator.
- [ ] Know the syntax rules of a constructor (same name, no return type).
- [ ] Know when the implicit no-arg constructor exists.
- [ ] Explain when the garbage collector can free an object.

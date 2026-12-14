# Unit 7: Classes: Attributes, Methods and Constructors

## Overview & Contents
How to build a well-designed class in Java: where it lives (packages), what it stores (attributes), what it does (methods), how it protects its state (encapsulation) and how it starts (constructors).

- Block 1: Classes and packages (`package`, `import`, file name rules)
- Block 2: Attributes and modifiers (access modifiers, instance vs `static`, `final`, default values)
- Block 3: Instance and static methods
- Block 4: `this` and shadowing
- Block 5: Encapsulation, getters and setters
- Block 6: Constructors and overloading
- Block 7: Putting it all together and good practices
- Cheat Sheet, Common Mistakes, Solved Exercises, Exam Checklist

---

## Block 1: Classes and Packages

### Class vs object
| Class | Object |
| :--- | :--- |
| Template that defines which data (**attributes**) and operations (**methods**) its objects will have | A concrete **instance** created from a class |
| Describes | Exists in memory and has its own state |
| `LightBulb` defines what a bulb knows and can do | `b1` and `b2` are two different objects |

```java
LightBulb b1 = new LightBulb();
LightBulb b2 = new LightBulb();
```

### Basic structure of a class
```java
public class LightBulb {
    String state;

    public void turnOn() {
        state = "On";
    }
}
```

| Part | Meaning |
| :--- | :--- |
| `public class` | Declares a public class |
| `LightBulb` | Class name. By convention it starts with a capital letter |
| Body `{ }` | Contains attributes, constructors and methods |

### Several classes in one file
```java
// Room.java
public class Room {
    public static void main(String[] args) {
        LightBulb bulb = new LightBulb();
        bulb.turnOn();
    }
}

class LightBulb {
    String state;

    public void turnOn() {
        state = "On";
    }
}
```

- A source file can contain several classes.
- **Only one top-level class can be `public`** in the same file.
- If `Room` is `public`, the file must be called `Room.java`.

### Public class and file name
**Exam rule:** a public top-level class must be in a `.java` file with exactly the same name.

```java
// NOT valid in the same file: two public top-level classes
public class Room { ... }
public class LightBulb { ... }
```

```java
// LightBulb.java
public class LightBulb { ... }
```

### Packages: organizing classes
```java
package com.example.lighting;

public class LightBulb {
    ...
}
```

- A package groups related classes and gives them a **namespace**. In real projects it stops every class from sitting at the same level.
- The `package` declaration goes at the very top of the file, before `import` and the class.
- Package names are usually lowercase.

### The `import` clause
```java
package com.example.places;

import com.example.lighting.LightBulb;   // one class
// import com.example.lighting.*;        // every class in the package

public class Room {
    LightBulb b = new LightBulb();
}
```

- `import` lets you use a class from another package by its simple name.
- Order: `package` (if any) → `import`(s) → class definitions.

### What can I use without `import`?
| Source | Needs `import`? |
| :--- | :--- |
| Classes in the **same package** | No |
| `java.lang` (`String`, `System`, `Math`, `Object`...) | No, imported automatically |
| Other packages: `java.util.Scanner`, `java.time.Year`... | Yes, or use the fully qualified name |

`import` does **not** copy a class. It just lets you refer to it comfortably in your code.

---

## Block 2: Attributes and Modifiers

### Adding attributes
```java
public class LightBulb {
    String state;
    int power;
    boolean dimmable;
}
```

- **Attribute:** a variable declared in the class that is part of the state of its objects.
- **Object state:** the values of **all** its attributes at a given moment.
- Syntax: `[modifiers] Type attributeName;`

### Access modifiers
| Modifier | Accessible from |
| :--- | :--- |
| `public` | Any class |
| `protected` | Same package and subclasses |
| *(none)* | Same package only (**package-private**) |
| `private` | Only the class itself |

Good practice: declare attributes `private` and control access through methods.

### `public` vs `private`
```java
public class LightBulb {
    public String state;
}
// From another class:
LightBulb b = new LightBulb();
b.state = "On";            // allowed: anyone can change the state directly
```

```java
public class LightBulb {
    private String state;
}
// From another class:
LightBulb b = new LightBulb();
// b.state = "On";         // ERROR: you must go through the class's interface
```

### Instance attributes: one per object
```java
LightBulb b1 = new LightBulb();
LightBulb b2 = new LightBulb();

b1.state = "On";
b2.state = "Off";
```

- `b1` and `b2` are two independent objects created from the same class.
- Each object reserves its own space for the attribute (**instance variable**).
- Changing `b1.state` does not change `b2.state`.

### Class attributes: `static`
```java
public class LightBulb {
    private String state;
    private static int bulbCount = 0;

    public LightBulb() {
        bulbCount++;
    }
}
```

- `static` means the attribute belongs to the **class**, not to each object.
- There is **one single** `bulbCount` shared by every instance.
- Recommended access (if it were accessible): `LightBulb.bulbCount`, so it is clear it belongs to the class.

### Constants: `final` and `static final`
```java
public class Circle {
    public static final double PI = 3.141592653589793;
}
```

- `final`: once assigned, the value cannot be reassigned.
- `static final`: the usual combination for constants shared by the whole class.
- Convention: constants in `UPPER_CASE_WITH_UNDERSCORES`.

### Default values of attributes
| Type | Default value |
| :--- | :--- |
| `int` / `byte` / `short` | `0` |
| `long` | `0L` |
| `float` | `0.0f` |
| `double` | `0.0d` |
| `boolean` | `false` |
| `char` | `'\u0000'` |
| References / `String` | `null` |

These automatic values apply only to **attributes** that are not explicitly initialized. **Local variables must be initialized before use.**

---

## Block 3: Instance and Static Methods

### Adding methods
```java
public class LightBulb {
    private String state;

    public void turnOn() {
        state = "On";
    }

    public void turnOff() {
        state = "Off";
    }
}
```

- **Method:** a block of code tied to a class that performs an operation.
- `turnOn()` and `turnOff()` change the state of the specific object that receives the call.

### Calling an object's methods
```java
LightBulb bulb = new LightBulb();
bulb.turnOn();
bulb.turnOff();
```

- Notation: `object.method(arguments)`.
- **Receiver:** the object before the dot runs the method, and its state may change.
- Don't confuse them: the attribute called `state` is not "the state of the object". The object's state is **all** its attributes.

### Instance methods vs `static` methods
| Instance method | Class (`static`) method |
| :--- | :--- |
| No `static` | Has `static` |
| Usually called on an object: `bulb.turnOn();` | Usually called on the class: `LightBulb.howManyBulbs();` |
| Can access instance **and** static attributes | **Cannot** access instance attributes directly |

### Example of a `static` method
```java
public class LightBulb {
    private static int bulbCount = 0;

    public static int howManyBulbs() {
        return bulbCount;
    }
}

// call:
int n = LightBulb.howManyBulbs();
```

It needs no object: the method belongs to the class, and it can use `bulbCount` because that is also a class member.

### Typical mistake: instance attribute from a `static` method
```java
public class LightBulb {
    private String state;

    public static void test() {
        // System.out.println(state);   // ERROR
    }
}
```

- Why: `state` belongs to each object. In a `static` context there is no implicit object.
- Fix: the method receives a reference to an object, or stops being `static`, depending on the design.

---

## Block 4: `this` and Shadowing

### The shadowing problem
```java
public void setState(String state) {
    state = state;   // compiles, but does nothing useful
}
```

- Inside the method, the name `state` refers to the **parameter** (local).
- The parameter **shadows** (hides) the attribute with the same name.
- Does it compile? Yes. Does it work? Not as expected: the attribute never changes.

### `this` solves shadowing
```java
public void setState(String state) {
    this.state = state;
}
```

| Expression | Refers to |
| :--- | :--- |
| `this.state` | The `state` attribute of the current object |
| `state` | The parameter received by the method |

Read it as: "assign to the `state` attribute of **this** object the value received in the `state` parameter".

### What `this` means
```java
public class Person {
    private String name;

    public void setName(String name) {
        this.name = name;
    }
}
```

- `this` is a reference to the **current object** inside an instance method or constructor.
- A `static` method has no "current object", so it **cannot** use `this`.

---

## Block 5: Encapsulation, Getters and Setters

### Encapsulation: the object as a "black box"
An object bundles data and methods and hides the internal details that outside code should not depend on. From outside you use its **public interface**.

| Inside | Outside |
| :--- | :--- |
| Private attributes and internal algorithms | The rest of the program uses public services: methods, getters, setters... |
| Can change without breaking client code, as long as the interface stays the same | |

### Getters: controlled reading
```java
public class LightBulb {
    private String state;

    public String getState() {
        return state;
    }
}

String s = bulb.getState();
```

A **getter** returns the value of a property without direct access to the field. Its return type usually matches the type of the property.

### Setters: controlled writing
```java
public class LightBulb {
    private String state;

    public void setState(String state) {
        this.state = state;
    }
}

bulb.setState("On");
```

A **setter** receives a value and updates the property. It is normally `void`: it changes the object and returns nothing.

### A setter can protect the object's rules
```java
public void setPower(int power) {
    if (power >= 0 && power <= 100) {
        this.power = power;
    }
}
```

The setter can validate before changing the state. With a `public` attribute, any code could assign `-500` and the class could not stop it.

### A property doesn't have to match an attribute
```java
public class LightBulb {
    private boolean on;

    public String getState() {
        return on ? "On" : "Off";
    }

    public void setState(String state) {
        on = state.equals("On");
    }
}
```

- Internal representation changed from `String` to `boolean`.
- From outside we still work with `"On"` / `"Off"`: the public interface stays stable.

### Derived properties
```java
import java.time.Year;

public int getAge() {
    int current = Year.now().getValue();
    return current - birthYear;
}
```

- `age` doesn't need to be stored as an attribute: it is **calculated** from `birthYear` and the current year.
- Advantage: no redundant data that could get out of date.

### Usual getter/setter pattern
```java
public Type getAttribute() {
    return attribute;
}

public void setAttribute(Type attribute) {
    this.attribute = attribute;
}
```

- For `boolean`, names like `isActive()` are common.
- Eclipse and other IDEs can generate getters and setters automatically. You still need to understand the generated code.

### Correct access to a private property
```java
LightBulb b = new LightBulb();

// System.out.println(b.state);   // ERROR
System.out.println(b.getState());  // OK
b.setState("On");                  // OK
```

`private` stops client code from depending directly on the field. `getState()` and `setState()` are the controlled way in.

---

## Block 6: Constructors

### What a constructor is
```java
public class Person {
    private String name;

    public Person(String name) {
        this.name = name;
    }
}
```

- **Goal:** give the new object a valid initial state.
- **Same name** as the class, exactly.
- **No return type**, not even `void`.

### `new` and the constructor call
```java
Person p = new Person("Ana");
```

| Part | Role |
| :--- | :--- |
| `Person` | Type of the variable |
| `p` | Reference |
| `new` | Creates the object |
| `Person("Ana")` | Calls the constructor |

The object is born with `name = "Ana"` because the constructor receives that argument and assigns it.

### Default constructor when we write none
```java
public class LightBulb {
    private String state;
}
// We wrote no constructor
LightBulb b = new LightBulb();   // OK
```

- If we declare no constructor, the compiler provides one with **no parameters**.
- Attributes take their default values if they are not initialized another way.

### The no-argument constructor can disappear
```java
public class Person {
    private String name;

    public Person(String name) {
        this.name = name;
    }
}
// Person p = new Person();   // ERROR
```

**Very important:** as soon as you declare **any** constructor, Java stops generating the no-argument one. If you want it, write it: `public Person() { }`.

### Constructor overloading
```java
public class Person {
    private String name;
    private int age;

    public Person() {
        name = "No name";
        age = 0;
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
```

- **Overloading:** several constructors with different parameter lists.
- Java picks the constructor that matches the arguments of `new`.

### Which constructor runs
```java
Person p1 = new Person();            // Person()            → name "No name", age 0
Person p2 = new Person("Ana", 20);   // Person(String, int) → name "Ana", age 20
```

Same class, two different ways to create correctly initialized objects.

### Full constructor example
```java
public class Account {
    private String holder;
    private double balance;

    public Account(String holder) {
        this.holder = holder;
        this.balance = 0;
    }

    public Account(String holder, double balance) {
        this.holder = holder;
        this.balance = balance;
    }
}
```

- The constructor guarantees the important attributes get initial values (valid state).
- The arguments represent the information needed to create the object.

---

## Block 7: Putting It All Together and Good Practices

### Full class: `LightBulb`
```java
public class LightBulb {
    private String state;
    private final int power;
    private static int bulbCount = 0;

    public LightBulb(int power) {
        this.power = power;
        this.state = "Off";
        bulbCount++;
    }

    public void turnOn()  { state = "On"; }
    public void turnOff() { state = "Off"; }

    public String getState() { return state; }
    public int getPower()    { return power; }

    public static int howManyBulbs() {
        return bulbCount;
    }
}
```

| Keyword | Why |
| :--- | :--- |
| `private` | Protects the internal state |
| `final` | `power` is fixed when the bulb is built |
| `static` | `bulbCount` is shared by all bulbs |

### Using the class from `main`
```java
public static void main(String[] args) {
    LightBulb b1 = new LightBulb(9);
    LightBulb b2 = new LightBulb(12);

    b1.turnOn();

    System.out.println(b1.getState());              // On
    System.out.println(b2.getState());              // Off
    System.out.println(LightBulb.howManyBulbs());   // 2
}
```

### Don't expose state without need
An object must protect its **invariants**: conditions that must hold for its state to be valid.

| Bad design | Better design |
| :--- | :--- |
| `public String state; public int power;` | `private String state; private int power;` |
| Any class can assign inconsistent values: `b.power = -200;` | Public methods control which operations are allowed |

### Not every attribute needs a setter
```java
public class Account {
    private double balance;

    public Account(double initialBalance) {
        if (initialBalance >= 0) {
            balance = initialBalance;
        }
    }

    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }

    public double getBalance() {
        return balance;
    }
}
```

- There is no `setBalance()`: not every property needs a setter.
- `deposit()` is a **domain operation**: it expresses the allowed action better than a generic setter.

### Instance vs `static`: final summary
| Instance member | `static` member |
| :--- | :--- |
| Belongs to each object | Belongs to the class |
| Can use `this` | Has no `this` |
| An instance method can access instance and static attributes | A static method can't access instance attributes directly |
| Usually called as `object.method()` | Usually called as `Class.method()` |

### Vocabulary
| Term | Meaning |
| :--- | :--- |
| **Class** | Template that defines attributes and methods |
| **Object** | Concrete instance with identity and state |
| **Attribute** | Data that is part of the state |
| **Method** | Operation defined by the class |
| **Constructor** | Initializes the object when it is created |
| **Encapsulation** | Hides details and controls access |

---

## Cheat Sheet
| I want to... | Answer |
| :--- | :--- |
| Group related classes | `package com.example.x;` at the top of the file |
| Use a class from another package | `import package.Class;` or `import package.*;` |
| Use `String`, `Math`, `System` | Nothing: `java.lang` is imported automatically |
| Hide an attribute | `private` |
| Share a value across all objects | `static` |
| Make a value unchangeable | `final` |
| Declare a class constant | `public static final TYPE NAME = value;` |
| Call a method that needs no object | `Class.method()` (`static`) |
| Tell the attribute apart from a parameter with the same name | `this.attribute = parameter;` |
| Read a private property | Getter: `getX()` / `isX()` for `boolean` |
| Change a private property safely | Setter with validation: `setX(value)` |
| Initialize an object when created | Constructor: same name as class, no return type |
| Offer several ways to create an object | Constructor overloading |
| Keep `new Person()` after adding `Person(String)` | Write `public Person() { }` yourself |

## Common Mistakes
| Mistake | Why it's wrong |
| :--- | :--- |
| Two `public` classes in the same file | Not valid for top-level classes |
| Public class name ≠ file name | A public top-level class must live in `ClassName.java` |
| Using an instance attribute from a `static` method | There is no implicit object |
| Using `this` in a `static` method | A static method has no current object |
| Putting `void` on a constructor | A constructor has no return type (it becomes a normal method) |
| Accessing a `private` attribute from outside | Use the public interface (getters/setters) |
| `state = state;` in a setter | The parameter shadows the attribute: use `this.state` |
| Expecting `Person()` after declaring `Person(String)` | Java no longer generates it: write it explicitly |
| Using a local variable without initializing it | Default values only apply to attributes |

## Solved Exercises

### 1. Read a class
```java
public class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}
```

1. **Which attributes does it have?** `name` and `price`, both `private`.
2. **What does the constructor do?** Receives a name and a price and assigns them to the attributes using `this`, because the parameters shadow the attributes.
3. **Can another class do `p.price = 0`?** No. `price` is `private`. It can only read it with `getPrice()`. There is no setter, so it can't change it after creation.

### 2. Design a class
**Task:** create a `Student` class with name and grade. The attributes must be protected. The object is initialized with both values and must allow checking the grade and whether the student passed.

Analysis: attributes → `private`; initialization → constructor; reading → getter; behavior → `hasPassed()`.

```java
public class Student {
    private String name;
    private double grade;

    public Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }

    public double getGrade() {
        return grade;
    }

    public boolean hasPassed() {
        return grade >= 5;
    }
}
```

### 3. Instance vs `static`
```java
public class Counter {
    private int value;
    private static int created = 0;

    public Counter() {
        created++;
    }

    public void increment() {
        value++;
    }

    public int getValue() { return value; }

    public static int getCreated() { return created; }
}
```

```java
Counter c1 = new Counter();
Counter c2 = new Counter();
c1.increment();
c1.increment();
c2.increment();

System.out.println(c1.getValue());          // 2
System.out.println(c2.getValue());          // 1
System.out.println(Counter.getCreated());   // 2
```

- `value`: each object has its own.
- `created`: one single shared variable.
- `getCreated()`: `static` method, called on the class.

### 4. Does it compile?
| Code | Compiles? | Why |
| :--- | :--- | :--- |
| `public void Person() { }` inside `Person` | Yes, but it's a **method**, not a constructor | It has a return type (`void`) |
| `public static void show() { System.out.println(this.name); }` | No | `this` doesn't exist in a static context |
| `new Person()` when only `Person(String)` is declared | No | The default constructor is no longer generated |
| `name = name;` in `setName(String name)` | Yes, but the attribute doesn't change | Shadowing |
| `Math.max(3, 5)` without `import` | Yes | `java.lang` is imported automatically |
| `Scanner sc = new Scanner(System.in);` without `import` | No | `Scanner` is in `java.util` |

### 5. Add validation
Make `setPower` in `LightBulb` reject values outside 0–100 and a constructor that uses it.

```java
public class LightBulb {
    private int power;

    public LightBulb(int power) {
        setPower(power);
    }

    public void setPower(int power) {
        if (power >= 0 && power <= 100) {
            this.power = power;
        }
    }

    public int getPower() {
        return power;
    }
}
```

`new LightBulb(-200)` leaves `power` at its default value `0`, so the invariant (0–100) holds.

## Exam Checklist
- Explain why a `public` class must match the file name, and that only one top-level class per file can be `public`.
- Write `package` and `import` in the right order, and say what needs no `import` (`java.lang`, same package).
- Tell apart `private`, `public`, `protected` and package access.
- Tell apart instance attributes and `static` attributes. Know what `final` and `static final` do.
- List the default values of attributes, and remember local variables have none.
- Tell apart instance and `static` methods, and explain why a `static` method can't use `this` or instance attributes.
- Explain what problem `this.state = state;` solves (shadowing).
- Explain what encapsulation gives you, and tell apart getter, setter and derived property.
- Explain why not every attribute needs a setter.
- Write a constructor: same name, no return type. Know when Java generates the no-argument constructor.
- Overload constructors and say which one runs for each `new`.

Always add a "because..." to the answer. That sentence is what proves you understood it.

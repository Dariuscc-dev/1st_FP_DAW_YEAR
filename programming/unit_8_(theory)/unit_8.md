# Unit 8: Class Relationships, Inheritance and Polymorphism

## Overview & Contents
How classes work together in Java: using or storing other classes, specializing them with inheritance, sharing incomplete templates (abstract classes), signing contracts (interfaces) and treating different objects through one common type (polymorphism).

- Block 1: Relationships between classes (dependency, association, aggregation, composition)
- Block 2: Inheritance (`extends`, `super`, constructors, `private` members)
- Block 3: Overriding, `Object` and `toString()`
- Block 4: Abstract classes
- Block 5: Interfaces
- Block 6: Polymorphism (declared type vs real type)
- Cheat Sheet, Common Mistakes, Solved Exercises, Exam Checklist

**How to study it:** identify the relationship, find the classes, attributes and methods, predict which object runs each call, check the output, justify the design and spot the typical mistake.

---

## Block 1: Relationships Between Classes

### Uses-A, Has-A and Is-A
| Relationship | Read as | Meaning | Example |
| :--- | :--- | :--- | :--- |
| **Dependency** | Uses-A | A class needs another one briefly, usually inside a method | A report manager uses a printer |
| **Association** | Has-A | A class stores a reference to another one as part of its state | An `Order` has a `Customer` |
| **Inheritance** | Is-A | A specialized class is a type of another one | A `Dog` is an `Animal` |

**Quick test:** say the sentence out loud with "uses", "has" or "is". If it sounds absurd, the design is probably wrong.

### Dependency
```java
class Printer {
    public void print(String text) {
        System.out.println("Printing: " + text);
    }
}

class ReportManager {
    public void printReport() {
        Printer printer = new Printer();
        printer.print("Monthly report");
    }
}
```

1. `printReport()` is called.
2. A local `Printer` is created.
3. `print(...)` shows the text.
4. The method ends and the local variable `printer` disappears.

It is a dependency because `ReportManager` uses `Printer` for one task but does **not** store it as an attribute. It is a weak relationship: swapping `Printer` for a `PdfGenerator` would only affect that method.

### One-way association
```java
class Customer {
    private String name;

    public Customer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Order {
    private Customer customer;

    public Order(Customer customer) {
        this.customer = customer;
    }
}
```

`Order` has a `Customer` as an attribute. `Order` knows `Customer`, but `Customer` doesn't need to know its orders.

### Two-way association
```java
class Student {
    private String name;
    private Tutor tutor;

    public Student(String name) {
        this.name = name;
    }

    public void setTutor(Tutor tutor) {
        this.tutor = tutor;
    }

    public Tutor getTutor() {
        return tutor;
    }
}

class Tutor {
    private String name;
    private Student student;

    public Tutor(String name) {
        this.name = name;
    }

    public void assignStudent(Student student) {
        this.student = student;
        student.setTutor(this);
    }
}
```

```java
Tutor t = new Tutor("Laura");
Student s = new Student("Ana");
t.assignStudent(s);   // t.student points to s, and s.tutor points to t
```

**Frequent mistake:** writing only `this.student = student;` and forgetting `student.setTutor(this);`. The relationship is left half done.

### Aggregation: weak whole-part
```java
class Book {
    private String title;

    public Book(String title) {
        this.title = title;
    }
}

class Library {
    private Book[] books;

    public Library(Book[] books) {
        this.books = books;
    }
}
```

The library groups books, but they are created outside and can exist before or after that library.

### Composition: strong whole-part
```java
class Room {
    private String name;

    public Room(String name) {
        this.name = name;
    }
}

class House {
    private Room[] rooms;

    public House() {
        rooms = new Room[] {
            new Room("Living room"),
            new Room("Bedroom")
        };
    }
}
```

The house creates and controls its rooms. They are not passed in from outside as independent objects.

### Aggregation vs composition
| | Aggregation | Composition |
| :--- | :--- | :--- |
| Example | `Library` and `Book` | `House` and `Room` |
| Who creates the parts | Outside code, then passed in | The whole, internally |
| Can a part live without the whole? | Yes | Not in this model |
| Code | `new Library(new Book[]{ b })` | `new House()` |

In Java both are written with references. The difference is the **meaning of the model** and who controls the life cycle.

---

## Block 2: Inheritance

### When to use it
| Correct | Wrong |
| :--- | :--- |
| `class Dog extends Animal` | `class Engine extends Car` |
| A dog **is** an animal | An engine is **not** a car, it is part of one |

Before writing `extends`, say "Subclass is a Superclass". Inheritance is not for reusing code out of convenience.

### Minimal example
```java
class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    public void makeSound() {
        System.out.println(name + ": generic sound");
    }
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }
}
```

```java
Dog d = new Dog("Rex");
d.makeSound();   // Rex: generic sound
```

| Keyword | Role |
| :--- | :--- |
| `extends` | `Dog` inherits from `Animal` |
| `protected` | The subclass can access `name` |
| `super(name)` | The `Dog` constructor initializes the `Animal` part first |

`Dog` doesn't declare `makeSound()`, but it inherits it.

### Inheritance and `private`
```java
class Person {
    public String publicName;
    protected String protectedName;
    private String idNumber;

    public String getIdNumber() {
        return idNumber;
    }
}

class Student extends Person {
    void show() {
        System.out.println(publicName);      // OK
        System.out.println(protectedName);   // OK
        // System.out.println(idNumber);     // ERROR
        System.out.println(getIdNumber());   // OK
    }
}
```

**Exam detail:** don't just say "private is not inherited". The data exists in the `Person` part of the object, but the subclass can't access it directly. It goes through `public` or `protected` methods.

### Constructors: `super(...)`
```java
class Account {
    protected String holder;
    protected double balance;

    public Account(String holder, double initialBalance) {
        this.holder = holder;
        this.balance = initialBalance;
    }
}

class YouthAccount extends Account {
    private double bonus;

    public YouthAccount(String holder, double initialBalance, double bonus) {
        super(holder, initialBalance);
        this.bonus = bonus;
    }
}
```

- `super(...)` calls a constructor of the superclass.
- In this course's rule, it must be the **first statement** of the constructor.
- Why: the `Account` part is built first, then the `YouthAccount` part.

### Typical error: there is no empty constructor
```java
class YouthAccount extends Account {
    public YouthAccount() {
        // ERROR: Java tries to call super(), and Account doesn't have it
    }
}
```

```java
public YouthAccount() {
    super("No holder", 0);   // fixed
}
```

If the superclass has no no-argument constructor, the subclass must explicitly call one that exists.

### `this(...)` vs `super(...)`
```java
class Student extends Person {
    private String studentId;

    public Student() {
        this("No name", "A000");
    }

    public Student(String name, String studentId) {
        super(name);   // assumes Person(String name) exists
        this.studentId = studentId;
    }
}
```

| Call | Goes to |
| :--- | :--- |
| `this(...)` | Another constructor of the **same class** |
| `super(...)` | A constructor of the **superclass** |

They can't both appear directly in the same constructor, because each one has to be the first statement.

---

## Block 3: Overriding, `Object` and `toString()`

### Overriding
```java
class Animal {
    public void makeSound() {
        System.out.println("Generic sound");
    }
}

class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Woof!");
    }
}
```

```java
Animal a1 = new Animal();
Animal a2 = new Dog();

a1.makeSound();   // Generic sound
a2.makeSound();   // Woof!
```

- **Overriding:** the subclass redefines an inherited method with the same signature.
- `@Override` asks the compiler to check that we are really overriding something.
- Both variables are declared as `Animal`. The method that runs depends on the **real object**.

### Overloading vs overriding
| | Overloading | Overriding |
| :--- | :--- | :--- |
| What | Same name, different parameters | Subclass redefines an inherited method |
| Example | `draw(int x)` and `draw(int x, int y)` | `Animal.makeSound()` and `Dog.makeSound()` |
| Who decides | The compiler, from the call's signature | The real object, at runtime |

### `Object`: the root superclass
Every Java class inherits directly or indirectly from `java.lang.Object`, even if you don't write `extends Object`.

| Method | What it gives |
| :--- | :--- |
| `toString()` | Text that represents the object |
| `equals(Object)` | Logical comparison between objects |
| `getClass()` | Real class of the object at runtime |

### `toString()`
Without overriding it, printing an object shows a technical representation such as `Student@5a07e868`, not its data.

```java
class Student {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + "}";
    }
}
```

```java
System.out.println(new Student("Maria", 20));   // Student{name='Maria', age=20}
```

The exact signature is `public String toString()`. A version like `toString(String prefix)` has a parameter, so it is a **different method** and doesn't override anything. With `@Override` the compiler reports the mistake.

---

## Block 4: Abstract Classes

### What `abstract` means
| Abstract class | Abstract method |
| :--- | :--- |
| Can't be instantiated directly | Declares an operation without saying how |
| Can have attributes, constructors, normal and abstract methods | Has no body |
| Works as a common base | A concrete subclass must implement it |

### Full example
```java
abstract class Shape {
    private String color;

    public Shape(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public abstract double calculateArea();

    public void printSummary() {
        System.out.println("Color: " + color);
        System.out.println("Area: " + calculateArea());
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private double base;
    private double height;

    public Rectangle(String color, double base, double height) {
        super(color);
        this.base = base;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return base * height;
    }
}
```

- Shared code: `color`, the constructor, `getColor()` and `printSummary()`.
- Contract: `calculateArea()` forces each shape to define its own area.

### Using it
```java
Shape s1 = new Circle("red", 2);
Shape s2 = new Rectangle("blue", 3, 4);

s1.printSummary();   // area is about 12.57
s2.printSummary();   // area is 12.0

// Shape s = new Shape("green");   // ERROR: Shape is abstract
```

You **can** declare variables of type `Shape`. You **can't** create a `Shape` object directly: it is an incomplete idea that needs a concrete subclass.

---

## Block 5: Interfaces

### Abstract class vs interface
| Abstract class | Interface |
| :--- | :--- |
| Common base with part of the implementation | Contract of capabilities |
| Can have instance attributes and constructors | Defines operations a class promises to offer |
| A class extends **only one** class | A class can implement **several** interfaces |

A bird **is** an animal, but it also **knows how to** fly: `Animal` can be a class and `Flyer` an interface.

### Declaring and implementing
```java
interface Flyer {
    void fly();
}

class Bird implements Flyer {
    @Override
    public void fly() {
        System.out.println("The bird flies by flapping its wings");
    }
}

class Insect implements Flyer {
    @Override
    public void fly() {
        System.out.println("The insect flies with its wings");
    }
}
```

- The interface says **what** must exist, not **how** each class does it.
- Abstract methods of an interface are implicitly `public abstract`.
- That is why the implementation must be `public`.

### Interface as a type, and arrays
```java
Flyer[] flyers = {
    new Bird(),
    new Insect(),
    new Bird()
};

for (Flyer f : flyers) {
    f.fly();
}
```

The array can hold any object that implements `Flyer`. There is no need to ask which class each object is.

### Several interfaces
```java
interface Printable {
    void print();
}

interface Sendable {
    void sendEmail(String email);
}

class Invoice implements Printable, Sendable {
    @Override
    public void print() {
        System.out.println("Invoice printed");
    }

    @Override
    public void sendEmail(String email) {
        System.out.println("Sent to " + email);
    }
}
```

### `default` methods
```java
interface Nameable {
    String getName();

    default void greet() {
        System.out.println("Hi, I'm " + getName());
    }
}

class Person implements Nameable {
    private String name;

    public Person(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }
}
```

An interface can provide a default implementation to avoid repeating simple common code. It is still a contract. At this level it is enough to recognize it and use it in simple examples.

---

## Block 6: Polymorphism

### Definition
Working with a **general type** (superclass or interface) while the real objects answer with their own specific behavior.

### Array of a superclass
```java
class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    public void makeSound() {
        System.out.println(name + ": generic sound");
    }
}

class Dog extends Animal {
    public Dog(String name) { super(name); }

    @Override
    public void makeSound() {
        System.out.println(name + ": Woof!");
    }
}

class Cat extends Animal {
    public Cat(String name) { super(name); }

    @Override
    public void makeSound() {
        System.out.println(name + ": Meow!");
    }
}
```

```java
Animal[] animals = {
    new Dog("Rex"),
    new Cat("Misu"),
    new Dog("Toby")
};

for (Animal a : animals) {
    a.makeSound();
}
// Rex: Woof!
// Misu: Meow!
// Toby: Woof!
```

### Declared type vs real type
| | Declared type | Real type |
| :--- | :--- | :--- |
| In `Animal a = new Dog("Rex");` | `Animal` | `Dog` |
| Decides | Which methods you are allowed to call | Which overridden version runs |
| When | Compilation | Execution |

**Exam sentence:** the declared type limits which methods I can call. The real type determines which overridden version runs.

### Polymorphism through an interface
If tomorrow you create `class Drone implements Flyer`, the loop over `Flyer[]` doesn't change. What matters is that every object meets the contract, not its inheritance family.

### Static vs dynamic polymorphism
| Static | Dynamic |
| :--- | :--- |
| Based on **overloading** | Based on **overriding** |
| Compiler decides from the parameters | Execution decides from the real object |
| `max(int, int)` / `max(double, double)` | `Animal a = new Dog("Rex");` |

### The limit: you can only call what is declared
```java
class Bird implements Flyer {
    public void fly() { System.out.println("Flying"); }
    public void layEgg() { System.out.println("Egg"); }
}

Flyer f = new Bird();
f.fly();         // OK
// f.layEgg();   // ERROR: Flyer only guarantees fly()
```

If you need `layEgg()`, use a variable whose type declares it or redesign the contract.

---

## Cheat Sheet
| I want to... | Answer |
| :--- | :--- |
| Use another class once | **Dependency**: local variable inside a method |
| Store another object as part of the state | **Association**: attribute |
| Group parts that live on their own | **Aggregation**: receive them from outside |
| Create and control the parts | **Composition**: create them inside |
| Specialize a class (Is-A) | `class Sub extends Super` |
| Build the superclass part | `super(...)` as the first statement |
| Call another constructor of the same class | `this(...)` |
| Redefine an inherited method | Same signature + `@Override` |
| Print an object's data | Override `public String toString()` |
| Share code and force some operations | `abstract class` with abstract methods |
| Define a capability | `interface` |
| Give a class several capabilities | `implements A, B` |
| Treat different objects the same way | Variable or array of the superclass or interface type |

## Common Mistakes
| Mistake | Why it's wrong |
| :--- | :--- |
| Calling it a dependency when it's stored as an attribute | That is no longer a one-off use |
| Updating only one side of a two-way association | The model becomes inconsistent |
| Telling aggregation and composition apart by syntax only | Look at the life cycle |
| Using `extends` out of convenience | Inheritance needs a real Is-A relationship |
| Accessing an inherited `private` attribute directly | It exists in the object, but you need a getter |
| Writing `toString(String x)` | It doesn't override `toString()` |
| Implementing an interface method without `public` | The contract is public |
| Calling a method the declared type doesn't have | It doesn't compile, even if the real object has it |

## Solved Exercises

### 1. Predict the output
```java
class Animal {
    public void speak() { System.out.println("Animal"); }
}

class Dog extends Animal {
    @Override
    public void speak() { System.out.println("Dog"); }

    public void wagTail() { System.out.println("tail"); }
}

Animal a = new Dog();
a.speak();
// a.wagTail();
```

- **Output:** `Dog`, because `speak()` is overridden and the real object is a `Dog`.
- **`a.wagTail()`** doesn't compile, because `Animal` doesn't declare that method.

### 2. Abstract class and polymorphism
```java
abstract class Employee {
    public abstract double salary();
}

class PermanentEmployee extends Employee {
    private double monthlyPay;

    public PermanentEmployee(double monthlyPay) {
        this.monthlyPay = monthlyPay;
    }

    @Override
    public double salary() {
        return monthlyPay;
    }
}

Employee e = new PermanentEmployee(1800);
System.out.println(e.salary());   // 1800.0
```

`Employee` can't be instantiated, but it can be a reference type. `PermanentEmployee.salary()` runs because that is the real object.

### 3. Interface as a type
```java
interface Printable {
    void print();
}

class Invoice implements Printable {
    public void print() {
        System.out.println("Invoice");
    }
}

Printable p = new Invoice();
p.print();   // Invoice
```

The declared type `Printable` only guarantees `print()`. The real type `Invoice` provides the implementation.

### 4. Which relationship is it?
| Case | Relationship | Why |
| :--- | :--- | :--- |
| `ReportManager` creates a `Printer` inside a method | Dependency | One-off use, not stored |
| `Order` has a `Customer` attribute | Association | It is part of its state |
| `Library` receives an array of `Book` | Aggregation | The books exist on their own |
| `House` creates its `Room` objects | Composition | The house controls its parts |
| `Dog` and `Animal` | Inheritance | A dog is an animal |

## Exam Checklist
- Explain dependency with an example that doesn't use attributes.
- Write a consistent two-way association.
- Tell apart aggregation and composition with code.
- Justify when to use `extends` and when not to.
- Explain what happens to `private` members in inheritance.
- Explain what `super(...)` and `this(...)` do, and why they don't go together.
- Tell apart overloading and overriding.
- Write a correct `toString()` and explain when it is called.
- Create an abstract class `Shape` and two subclasses.
- Create an interface `Flyer` and two classes that implement it.
- Predict which method runs with `Animal a = new Dog();`.
- Explain declared type vs real type.
- Use an interface array to go through different objects.

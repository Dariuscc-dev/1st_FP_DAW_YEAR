# Unit 5: Modular Programming and Functions

## Overview & Contents
How to split a program into small, reusable methods: declaring them, calling them, returning values, passing parameters and overloading.

- Block 1: Modular decomposition (top-down design, cohesion and coupling)
- Block 2: Functions and methods (call flow, `return`, `void`)
- Block 3: Methods in Java (syntax, `static`, variable scope, good design)
- Block 4: Parameters (formal vs actual, pass-by-value, arrays and `String`)
- Block 5: Method overloading
- Block 6: Full application (grade calculator)
- Cheat Sheet, Common Mistakes, Solved Exercises, Exam Checklist

---

## Block 1: Modular Decomposition
Split a big problem into small, clear and reusable pieces.

### From linear to structured to modular

| Approach | Idea | Problem / Benefit |
| :--- | :--- | :--- |
| Linear | The program grows as one single block | Hard to find errors, follow the flow or reuse parts |
| Structured | Sequence, selection (`if`/`switch`) and repetition (`for`/`while`), no `GOTO` | Clear control flow |
| Modular | Complete tasks are moved into modules that are called when needed | Reuse, testing, teamwork |

### What modular programming is
Modular programming divides an application into **modules or subprograms** that can be reused. Each module solves one specific task and can be called from other parts of the program.

Example, a grades program:

| Method | Role |
| :--- | :--- |
| `main()` | Coordinates |
| `readGrades()` | Input |
| `calculateAverage()` | Process |
| `showResult()` | Output |

### Advantages
- Code that is easier to understand.
- Simpler testing.
- Localized maintenance: you only fix the affected module.
- Reuse: a method can be called many times.
- Teamwork: different people can work on different modules.
- Less duplicated code.

### Top-down design ("divide and conquer")
Complex problem → smaller tasks → concrete methods.

```
Manage contacts
 ├── add · remove · search · list
 └── read data · validate · locate · display
```

You keep refining (stepwise refinement) until every task can be solved with a simple algorithm.

### Cohesion and coupling

| Concept | Meaning | Goal |
| :--- | :--- | :--- |
| **Cohesion** | All instructions in a module work together on ONE task | High |
| **Coupling** | How much a module depends on other modules | Low |

> Design goal: **maximum cohesion, minimum coupling.**

```java
// BAD: too many tasks in one method
static void processStudent() {
    // read data
    // validate
    // calculate grade
    // print report
    // save data
}

// BETTER: one task per method
static void readData() { ... }
static boolean validate() { ... }
static double calculateGrade() { ... }
static void showReport() { ... }
```

> Practical rule: if the method name needs several verbs ("read, calculate and show"), it is probably doing too much.

---

## Block 2: Functions and Methods
In Java, functions that belong to a class are called **methods**.

### What happens when a method is called
1. `main()` is running.
2. It calls `calculate()`.
3. `main` waits.
4. `calculate()` runs its body.
5. It returns control (and a result, if any).
6. `main` continues right after the call.

### Anatomy of a method

```java
public static int max(int a, int b) {
    if (a > b) {
        return a;
    }
    return b;
}
```

| Part | Meaning |
| :--- | :--- |
| `public static` | Modifiers. For now, this lets us call it from `main` |
| `int` | Type of the returned value |
| `max(int a, int b)` | Name + parameter list |
| `{ ... }` | Body: the instructions the method runs |

- **Header:** name, what it receives and what it returns.
- **Body:** the implementation.
- **Declare/define** = write header + body. **Invoke** = call it so it runs.

```java
static int square(int n) {      // definition
    return n * n;
}

int result = square(5);         // invocation
System.out.println(result);     // 25
```

### `return`
- Ends the method **immediately** and hands a value back to the caller.
- The value must be compatible with the declared type.

```java
static int max(int a, int b) {
    if (a >= b) {
        return a;
    } else {
        return b;
    }
}
```

### `void` methods
They do a task and return **no** value. `return;` without a value can be used to exit early, but it's optional.

```java
static void showMenu() {
    System.out.println("1. Add");
    System.out.println("2. Remove");
    System.out.println("3. Exit");
}

public static void main(String[] args) {
    showMenu();   // no result is received
}
```

### With and without parameters

| Without parameters | With parameters |
| :--- | :--- |
| `static void greet() { System.out.println("Hello"); }` | `static void greet(String name) { System.out.println("Hello " + name); }` |
| Call: `greet();` | Call: `greet("Ana");` |

> The parentheses are always required, both in the declaration and in the call.

### What to do with a returned value

```java
static int max(int a, int b) {
    return (a >= b) ? a : b;
}

int m = max(6, 10);                  // 1. store it
System.out.println(max(6, 10));      // 2. use it directly
int twice = max(6, 10) * 2;          // 3. use it in another expression
```

- `max(6, 10);` on its own **compiles**, but the `10` is lost. Usually pointless.

### Several `return` statements
A method can contain several `return`s, but in one execution only the first one reached runs.

```java
static int absoluteValue(int n) {
    if (n >= 0) {
        return n;   // ends here
    }
    return -n;      // only if n < 0
}
// absoluteValue(5) → 5 · absoluteValue(-5) → 5
```

---

## Block 3: Methods in Java

### Syntax used in 1st year DAM/DAW

```java
public static returnType methodName(type p1, type p2) {
    // instructions
    return result; // if returnType is not void
}
```

### Where methods go
Inside the class, **outside** `main`.

```java
public class App {
    static int twice(int n) {
        return n * 2;
    }

    public static void main(String[] args) {
        System.out.println(twice(5)); // 10
    }
}
```

- `main` is `static`, so at this level the methods we call from `main` are also `static`.
- Instance methods and the real meaning of `static` come later with OOP.

### Variable scope
Each method has its own local space. Parameters are local variables too.

```java
static int add(int a, int b) {
    int total = a + b;
    return total;
}

public static void main(String[] args) {
    // System.out.println(total); // ERROR: total only exists inside add()
}
```

### Designing a good method
- **Name:** expresses the action (`calculateAverage`, `findMax`, `showMenu`).
- **Parameters:** only the data it needs.
- Small, clear name, one responsibility → easier to test and reuse.

```java
static double average(double a, double b) {
    return (a + b) / 2;
}
```

### Full example: largest of three numbers

```java
static int max(int n1, int n2, int n3) {
    int max = n1;
    if (n2 > max) {
        max = n2;
    }
    if (n3 > max) {
        max = n3;
    }
    return max;
}
```

Trace of `max(6, 10, 8)`:

| Step | State |
| :--- | :--- |
| 1 | `n1 = 6`, `n2 = 10`, `n3 = 8` |
| 2 | `max` starts at 6 |
| 3 | `10 > 6` → `max = 10` |
| 4 | `8 > 10` → false |
| 5 | `return 10` |

### Showing vs returning

```java
// SHOW: prints inside the method
static void showMax(int a, int b) {
    int max = (a >= b) ? a : b;
    System.out.println(max);
}

// RETURN: gives the value back, the caller decides
static int getMax(int a, int b) {
    return (a >= b) ? a : b;
}
```

> If a method computes reusable data, return it instead of printing it. The caller can then show it, compare it, store it or pass it to another method. That lowers coupling.

```java
double average = calculateAverage(grades);
System.out.println(average);
if (average >= 5) {
    System.out.println("Passed");
}
```

---

## Block 4: Parameters

### Formal parameters vs actual arguments

```java
static int add(int num1, int num2) {   // num1, num2 = formal parameters
    return num1 + num2;
}

int a = 5;
int b = 8;
int total = add(a, b);                 // a, b = actual arguments
```

| Formal parameters | Actual arguments |
| :--- | :--- |
| Names declared in the method header | Values or expressions used in the call |

### Order and type matter, names don't

```java
static void show(String name, int age) {
    System.out.println(name + " - " + age);
}

show("Ana", 20);      // correct
// show(20, "Ana");   // type error
```

- 1st argument → 1st parameter, 2nd → 2nd, and so on.
- Each argument must be compatible with its parameter type.
- Names inside and outside the method can be different: **position** is what counts.

### Java always passes by value
In Java **all** arguments are passed by value. What changes is *what* value gets copied.

| Type passed | What is copied | Effect |
| :--- | :--- | :--- |
| Primitive (`int`, `double`...) | The value itself | Changing the parameter doesn't change the original |
| Array / object | The value of the reference | Both references point to the same object, so its **content** can change |

#### Primitive

```java
static void addTen(int number) {
    number = number + 10;   // local change only (15)
}

public static void main(String[] args) {
    int original = 5;
    addTen(original);
    System.out.println(original); // 5
}
```

#### Array: the content can change

```java
static void increment(int[] data) {
    for (int i = 0; i < data.length; i++) {
        data[i]++;
    }
}

int[] numbers = {1, 10, 100};
increment(numbers);
// numbers is now {2, 11, 101}
```

#### Modifying ≠ reassigning

```java
static void reassign(int[] data) {
    data = new int[]{9, 9, 9};   // only changes the local copy of the reference
}

int[] numbers = {1, 2, 3};
reassign(numbers);
// numbers is still {1, 2, 3}
```

#### Special case: `String`
`String` is an object, but it is **immutable**: its methods create a new `String` instead of changing the existing one.

```java
static void change(String text) {
    text = text.toUpperCase();   // local reassignment only
}

String name = "Ana";
change(name);
System.out.println(name);        // Ana
```

### Returning an array

```java
static int[] doubleValues(int[] data) {
    int[] copy = new int[data.length];
    for (int i = 0; i < data.length; i++) {
        copy[i] = data[i] * 2;
    }
    return copy;
}

int[] result = doubleValues(numbers);
```

---

## Block 5: Method Overloading
Same name, **different parameter list** (number, type or order).

### By number of parameters

```java
static int add(int a, int b) {
    return a + b;
}

static int add(int a, int b, int c) {
    return a + b + c;
}
```

### By parameter type

```java
static int add(int a, int b) {
    return a + b;
}

static double add(double a, double b) {
    return a + b;
}
```

### How Java picks the version
The compiler chooses the version that matches the call's arguments.

```java
int x = add(2, 3);         // add(int, int)
double y = add(2.5, 3.1);  // add(double, double)
int z = add(1, 2, 3);      // add(int, int, int)
```

### What does NOT count as overloading

```java
// NOT valid: only the return type changes
static int value(int x) { return x; }
static double value(int x) { return x; }   // compile error
```

> Exam rule: overloading is based on the **number, type or order** of the parameters, NEVER only on the return type.

### Overloading with arrays

```java
static int sum(int[] data) {
    int total = 0;
    for (int n : data) {
        total += n;
    }
    return total;
}

static double sum(double[] data) {
    double total = 0;
    for (double n : data) {
        total += n;
    }
    return total;
}
```

`int[]` and `double[]` are different parameter types, so this is valid.

---

## Block 6: Full Application
Goal: read 5 grades, calculate the average and show whether the student passes.

| Method | Receives | Returns |
| :--- | :--- | :--- |
| `readGrades()` | `Scanner` | `int[]` |
| `calculateAverage()` | `int[]` | `double` |
| `isPassed()` | `double` | `boolean` |
| `showResult()` | `double` | nothing (`void`) |

```java
import java.util.Scanner;

public class Grades {

    static int[] readGrades(Scanner keyboard) {
        int[] grades = new int[5];
        for (int i = 0; i < grades.length; i++) {
            System.out.print("Grade " + (i + 1) + ": ");
            grades[i] = keyboard.nextInt();
        }
        return grades;
    }

    static double calculateAverage(int[] grades) {
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return (double) sum / grades.length;   // cast avoids integer division
    }

    static boolean isPassed(double average) {
        return average >= 5;
    }

    static void showResult(double average) {
        System.out.println("Average: " + average);
        if (isPassed(average)) {               // a method can call another one
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED");
        }
    }

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int[] grades = readGrades(keyboard);
        double average = calculateAverage(grades);
        showResult(average);
        keyboard.close();
    }
}
```

- `main` reads like a script: read → calculate → show.
- When a method ends, execution goes back to the point right after the call.

---

## Cheat Sheet

| Concept | Key point |
| :--- | :--- |
| Modularize | Split the problem into small tasks |
| Cohesion / coupling | High cohesion, low coupling |
| Method | Header + body, declared inside the class and outside `main` |
| Invoke | Temporarily transfers control to the method |
| `return` | Ends the method and can return a value |
| `void` | Returns nothing |
| Local variable | Only exists inside its method |
| Formal vs actual | Declared names vs values used in the call |
| Pass-by-value | Primitive → copy of value. Array/object → copy of reference |
| Overloading | Same name, different number/type/order of parameters |

---

## Common Mistakes

| Mistake | Why it's wrong |
| :--- | :--- |
| `static int f() { return 2.5; }` | Returned value not compatible with `int` |
| `int` method with a path that has no `return` | Every path must return a value |
| `show(20, "Ana")` | Arguments in the wrong order/type |
| Using `total` outside its method | Local variables only exist in their method |
| "Java passes arrays by reference" | Java copies the value of the reference |
| `int f(int)` and `double f(int)` | Overloading only by return type is not allowed |

---

## Solved Exercises

### 1. Area of a circle

```java
static double circleArea(double radius) {
    return Math.PI * radius * radius;
}
```
Input: `radius` (`double`). Output: area (`double`).

### 2. Boolean method: even or odd

```java
static boolean isEven(int number) {
    return number % 2 == 0;
}

int n = 7;
if (isEven(n)) {
    System.out.println("Even");
} else {
    System.out.println("Odd");
}
// isEven(7) returns false → prints "Odd"
```

### 3. Method that receives an array: count even numbers

```java
static int countEven(int[] data) {
    int counter = 0;
    for (int n : data) {
        if (n % 2 == 0) {
            counter++;
        }
    }
    return counter;
}
```

### 4. Is this overloading?

```java
static int min(int a, int b) {
    return (a < b) ? a : b;
}

static double min(double a, double b) {
    return (a < b) ? a : b;
}
```
Yes. Same name, but `int, int` vs `double, double`. The return type alone wouldn't decide it.

### 5. What does it print?

```java
static void reset(int[] data) {
    data[0] = 0;
}

int[] values = {7, 8, 9};
reset(values);
System.out.println(values[0]);
```
Answer: `0`. The reference is copied, both point to the same array, so the change is visible outside.

---

## Exam Checklist
- [ ] Explain the advantages of modularizing a program.
- [ ] Define cohesion and coupling, and the design goal.
- [ ] Describe what happens from the moment a method is called until it ends.
- [ ] Tell the difference between a `void` method and a method that returns a value.
- [ ] Write a method header with modifiers, return type, name and parameters.
- [ ] Distinguish formal parameters from actual arguments.
- [ ] Explain what is copied when passing an `int` and when passing an array.
- [ ] Know why reassigning an array parameter doesn't affect the caller.
- [ ] State the conditions that allow overloading (and why return type alone doesn't).
- [ ] Explain why `main` becomes clearer when it delegates tasks to methods.

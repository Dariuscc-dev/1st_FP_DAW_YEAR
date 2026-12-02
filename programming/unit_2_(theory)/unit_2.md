# Unit 2: Java Fundamentals, Variables and Operators

## Contents
- First steps in Java
- Variables and identifiers
- Declaration and initialization
- Data types
- Operators and expressions
- Operator precedence
- Type conversions and casting
- String and wrappers
- Comments and Javadoc

## First steps in Java
To start coding in Java we installed the JDK (which includes the JVM) and set up Eclipse as our IDE.

I also added Eclipse to my environment variables so I can launch it from PowerShell with:
`eclipse -data "xyz path"`

Using Eclipse doesn't stop me from working from PowerShell with Git and the GitHub CLI, the same way I already do in VS Code (the editor I'm most familiar with).

So from now on, my workflow from PowerShell is:
- `eclipse -data "xyz path"` (optional, to open the workspace)
- `git add .`
- `git status`
- `git commit -m "feat"`
- `git push -u origin 00-fork`
- `gh pr create`
- `gh pr merge`

In Eclipse we created a Java project, then a package, and finally a class with a `public static void main` method. The class name must match the file name.

After that we looked at different data types and at declaring and initializing variables and constants, plus basics like `System.out.println()`.

## Variables and identifiers
A variable is a memory location identified by a name and associated with a specific data type.
It consists of three core elements:
- **Identifier:** Name to access the stored value.
- **Type:** Defines what kind of information it holds.
- **Range:** Sets the limits of the allowed values.

Example:
`int age = 18;`

### Classification of variables
Variables can be classified based on three criteria:
- **By Data:**
  - *Primitive:* Directly holds the value.
  - *Reference:* Holds a reference to the memory location.
- **By Mutability:**
  - *Variable:* Value can change.
  - *Constant (`final`):* Value remains fixed.
- **By Scope/Location:**
  - *Member:* Created inside a class.
  - *Local:* Created inside a method or code block.

### Identifiers: naming rules and conventions
- Must indicate purpose/intent.
- Java is **case-sensitive** (`age`, `Age`, and `AGE` are distinct).
- Cannot contain spaces or start with digits.
- Cannot be a reserved Java keyword (like `public`, `class`, `static`, `void`, `int`, `boolean`, etc.).
- **Naming Conventions:**
  - `UpperCamelCase` for Classes and Interfaces (e.g., `CustomerAccount`).
  - `lowerCamelCase` for Variables and Methods (e.g., `legalAge`, `calculateTotal()`).
  - `SCREAMING_SNAKE_CASE` for Constants (e.g., `LEGAL_AGE`).

## Declaration and initialization

### Declaration
Associates an identifier with a data type before usage.
Syntax: `<type> <identifier>;` (e.g., `int perimeter;`)

### Initialization
Assigns the initial value to the variable.
Syntax: `<type> <identifier> = <value>;` (e.g., `int perimeter = 22;`)

> **Default Values Note:** Class fields automatically get default values (`int` -> `0`, `boolean` -> `false`, references -> `null`). Local variables **must** be initialized before reading, or the compiler throws an error.

### Constants
Declared using the `final` keyword; value cannot be reassigned after initialization.
Example: `final double PI = 3.141592;`

## Data types
Java has **8 Primitive Types**:
1. **Logical:** `boolean` (`true` / `false`).
2. **Character:** `char` (Single 16-bit Unicode character using single quotes `'A'`).
3. **Integers (whole numbers):**
   - `byte` (8 bits, -128 to 127)
   - `short` (16 bits, -32,768 to 32,767)
   - `int` (32 bits, default choice for integers)
   - `long` (64 bits, ends with `L` literal e.g. `3L`)
4. **Reals (floating-point):**
   - `float` (32 bits, ends with `f` e.g. `8.5f`)
   - `double` (64 bits, default choice for decimals)

### Reference & Enum Types
- **Reference Types:** Point to memory locations of objects rather than holding raw values directly (e.g., `int[]` arrays, objects).
- **Enums (`enum`):** Restricts variables to a fixed set of predefined constant values.

```java
public enum Day { MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY }
```

## Operators and expressions
An expression combines values, variables and operators to produce a result.

```java
int result = 5 + 2 * 3;   // operands: 5, 2, 3 · operators: +, * · result: 11
```

### Arithmetic operators

| Operator | Meaning | Example |
| :--- | :--- | :--- |
| `+` | Addition | `5 + 2 = 7` |
| `-` | Subtraction | `5 - 2 = 3` |
| `*` | Multiplication | `5 * 2 = 10` |
| `/` | Division (integer if both are `int`) | `5 / 2 = 2` |
| `%` | Remainder (modulo) | `5 % 2 = 1` |

### Increment and decrement: `++` and `--`
- **Prefix `++x`:** increments first, then uses the new value.
- **Postfix `x++`:** uses the current value first, then increments.

```java
int x = 5;
int a = ++x;   // x = 6, a = 6
int b = x++;   // b = 6, then x = 7
```

### Assignment operators

| Operator | Example | Equivalent |
| :--- | :--- | :--- |
| `+=` | `x += 2` | `x = x + 2` |
| `-=` | `x -= 2` | `x = x - 2` |
| `*=` | `x *= 2` | `x = x * 2` |
| `/=` | `x /= 2` | `x = x / 2` |
| `%=` | `x %= 2` | `x = x % 2` |

### Relational operators
Always return a `boolean`.

| Operator | Example |
| :--- | :--- |
| `>` | `5 > 2` → `true` |
| `<` | `5 < 2` → `false` |
| `==` | `5 == 2` → `false` |
| `!=` | `5 != 2` → `true` |
| `>=` | `5 >= 2` → `true` |
| `<=` | `5 <= 2` → `false` |

> Don't confuse `=` (assignment) with `==` (equality comparison).

### Logical operators

| A | B | `A && B` | `A \|\| B` | `!A` |
| :--- | :--- | :--- | :--- | :--- |
| true | true | true | true | false |
| true | false | false | true | false |
| false | true | false | true | true |
| false | false | false | false | true |

- `&&` (AND): `true` only if both are `true`.
- `||` (OR): `true` if at least one is `true`.
- `!` (NOT): inverts the value.

### String concatenation
With `String`, `+` joins text and other values (numbers are converted to text).

```java
int total = 15;
System.out.println("The total is " + total + " units.");
// The total is 15 units.
```

### Ternary operator
`condition ? valueIfTrue : valueIfFalse`

```java
String status = age >= 18 ? "adult" : "minor";
```

## Operator precedence

| Order | Operators | Type |
| :--- | :--- | :--- |
| 1 | `()` | Parentheses |
| 2 | `++` `--` casting | Unary |
| 3 | `*` `/` `%` | Multiplicative |
| 4 | `+` `-` | Additive |
| 5 | `<` `<=` `>` `>=` | Relational |
| 6 | `==` `!=` | Equality |
| 7 | `&&` `\|\|` | Logical |
| 8 | `?:` | Ternary |
| 9 | `=` `+=` `-=` `*=` `/=` `%=` | Assignment |

```java
int result = 5 + 2 * 3;     // 2 * 3 = 6 → 5 + 6 = 11
int other = (5 + 2) * 3;    // 21: parentheses change the order
```

## Type conversions (casting)
Casting means converting a value from one type to another.

| Implicit (widening) | Explicit (narrowing) |
| :--- | :--- |
| Automatic, towards a type with more capacity | You must write the target type because data can be lost |
| `int` → `long` | `int` → `byte` |

```java
int wholeNumber = 100;
long bigNumber = wholeNumber;              // implicit
short smallNumber = (short) wholeNumber;   // explicit: (targetType) value
```

Widening order: `byte → short → char → int → long → float → double`

### Promotion rules in expressions
1. If there's a `double` → the other operand becomes `double`.
2. Otherwise, if there's a `float` → `float`.
3. Otherwise, if there's a `long` → `long`.
4. In all other cases → operands are promoted to `int`.

### Decimal to integer: truncate or round

| Code | Result | What it does |
| :--- | :--- | :--- |
| `(int) 3.9` | `3` | Cuts the decimal part (towards zero) |
| `Math.round(3.5)` | `4` | Nearest integer |
| `Math.ceil(3.5)` | `4.0` | Smallest integer ≥ number |
| `Math.floor(3.5)` | `3.0` | Largest integer ≤ number |

### `char` ↔ `int`
A `char` is stored as a Unicode code.

```java
int code = (int) 'A';                      // 65
char letter = (char) 65;                   // 'A'
char next = (char) ((int) 'A' + 1);        // 'B'
```

### `String` to numbers
Pattern: `WrapperClass.parseType(text)` → returns a primitive.

```java
String text = "12";
byte b = Byte.parseByte(text);
short s = Short.parseShort(text);
int i = Integer.parseInt(text);
long l = Long.parseLong(text);
float f = Float.parseFloat(text);
double d = Double.parseDouble(text);
```

## String and wrappers
`String` is not a primitive: it's a reference type (a class, hence the capital S).

| `char` | `String` |
| :--- | :--- |
| One character, single quotes: `'R'` | A sequence of characters, double quotes: `"Hello"` |

### Wrapper classes

| Primitive | Wrapper |
| :--- | :--- |
| `boolean` | `Boolean` |
| `byte` | `Byte` |
| `short` | `Short` |
| `int` | `Integer` |
| `long` | `Long` |
| `char` | `Character` |
| `float` | `Float` |
| `double` | `Double` |

Methods mentioned in the unit: `xxxValue()`, `parseXxx()`, `valueOf()`, `toString()`.

## Comments and Javadoc
Comments document the code; the compiler ignores them.

| Syntax | Type |
| :--- | :--- |
| `//` | Single line |
| `/* ... */` | Multi-line |
| `/** ... */` | Javadoc (generates HTML docs) |

```java
String name; // comment at the end of a line

/* Multi-line comment.
 * Explains a process in more detail.
 */

/**
 * Example class of the unit.
 * @author Teaching team
 * @version 2026-09-28
 */
public class Example {
}
```

> Use comments to explain the *why* when the code isn't obvious, not to repeat what the code already says.

## Full example

```java
public class Purchase {
    public static void main(String[] args) {
        final double VAT = 0.21;
        double price = 100.0;
        int units = 2;

        double subtotal = price * units;
        double total = subtotal + subtotal * VAT;
        boolean over200 = total > 200;

        System.out.println("Total: " + total);          // Total: 242.0
        System.out.println("Over 200? " + over200);     // Over 200? true
    }
}
```

## Cheat Sheet

| Topic | Key point |
| :--- | :--- |
| Variable | Identifier + type + range |
| Naming | `UpperCamelCase` classes, `lowerCamelCase` variables/methods, `SCREAMING_SNAKE_CASE` constants |
| Primitives | `boolean`, `char`, `byte`, `short`, `int`, `long`, `float`, `double` |
| Constant | `final`, can't be reassigned |
| `/` and `%` with `int` | Integer division and remainder |
| `++x` vs `x++` | Increment before vs after using the value |
| `=` vs `==` | Assignment vs comparison |
| Casting | Implicit = widening, explicit = `(type)` narrowing |
| `String` → `int` | `Integer.parseInt(text)` |

## Solved Exercises

**1. What's the value of each variable?**
```java
int x = 10;
int a = x++;   // a = 10, x = 11
int b = ++x;   // b = 12, x = 12
int c = x % 5; // c = 2
```

**2. What does it print?**
```java
int a = 7, b = 2;
System.out.println(a / b);           // 3 (integer division)
System.out.println((double) a / b);  // 3.5
```

**3. Is it valid?**
```java
int class = 5;        // NO: class is a reserved word
int 2age = 5;         // NO: starts with a digit
int numberOfClasses = 5;  // YES
```

## Exam Checklist
- [ ] Name the three elements of a variable.
- [ ] Apply identifier rules and Java naming conventions.
- [ ] List the 8 primitive types and their sizes.
- [ ] Explain `char` vs `String`, declare vs initialize, variable vs constant.
- [ ] Explain reference types and `enum`.
- [ ] Solve expressions with `/`, `%`, `++`, `--` and precedence.
- [ ] Tell `=` from `==` and use `&&`, `||`, `!`.
- [ ] Distinguish implicit and explicit casting; convert `String` to numbers.
- [ ] Know the three types of comments, including Javadoc.

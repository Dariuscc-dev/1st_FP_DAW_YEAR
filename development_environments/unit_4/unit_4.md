# Unit 4: Test Design and Execution

## Overview & Contents
- **Testing phase:** What a software test is, why tests are needed, **verification vs validation**, **alpha and beta** tests, software quality and how each development model treats testing.
- **Test design:** Application layers, **bottom-up** and **top-down** strategies, **test doubles**, **black-box** and **white-box** techniques, manual regression, the **test pyramid** vs the **ice cream cone**, and test types by goal.
- **Running tests:** Test cases, **equivalence classes**, **boundary values**, random values, invalid values, **coverage**, **cyclomatic complexity** and the **CRAP index**.
- **Debugging and JUnit:** What debugging is, manual debugging in the IDE, **breakpoints**, the Eclipse Debug perspective, **Test Automation Frameworks (TAF)**, JUnit and its assertions.
- **TDD, ATDD and BDD:** The **red → green → refactor** cycle, YAGNI, triangulation, acceptance tests, **Gherkin**, BDD and STDD.
- **Cheat sheet, solved exercises and exam checklist.**

How to study this unit: it is not enough to know "what a test is". You have to **understand → design → run → interpret**. Exam questions are usually situations: "I have a function with range 1–100", "I changed a module", "I want to test every path", "a JUnit test fails". You pick the technique, the test type or the tool.

Golden rule: **a test does not prove there are no bugs.** It increases confidence that the software does what is expected.

## Block 1: The Testing Phase
Tests try to find bugs as early as possible and check that the software does what was asked and what is expected.

### What a software test is
A test is a specification of the application: a requirement or need that we are going to check.

Every test needs:

- a **condition** or situation to check
- concrete **inputs** or actions
- an **expected result** known beforehand
- a clear **criterion** to decide pass or fail

Quick example:

- Requirement: "the system checks whether a number is even".
- Input: `8`.
- Expected result: `true`.
- If it returns `false` or an error, the test fails.

No expected result = no test. It is just an experiment.

### Why we need tests
| With tests | Without tests |
|---|---|
| They run many times | Requirements are not executable |
| Running them also checks related features | A bug can be very expensive to fix |
| They stop many bugs from reaching production | Unexpected bugs show up in production |

Repetitive manual tests are slow and expensive. **Automate whatever can be repeated.**

### Verification vs validation
| | Verification | Validation |
|---|---|---|
| Question | Are we building the product **right**? | Are we building the **right** product? |
| Checks | The software matches its specification | The software meets the client's expectations |

Example: the client asked for "login with email and password". Verification checks the feature is implemented as the SRS says. Validation checks that login really works for the user in their context.

### Alpha and beta tests (validation)
| Test | Where | Who |
|---|---|---|
| **Alpha** | Usually at the developer's site, used as if in production | Client and developer together |
| **Beta** | At the client's site, no developers present | End users find and report anomalies |

Alpha and beta do not replace technical tests. They add validation with real use.

### Software quality and development models
**Software quality:** the degree to which a system, component or process meets the specified requirements and the needs or expectations of the client or user.

| Model | How it treats testing |
|---|---|
| **Waterfall** | Leaves tests for the end |
| **Evolutionary** | Adds iterations |
| **Spiral** | Tries to test a bit earlier |
| **Agile** | Writes tests during development, after the requirement |
| **TDD** | Tests first, code after |

## Block 2: Test Design
Before testing you decide the strategy: which layers, where you start building and which technique you use.

### Application layers and tests
Typical layers: **View/UI** (interface) → **Controller** (flow) → **Service** (rules) → **Repository** (data) → **DB** (persistence).

- **Unit tests:** one layer, one piece.
- **Integration tests:** several layers working together.
- **System / e2e tests:** all layers.

The more layers a test crosses, the more realistic it is, but it is usually slower and harder to diagnose.

### Bottom-up vs top-down
| Strategy | Also called | How it works | Order |
|---|---|---|---|
| **Bottom-up** | Inside-out | Start with basic objects/modules with no dependencies and move up to the full system. Good for complex algorithms. | Base → Service → Controller |
| **Top-down** | Outside-in | Start with the main program or external feature. What does not exist yet is simulated with test doubles. | UI → Fake service → Fake data |

There is no "magic" strategy. Choose based on the problem, the architecture and which parts are available.

### Test doubles
A test double simulates the behaviour of a real component so you can test without depending on it.

Uses:

- simulate a database without connecting to it
- simulate an HTTP request without calling a real server
- test one layer while another is not implemented yet
- make tests faster, controlled and repeatable

```java
// Simplified idea
EmailService email = new FakeEmail();
OrderService service = new OrderService(email);
// We test OrderService without sending real emails
```

Think of it as an extra on a film set: it looks like the real thing and does just enough.

### Black-box, white-box and manual regression
| Technique | What you know | What matters | Who usually does it |
|---|---|---|---|
| **Black box** | Signature, inputs and outputs | **What** the component does | Tester, user or external programmer |
| **White box** | The full source code | **How** it does it and which paths run | Programmer or technical tester |
| **Manual regression** | Existing tests + direct use | Check a change does not break what worked | Programmers during development |

### Functional (black-box) tests
Input → component (black box) → output → compare with expected.

- Only inputs, conditions and outputs matter.
- Based on requirements and functional design.
- Reduces confirmation bias if someone who did not write the code does it.
- Works for UI, DB, modules, functions or methods.

### Structural (white-box) tests
```java
int discount(int age) {
    if (age < 18) return 20;
    if (age >= 65) return 30;
    return 0;
}
```

What you look for:

- run every possible path at least once
- find unused code
- test decisions: true/false
- check loops, branches and conditions

For `discount`: test age `17`, age `65` and a normal age like `30`. That covers the three possible outputs.

### Test pyramid vs ice cream cone
| Test pyramid (healthy) | Share |
|---|---|
| Manual | ~1% |
| Non-functional (automated) | ~9–10% |
| Integration (automated) | ~20% |
| Unit (automated) | ~70% |

**Ice cream cone (dangerous):** mostly unplanned manual testing, few automated tests, slow and fragile diagnosis.

The percentages are the course's reference, not a universal rule. What matters is the shape: many fast automated tests at the bottom, few manual tests at the top.

### Classification by goal
| Level | What it checks | Share |
|---|---|---|
| **Automated unit** | One unit, method or class in isolation | ~70% |
| **Automated integration** | Interaction between related modules or classes | ~20% |
| **Automated non-functional** | Full system: e2e, load, security, recovery | ~9–10% |
| **Planned manual exploration** | Acceptance, exploratory, manual plans, feedback | ~1% |

### Unit vs integration tests
| Type | What it tests | Example | Risk it detects |
|---|---|---|---|
| **Unit** | One functional unit, method or class on its own | `isEven(8)` must return `true` | The internal logic of one piece fails |
| **Integration** | Related modules working together | `OrderService` uses `OrderRepository` and `TotalCalculator` | Pieces work alone but fail together |

- **Incremental integration:** join pieces step by step.
- **Big bang:** integrate everything at once. Lots of unexpected errors, mostly abandoned.

### Automated non-functional tests
| Test | Goal |
|---|---|
| **e2e (End to End)** | Full feature from end to end, through every layer |
| **Load / stress** | Load: behaviour under expected or high demand. Stress: what happens near or beyond the system's limits |
| **Recovery** | How the system recovers from forced errors |
| **Database recovery** | Recovery focused on the DB: SQL, copies, backups, files |
| **Security** | Access, permissions, SQL injection, pentesting and AST tools |

Example: increasing concurrent requests measures performance. If you keep pushing, you see how the system fails and how it recovers.

### Planned manual tests
Few, but needed when automating is not worth it or not possible.

- **User acceptance:** end users check the client's requirements.
- **Exploratory:** teams and client explore the finished system.
- **Planned manual:** professional testers run test plans.
- **Stakeholder feedback:** innovation, marketing, sales or other users.

Manual does **not** mean improvised. A planned manual test has cases, goals and evidence.

## Block 3: Running Tests
From classifying tests to building concrete test cases.

### What a test case is
A test case defines inputs, execution conditions and expected results.

| Element | Description | Example |
|---|---|---|
| **Input** | Data or actions applied to the component | `age = 17` |
| **Condition** | Context in which the test runs | user not registered |
| **Expected result** | Correct output according to the requirement | `discount = 20` |
| **Success criterion** | How to decide pass or fail | `assertEquals(20, result)` |

### Equivalence classes
An equivalence class is a set of input values that should behave the same way for the component under test.

Example, validate age between 18 and 65:

| Class | Range | Valid? | Representative |
|---|---|---|---|
| Below range | < 18 | No | 17 |
| In range | 18–65 | Yes | 30 |
| Above range | > 65 | No | 66 |

You do not test every value. You pick one representative per class.

### Boundary values
Bugs live at the boundaries. For classes with many values, test the values right at the edge.

For the 18–65 range, test **17, 18, 19, 64, 65, 66**. Boundaries catch mistakes between `<`, `<=`, `>` and `>=`.

### Random values
Useful when:

- all values seem to have the same risk
- there is only one very wide equivalence class
- as a complement to equivalence and boundaries
- in automated tests that run many times

```java
// Conceptual example
int age = randomBetween(18, 65);
assertTrue(age >= 18 && age <= 65);
```

Random does not replace choosing the important cases. Boundaries first, then random.

### Do not forget invalid values
Good tests also attack out-of-range or badly formatted inputs:

- What if I use `0` when positive integers are expected?
- What if I enter decimals?
- What if I type letters or symbols?
- Should exceptions be caught or inputs filtered?

```java
assertThrows(NumberFormatException.class, () -> {
    toInteger("abc");
});
```

Invalid values show where the program must protect itself: validation, exceptions and error messages.

### Full black-box example
Requirement, price discount by age:

- Under 18: 20% discount
- 65 or older: 30%
- Everyone else: no discount

| Case | Input | Expected | Technique |
|---|---|---|---|
| TC1 | `age = 17` | 20 | equivalence / boundary |
| TC2 | `age = 18` | 0 | boundary |
| TC3 | `age = 30` | 0 | equivalence |
| TC4 | `age = 65` | 30 | boundary |
| TC5 | `age = 66` | 30 | equivalence / boundary |

We never looked at the code. Only requirement, inputs and expected results.

### Test coverage
Coverage measures how much of the code the tests execute.

| Type | What it requires |
|---|---|
| **Statement coverage** | Every instruction runs at least once (% of lines executed) |
| **Decision / branch coverage** | Every option of each condition is tested: true, false... |
| **Path coverage** | Every possible route from the module's entry to its exit |

The course also mentions class/trait coverage and function/method coverage.

**100% coverage means the code ran, not that it has no bugs.** Forcing the percentage can produce useless tests.

### Cyclomatic complexity
Measures how many independent paths a piece of code can follow. **V(G)** gives the number of independent paths and the minimum number of test cases to cover them.

```
M = E − N + 2P
E = edges (arrows)
N = nodes
P = connected components
```

With a single connected graph (P = 1): **M = E − N + 2**.

Other ways to calculate it:

- number of regions of the graph
- closed regions + 1
- predicate nodes + 1
- **shortcut:** start at 1 and add 1 for each decision (`if`, `while`, `for`, `case`, `catch`, `&&`, `||`, `?:`, depending on the language)

### Risk by cyclomatic complexity
| Complexity | Risk |
|---|---|
| 1–10 | Very simple program or method, almost no risk |
| 11–20 | More complex, moderate risk |
| 21–50 | Complex, high risk |
| > 50 | Very hard to test, very high risk |

High complexity does not always mean bad code, but it will be harder to test and maintain.

### Cyclomatic complexity example
```java
int evaluate(int n) {
    if (n < 0) return -1;          // +1
    if (n == 0) return 0;          // +1
    for (int i = 0; i < n; i++) {  // +1
        // ...
    }
    return 1;
}
```

Base 1 + 2 `if` + 1 `for` = **4**. Minimum of 4 independent paths to cover with tests.

### CRAP index
**CRAP = Change Risk Anti-Patterns.** Estimates the effort, pain and time to maintain a piece of code, combining complexity and coverage.

```
CRAP(m) = comp(m)^2 * (1 − cov(m)/100)^3 + comp(m)
comp = cyclomatic complexity
cov  = coverage percentage
```

- More complexity → higher CRAP.
- More coverage → smaller penalty for missing tests.
- **CRAP > 30 is considered a problem.**
- Helps decide where to refactor and add tests first.

Complex code with few tests is technical debt with very high interest.

### Other test types
| Type | Main goal | Example |
|---|---|---|
| **Integration** | Check interaction between modules | Service + repository + calculator |
| **Recovery** | Force failures and check recovery | Exception, rollback, reconnection |
| **Load / stress** | Behaviour at the limit | Many concurrent requests |
| **Security** | Check access and permissions | SQL injection, pentest |
| **Regression** | Repeat tests after a change | Change a module and check others still work |

## Block 4: Debugging and JUnit
Debugging means finding out why a test fails or why the program does something unexpected.

### What debugging is
Logical or semantic errors that return unexpected values are **bugs**. Analysing and fixing them is **debugging**.

Code → run → result → compare with expected. If result ≠ expected, investigate: variable values, execution flow, conditions and calls.

### Manual debugging in the IDE
| The IDE flags quickly | You have to investigate |
|---|---|
| Misspelled identifiers | Wrong logical conditions |
| Unclosed braces or blocks | Variables with unexpected values |
| Syntax errors | Paths that should not run |
| Checked exceptions or runtime errors | Results that are right "sometimes" |

In Eclipse, switch from the Java perspective to Debug: **Window > Perspective > Open Perspective > Debug**.

### Breakpoints
A breakpoint stops execution at a specific line.

```java
double total = calculateTotal(order);
if (total > 100) {   // breakpoint here
    applyDiscount();
}
return total;
```

When the program stops you can:

- inspect variables
- follow execution step by step
- step into or over method calls
- evaluate expressions
- see which branch really runs

A breakpoint fixes nothing. It lets you watch the program at runtime to find the problem.

### Automated tests and TAF
A **Test Automation Framework (TAF)** runs tests in a controlled way and compares the actual result with the expected one.

Input → method under test → actual value → compare with expected.

- **Green:** the result meets the expectation.
- **Red:** the test found a mismatch.

An automated test does not find the cause of the bug by itself. It tells you where to start looking.

### JUnit in Java
JUnit is the test framework for Java. The course uses **JUnit Jupiter** with `@Test` and assertions.

The original material describes **JUnit 5 = Platform + Jupiter + Vintage**. 2026 update: **JUnit 6** keeps that general architecture, and Jupiter is still the model used to write tests. The basic syntax below is still valid.

```java
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class EvenOddTest {
    @Test
    void testIsEven() {
        assertTrue(EvenOdd.isEven(8));
    }
}
```

In Eclipse:

1. Create a test class: **New > JUnit Test Case**.
2. Mark test methods with `@Test`.
3. Import `org.junit.jupiter.api.Test`.
4. Import `Assertions.*`.
5. Run the test and read the result and failure message.

### Most common JUnit assertions
| Assertion | What it checks |
|---|---|
| `assertTrue()` | The boolean expression is `true` |
| `assertFalse()` | The boolean expression is `false` |
| `assertNull()` | The reference is `null` |
| `assertNotNull()` | The reference is not `null` |
| `assertSame()` / `assertNotSame()` | Two references point to the same / different object |
| `assertEquals()` | Two values are equal |
| `assertThrows()` | An expected exception is thrown |
| `fail()` | Forces an explicit failure |

### Example: unit tests with JUnit
```java
@Test
void minorGetsDiscount() {
    assertEquals(20, discount(17));
}

@Test
void adultGetsNoDiscount() {
    assertEquals(0, discount(30));
}

@Test
void retireeGetsDiscount() {
    assertEquals(30, discount(65));
}
```

- `17`: invalid representative next to the boundary 18.
- `30`: interior value of the adult class.
- `65`: valid boundary that triggers the third rule.
- Each test expresses one clear expectation.
- `assertEquals()` makes the expected result explicit.

## Block 5: TDD, ATDD and BDD
Test-based methodologies: first you express what must be met, then you develop.

### TDD: Test Driven Development
Goals:

- minimise the number of bugs
- write modular code that is ready to change
- apply **YAGNI** ("You Aren't Gonna Need It"): implement only what the requirement needs, no future features nobody asked for

In TDD you do not start with production code. You start with a test that represents the requirement.

### TDD cycle: red → green → refactor
| Step | What happens |
|---|---|
| **1. Red** | The test fails: it represents a requirement not implemented yet |
| **2. Green** | Write the minimum code to make the test pass |
| **3. Refactor** | Clean up and improve the design without changing behaviour |

The cycle repeats on purpose.

### Generalisation and triangulation
When new examples reveal a common rule, the tests help you generalise the code without changing its behaviour.

Requirement X + Requirement Y + Requirement Z → generalised common code → tests updated, behaviour unchanged.

**Triangulation:** adding examples/requirements that force you to find a more general solution. Then you refactor with all tests still green. Tests can be created, evolve or stop being needed.

### ATDD: Acceptance Test Driven Development
Acceptance tests first, linked to the client's requirements.

- Starts from the SRS and "what the client wants".
- Business, analysts/product owners and client define acceptance scenarios.
- Acceptance is expressed first. Internal development can then use TDD.
- **Gherkin** expresses scenarios in a structured, automatable way.

Flow: SRS / client → acceptance test → internal TDD.

For web tests you can use **Selenium WebDriver**. **GeckoDriver** is the component that lets WebDriver talk to Firefox. It is not a testing methodology.

### Gherkin
A structured language to write executable examples of behaviour. Cucumber supports localised keywords, Spanish included.

```gherkin
Feature: user access
  Scenario: successful login
    Given a registered user
    When they enter the correct email and password
    Then they access their dashboard
```

| English | Spanish |
|---|---|
| Feature | Característica / Requisito / Necesidad del negocio |
| Scenario | Escenario / Ejemplo |
| Given | Dado / Dada / Dados / Dadas |
| When | Cuando |
| Then | Entonces |
| Background / Rule | Antecedentes / Regla |

- **Given** sets the context, **When** describes the action, **Then** the expected observable result.
- **Scenario Outline** + **Examples** run the same scenario with different data.

### BDD and STDD
| Approach | Focus |
|---|---|
| **TDD** | Tests that drive the code |
| **ATDD** | Acceptance of the client's requirements |
| **BDD** | Observable behaviour, written in a shared language |
| **STDD** (Story Test Driven Development) | User stories as short, understandable specifications |

The course mentions **PHPSpec** as a BDD tool for PHP. For the exam, what matters is the focus of each approach, not memorising a tool. None is "better": know what each one puts at the centre.

## Cheat Sheet
| I want to... | Answer |
|---|---|
| Check the product matches the spec | Verification |
| Check it is the right product for the client | Validation |
| Test with the client at the developer's site | Alpha test |
| Test at the client's site without developers | Beta test |
| Test without looking at the code | Black box |
| Test every path in the code | White box (path coverage) |
| Check a change did not break anything | Regression |
| Simulate a DB or HTTP call | Test double |
| Build from basic modules upwards | Bottom-up |
| Start from the UI and fake what is missing | Top-down |
| Reduce the number of inputs to test | Equivalence classes |
| Catch `<` vs `<=` mistakes | Boundary values |
| Minimum number of independent paths | Cyclomatic complexity: 1 + decisions |
| Risk from complexity + low coverage | CRAP (> 30 = problem) |
| Stop the program on a line and inspect variables | Breakpoint |
| Check two values are equal in JUnit | `assertEquals()` |
| Check an exception is thrown | `assertThrows()` |
| Write the test before the code | TDD: red → green → refactor |
| Acceptance scenarios with the client | ATDD + Gherkin |
| Focus on observable behaviour | BDD |
| Focus on user stories | STDD |

## Solved Exercises

### Exercise 1: equivalence classes and boundaries
A function accepts a score from 1 to 100. Design the test values.

- Classes: `< 1` (invalid), `1–100` (valid), `> 100` (invalid). Representatives: `-5`, `50`, `150`.
- Boundaries: `0, 1, 2, 99, 100, 101`.
- Invalid formats: `"abc"`, `3.5`.

### Exercise 2: cyclomatic complexity
```java
String classify(int temp) {
    if (temp < 0) return "Freezing";
    else if (temp < 20) return "Cold";
    else if (temp < 30 && temp != 25) return "Nice";
    return "Hot";
}
```

Base 1 + 3 `if` + 1 `&&` = **5**. Risk: 1–10, very simple. You need at least 5 test cases.

### Exercise 3: CRAP
A method has complexity 6 and 0% coverage.

CRAP = 6² × (1 − 0)³ + 6 = 36 + 6 = **42** → problematic (> 30).

With 100% coverage: CRAP = 36 × 0 + 6 = **6**.

### Exercise 4: graph formula
A control-flow graph has 9 edges and 7 nodes, one component.

M = 9 − 7 + 2 = **4** independent paths.

### Exercise 5: TDD for `isEven`
1. **Red:** write `assertTrue(EvenOdd.isEven(8));`. It fails because `isEven` does not exist.
2. **Green:** write the minimum code: `return n % 2 == 0;`.
3. **Refactor:** add `assertFalse(EvenOdd.isEven(7));`, check names and structure, keep all tests green.

### Exercise 6: choose the test type
| Situation | Test type |
|---|---|
| I changed the tax module and want to make sure invoices still work | Regression |
| 10,000 users connect at the same time | Load / stress |
| `OrderService` and `OrderRepository` together | Integration |
| A user tries `' OR 1=1 --` in the login form | Security |
| The DB server goes down and comes back | Recovery |

### Exercise 7: Gherkin
```gherkin
Feature: shopping cart
  Scenario: add a product
    Given an empty cart
    When the user adds one book
    Then the cart contains 1 item
```

## Exam Checklist
- Explain why a test needs an expected result and that it cannot prove there are no bugs.
- Tell apart verification and validation with an example.
- Tell apart alpha and beta tests.
- Say how waterfall, evolutionary, spiral, agile and TDD treat testing.
- Explain bottom-up vs top-down and what a test double is for.
- Tell apart black box, white box and regression.
- Draw the test pyramid (~70/20/9–10/1) and explain the ice cream cone.
- Tell apart unit, integration, e2e, load/stress, recovery and security tests. Incremental vs big bang.
- Write a test case: input, condition, expected result, success criterion.
- Design tests with equivalence classes, boundary values, random and invalid values.
- Tell apart statement, branch and path coverage. 100% coverage ≠ no bugs.
- Calculate cyclomatic complexity (M = E − N + 2P, or 1 + decisions) and read the risk table.
- Calculate and interpret CRAP (> 30 = problem).
- Use breakpoints and the Eclipse Debug perspective.
- Write a JUnit test with `@Test` and the main assertions.
- Explain red → green → refactor, YAGNI and triangulation.
- Tell apart TDD, ATDD, BDD and STDD. Read and write a Gherkin scenario.

Always add a "because..." to the answer. That sentence is what proves you understood it.

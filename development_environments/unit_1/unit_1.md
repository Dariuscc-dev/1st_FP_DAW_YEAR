# Unit 1: Software Development

What software is, how it is developed, and which development models are used.

## Contents

- Software, programs and algorithms
- Programming languages and their classification
- Execution (source code, object code, executables and virtual machines)
- Stages of application development
- Development models and Agile methodologies
- Scrum and development tools

## Software, programs and algorithms

A computer program and software are not the same thing.

A computer program is a set of instructions and data, written in a specific programming language, that solves a problem.

Software is a broader concept: a combination of programs, procedures, documentation, rules, data, images, icons and configuration files.

In a computer system we also distinguish between hardware (the physical parts you can touch), software (what gets executed) and peopleware (the people who create, use and maintain the system).

Software can be classified as system software, application software or support (development) software.

An algorithm must be finite, ordered (a logical sequence of steps) and precise.

Algorithms can be represented in natural language, pseudocode or diagrams.

## Programming languages and their classification

- Programming languages are a subset of computer languages; not every computer language is a programming language.
- By level of abstraction: from 1GL to 5GL, 5GL being the most abstract.
- By purpose: general-purpose or domain-specific (for example, R is specialized in statistics).
- By how they are executed: compiled, interpreted or mixed (bytecode).
- By paradigm: imperative or declarative.
- By where the code runs: front-end, back-end or full-stack.

## Execution

To go from source code to object code we use compilers or interpreters.

In general there are four phases: writing the source code, compiling it into object code, linking it with the required libraries (or generating bytecode, in the case of Java), and finally executing it.

Virtual machines can virtualize either full systems or single processes.

A cross-platform application can be achieved by design, through virtual machines, through the web, or by building adapted versions of the application for each platform.

Software can be open source, where you can read, modify and learn from the source code, or proprietary, where you only get the executable and not the source code.

## Stages of application development

Analysis, design, coding, deployment and maintenance.

## Development models

- Waterfall: analysis, design, coding, deployment and maintenance. Each phase must be finished before moving on to the next one.
- Prototyping: initial idea, prototype, client validation, real development.
- Iterative: iteration 1, iteration 2, iteration 3, final product.
- Spiral: repeated cycles of analysis, design, development and evaluation.

## Agile and Scrum

Agile methodologies focus on building solutions in short cycles, getting feedback from stakeholders, and quickly adjusting the work to what matters most to them.

Scrum artifacts and events: product backlog, sprint planning, sprint backlog, daily scrum, sprint review and sprint retrospective.

Key Scrum roles: Scrum Master, Product Owner and the development team.

---

## Detailed Notes (from the class presentation)

### Block 1: Software, Programs and Algorithms

#### Program ≠ software

| Program | Software |
| :--- | :--- |
| Set of instructions and data written in a language to do a task or solve a problem | Broader: programs + procedures, documentation, rules, data, images, icons and config files |

> Example: a notes app isn't just the program; it also includes icons, config files, help, saved data and documentation. A program is part of the software, not the other way round.

#### A computer system has three parts

| Part | What it is | Examples |
| :--- | :--- | :--- |
| Hardware | The physical part (you can touch it) | Computer, memory, disk, screen, keyboard |
| Software | The logical part (it runs) | OS, IDE, compiler, browser |
| Peopleware | The people | Developers, users, technicians, teachers |

#### Types of software

| Type | Purpose | Examples |
| :--- | :--- | :--- |
| System | Makes the computer work and keeps it running | OS (Windows, Linux), drivers, utilities |
| Application | Helps the user do concrete tasks | Word processor, spreadsheet, browser |
| Support (development) | Builds and maintains other programs | Compilers, interpreters, editors, IDEs (Eclipse, VS Code) |

#### Algorithms
A finite sequence of well-defined steps to solve a problem.

| Property | Meaning |
| :--- | :--- |
| Finite | It must end |
| Ordered | Steps follow a logical order (you beat the eggs before frying the omelette) |
| Precise | No ambiguity ("do it well" is not an instruction) |

```
read age
if age >= 18 then
    show "Adult"
else
    show "Minor"
```

A program codes an algorithm in a specific language.

#### Representing algorithms

| Form | Advantage | Risk / note |
| :--- | :--- | :--- |
| Natural language | Easy to understand | Can be ambiguous |
| Pseudocode | Clear logic before coding | Not a real language |
| Diagrams (flowchart, UML activity) | Visualizes decisions and loops | |

---

### Block 2: Programming Languages
A programming language is an artificial language for writing programs (Java, Python, C, PHP, JavaScript).
Not every computer language is a programming language: XML, HTML, YAML and JSON structure data but don't express algorithms.

#### Classifications

| Criterion | Types | Examples |
| :--- | :--- | :--- |
| Abstraction level | Low / intermediate / high | Assembly / C / Java, Python |
| Purpose | General / specific | C, Java, Python / PHP (web), R (statistics, ML) |
| Generation | 1GL machine code, 2GL assembly, 3GL modern (C, Java), 4GL (PL/SQL), 5GL logic (Prolog) | From machine to human logic |
| Execution | Compiled / interpreted / mixed (bytecode) | C, C++ / Python / Java, C# |
| Paradigm | Imperative (how: structured, modular, OOP) / declarative (what: functional, logic) | |
| Where it runs | Frontend (browser) / backend (server) / fullstack (both) | JavaScript / PHP |

```
// Imperative: say HOW
for student in students:
    if student.grade >= 5: show(student)

// Declarative: say WHAT
students.filter(s => s.grade >= 5)
```

> Fullstack is not a language: it's a combination of frontend and backend.

---

### Block 3: From Source Code to Executable

#### Compiler vs interpreter

| Compiler | Interpreter |
| :--- | :--- |
| Translates the whole program before running it | Translates and runs line by line |
| Detects errors before generating the executable | Some errors appear at runtime |
| C, C++ | Python |

> Compiling isn't running: compiling translates, running starts the program.

#### Process
1. **Editing** → source code (`.java`, `.c`, `.py`)
2. **Compiling** → object code (machine code or bytecode)
3. **Linking** → adds libraries
4. **Execution** → executable program

Object code isn't always the final executable: it may need linking.

#### Virtual machines

| System VM | Process VM |
| :--- | :--- |
| Runs several OS on one physical machine via a hypervisor | Runs as one more process and bridges intermediate code and the real machine |
| Windows inside Linux | JVM, CLR |

```
Java:  .java → compiler → bytecode → JVM
.NET:  .cs   → compiler → CIL      → CLR
```

Intermediate code is neither source nor native executable: it needs a VM. That's why Java is cross-platform.

#### Cross-platform
Platform = device + OS. A cross-platform app (Firefox, LibreOffice, GIMP) runs on several, achieved by design, via a VM, via the web or with adapted versions.

#### Open source vs proprietary

| Free / open source | Proprietary |
| :--- | :--- |
| You can run, study, adapt, redistribute and improve it (needs the source code) | Usually only the executable is distributed |

---

### Block 4: Stages of Development

| Stage | Question | Content |
| :--- | :--- | :--- |
| 1. Analysis | WHAT does it need? | Requirements, data, behavior. Use cases, sequence/state diagrams, E/R, data dictionary, wireframes, mockups |
| 2. Design | HOW will it be built? | Data design (classes, tables, DBs) and behavior design (modules, methods, algorithms) |
| 3. Coding | | Turn the design into code + testing |
| 4. Deployment | | Installation, data migration, acceptance tests, documentation |
| 5. Maintenance | | Fix and improve |

> "The system must let users reserve books" = analysis. "We'll use a `Reservation` class with `startDate` and `endDate`" = design.

#### Types of maintenance

| Type | Does | Example |
| :--- | :--- | :--- |
| Corrective | Fixes bugs | Total is wrong with discounts |
| Adaptive | Adapts to new environments | New OS or DB version |
| Perfective | Adds improvements | New reports or filters |

---

### Block 5: Development Models

| Model | Idea | Pros / cons |
| :--- | :--- | :--- |
| **Waterfall** | Analysis → design → code → deployment → maintenance; a phase starts only when the previous one is closed | Methodical, checkpoints / unrealistic if requirements aren't clear |
| **Prototyping (evolutionary)** | Idea → prototype → client validates → real development | Fixes misunderstandings early; the prototype can be thrown away |
| **Iterative & incremental** | Each iteration repeats the phases and adds real functionality (A → A+B → A+B+C) | The prototype evolves into the final product |
| **Spiral** | Analyze → design → build → evaluate, no fixed number of loops | Adapts to changes; each loop can be its own project |

---

### Block 6: Agile, Scrum and Tools

#### Agile
Requirements change, so the work is done in small blocks that add value and are reviewed often, with frequent client feedback and deliveries. Agile is not improvising: it's planning in short cycles and adapting with discipline.

#### Scrum
Requirements aren't fully closed. The project is split into small tasks with goals inside **sprints** (usually 2 weeks, max about a month).

| Role | Responsibility |
| :--- | :--- |
| Scrum Master | Makes sure Scrum is applied, runs meetings, protects the team. Not the technical boss |
| Product Owner | Represents the client, prioritizes the Product Backlog, validates value |
| Development team | Small, self-managed, delivers product increments every sprint |

| Artifact / event | Purpose |
| :--- | :--- |
| Product Backlog | Prioritized list of product needs |
| Sprint Planning | Sets the sprint goals and tasks |
| Sprint Backlog | Tasks selected for the sprint |
| Daily Scrum | Short daily sync, detect blockers |
| Sprint Review | Shows what was built (looks at the product) |
| Retrospective | Improves how the team works (looks at the team) |

#### Development tools
An IDE is evaluated by how it supports: language and libraries, project organization and dependencies, debugging (breakpoints, variables), version control (Git), testing and extensions.

> Justify a tool with real needs: "VS Code fits a Node backend because it integrates terminal, extensions, debugging and Git."

---

### Cheat Sheet

| Concept | Key point |
| :--- | :--- |
| Program vs software | The program is part of the software |
| Software types | System, application, support |
| Algorithm | Finite, ordered, precise |
| Execution | Source → object → executable; Java → bytecode → JVM |
| Stages | Analysis, design, coding, deployment, maintenance |
| Maintenance | Corrective fixes, adaptive adapts, perfective improves |
| Models | Waterfall, prototyping, iterative-incremental, spiral, agile |
| Scrum | Sprint, backlogs, daily, review, retrospective; SM, PO, team |

---

### Exam Checklist
- [ ] Explain program vs software and hardware/software/peopleware.
- [ ] Classify software into system, application and support with examples.
- [ ] Define algorithm and its properties; represent one in pseudocode.
- [ ] Classify languages by abstraction, purpose, generation, execution, paradigm and place.
- [ ] Explain compiler vs interpreter and source/object/executable code.
- [ ] Explain bytecode, JVM/CLR and why Java is cross-platform.
- [ ] Distinguish analysis from design with an example.
- [ ] Describe the three types of maintenance.
- [ ] Compare waterfall, prototyping, iterative-incremental and spiral.
- [ ] Explain Scrum roles, artifacts and events (review vs retrospective).

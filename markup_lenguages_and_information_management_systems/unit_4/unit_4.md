# Unit 4: Manipulating Web Documents (JavaScript, DOM, Events and Form Validation)

## Overview & Contents
- **Client-side scripting** and the role of JavaScript on the web (client vs server, script vs compiled, AJAX).
- **Integrating JavaScript in HTML5:** inline, embedded `<script>` and external `.js` file; where to run and test it; `defer`, `async` and `'use strict'`.
- **Language elements:** data types, variables, operators, arrays, conditionals, loops, error handling, functions and `Date`.
- **Main objects:** `window`, navigation objects, `document`, the DOM and methods to access, create and remove nodes.
- **Events:** HTML attributes, event properties and `addEventListener()`.
- **Forms:** accessing forms and fields, submitting, and validating common fields.
- **Exam-style exercises.**

Key idea: JavaScript adds interactivity, changes the DOM, responds to events and validates forms on the client before data reaches the server. You need to reason about the code, not just memorize syntax.

## Block 1: JavaScript on the Client Side
The browser downloads HTML, CSS, images, videos and scripts from the server, then runs JavaScript on the user's own machine.

```text
User types URL → Browser (client) → Server sends HTML, CSS and resources → Browser shows the page and runs JS
                                    Server handles databases and internal operations
```

| Side | What it does |
|---|---|
| **Client** | Runs JavaScript in the browser, gives instant interactivity, can validate data before sending it |
| **Server** | Accesses databases, handles sensitive operations, builds responses for the client |

### Script language vs compiled language
| Aspect | Compiled language | Script language |
|---|---|---|
| Translation | Source is translated to machine code by a compiler | No standalone executable; interpreted directly |
| Result | A binary executable file | Source runs on the client machine or its environment |
| Typical use | Full programs, larger applications | Small actions, automation, interactivity |
| Cost | More work up front (translation) | More CPU load while running |

Exam idea: JavaScript in the browser is interpreted. It is not compiled into an `.exe`.

### AJAX
**Asynchronous JavaScript and XML** combines HTML, CSS, JavaScript, DOM, XML and `XMLHttpRequest` to talk to the server in the background.

```text
User acts → JS sends request in background → Server returns data → DOM updates part of the page → no full reload
```

- **Asynchronous:** the page keeps working while it waits for data.
- **Example:** search suggestions while typing in a form.
- It does not replace the server: client and server are complementary.

### What JavaScript is
A client-side script language used in web pages to add dynamism and interactivity.

| Year / name | Milestone |
|---|---|
| LiveScript | Original name |
| 1995 | Renamed JavaScript |
| 1997 | Follows the ECMA-262 standard (ECMAScript) |
| 2004 | Takes off as a web standard |

JavaScript is **not** Java. They share part of the name and some syntax, but they are different languages.

### Features
| Feature | Meaning |
|---|---|
| **Interpreted** | The browser interprets it; no executable is produced |
| **Weakly typed** | You don't declare the data type of a variable |
| **Object-oriented** | Works with objects, properties and methods |
| **Client side** | Prepares data and actions but does not write files on the server by itself |
| **Browser-dependent** | The browser must support and interpret it correctly |
| **Complementary** | Works with the server-side language, does not replace it |

### What it is used for
- Interactivity: dropdown menus, buttons, messages, visual changes.
- Pre-validation of form data before sending it.
- Dynamic changes to styles and content triggered by events.
- Requesting files or data from the server without reloading the page.
- Sending read/write requests to server-side programs.

```javascript
// Respond to a user action
function greet() {
  alert('Hello, user');
}
// Change content dynamically
document.getElementById('message').innerHTML = 'Updated';
```

### Limitations
| Limitation | Detail |
|---|---|
| Compatibility | Differences between browsers or versions |
| Execution not guaranteed | The user can disable JavaScript |
| Accessibility | Some voice browsers may not interpret certain scripts |
| Mobile devices | May not run the same way everywhere |
| Security | Client validation must never be the only defence |
| Server needed | Persistent operations need server-side processing |

Professional rule: JavaScript improves the experience, but critical data is validated on the server too.

## Block 2: Integration and Execution
### Structure of a JavaScript program
| Part | Role |
|---|---|
| Variables | Store data used during execution |
| Functions | Group instructions with a purpose; can return a result |
| Instructions | Orders executed in sequence |
| Result | Text, number, action or DOM change |
| Comments | Explain code, help maintenance |
| Events | Actions that trigger functions |

### Basic syntax
```javascript
// Single-line comment
let name = 'Paco';
let age = 58;
/* Multi-line comment:
   used to explain larger blocks of code */
alert('Hello ' + name);
```

- Each order is a **statement**.
- The **semicolon** usually ends a statement (sometimes optional).
- **Spacing** is not required but helps readability.
- **Comments** are not executed.

### Three ways to integrate JavaScript
**1. Inline** (event attribute in the HTML element)

```html
<!DOCTYPE html>
<html lang="en">
<body>
  <span onclick="alert('Hello World!');">Click here</span>
</body>
</html>
```

Fine for tiny examples, but mixes HTML and JS and is hard to reuse. Not recommended for projects.

**2. Embedded** (`<script>` block)

```html
<head>
  <script>
    function showAlert() {
      alert('Hello World!');
    }
  </script>
</head>
<body>
  <span onclick="showAlert();">Click here</span>
</body>
```

Better: code grouped in a function, reusable from several elements. Still lives inside the HTML document.

**3. External `.js` file** (recommended)

```html
<!-- index.html -->
<script src="./code.js"></script>
```

```javascript
// code.js
window.onload = function() {
  document.getElementById('alert').onclick = function() {
    alert('Hello World!');
  };
};
```

| Advantage | Why |
|---|---|
| Modularity | Separates HTML structure from JS behaviour |
| Reuse | The same `.js` can be linked from many pages |
| Debugging | Errors are easier to locate |
| Performance | Better loading and project organization |

### Where to run and test JavaScript
| Environment | Use | Example |
|---|---|---|
| Event in HTML | Quickly see how an element responds | `onclick="alert(...)"` |
| Browser console | Test statements without full files | Firefox / Edge DevTools |
| Node.js REPL | Run JS outside the browser | `node` in a terminal |
| Lint | Static analysis to find errors | JSHint, ESLint |

Tip: test in at least two browsers and check the result is the same.

### `defer`, `async` and strict mode
```javascript
'use strict';
let counter = 0;
counter = counter + 1;
// In strict mode dangerous uses are blocked,
// such as assigning values to undeclared variables.
```

| Option | Behaviour |
|---|---|
| `defer` | Downloads in parallel, runs after the HTML is parsed, keeps order between `defer` scripts |
| `async` | Downloads in parallel, runs as soon as it is ready; order between `async` scripts not guaranteed |
| `'use strict'` | Stricter mode: catches problematic uses, forces variable declaration. Applies to a whole file or one function |

## Block 3: Language Elements
### Data types
| Type | Stores | Example |
|---|---|---|
| Numeric | Integers, decimals, scientific notation, hex or octal | `25`, `10.7`, `5.0e6`, `0xFF` |
| String | Alphanumeric data in quotes | `"50"` is text; `50` is a number |
| Boolean | Two values only | `true` / `false` |
| Pointer | Memory addresses used to assign functions | Reference to a function |

JavaScript is **case-sensitive**: `name`, `Name` and `NAME` are different.

### Variables: `const`, `let`, `var`
```javascript
const PI = 3.1416; // constant value
let counter = 0;   // changeable, block scope
var total = 10;    // changeable, wider scope
counter += 1;
alert(typeof counter); // "number"
```

| Keyword | When |
|---|---|
| `const` | The value must not change |
| `let` | Recommended for values that change inside a block |
| `var` | Wider scope, can cause unwanted changes |
| `typeof` | Returns the type of a variable |

### `let` vs `var` scope
```javascript
for (let i = 0; i < 2; ++i) {
  console.log('First', i);
  for (let i = 0; i < 2; ++i) {
    console.log('Second', i);
  }
}
// With let, each i belongs to its own block.
// With var, the scope would be wider.
```

`let` only exists inside its block; `var` can leak outside. Use `let` unless there is a good reason.

### Operators
| Type | Purpose | Examples |
|---|---|---|
| Comparison | Compare operands, return true/false | `==`, `!=`, `===`, `!==`, `>`, `>=`, `<`, `<=` |
| Arithmetic | Math operations | `+`, `-`, `*`, `/`, `%`, `++`, `--` |
| Assignment | Assign or update | `=`, `+=`, `-=`, `*=`, `/=`, `%=` |
| Concatenation | Join strings | `"Hello" + name` |
| Boolean | Logical conditions | `&&`, `\|\|`, `!` |
| Bitwise | Work on the binary representation | `&`, `\|`, `^`, `~`, `<<`, `>>` |

### Arrays
A variable made of elements accessed by an index that **starts at 0**.

```javascript
let week = [
  'Monday', 'Tuesday', 'Wednesday', 'Thursday',
  'Friday', 'Saturday', 'Sunday'
];
alert(week[1]); // "Tuesday"
let empty = [];
empty[0] = 123;
alert(empty[0]);
```

### Conditionals
```javascript
let x = 80;
if (x >= 100) {
  alert('Greater than or equal to 100');
} else {
  alert('Less than 100');
}

let day = 3;
switch (true) {
  case (day >= 1 && day <= 5):
    alert('Weekday');
    break;
  case (day == 6 || day == 7):
    alert('Weekend');
    break;
  default:
    alert('Invalid value');
}
```

- `if`: one simple condition. `if...else`: an alternative path.
- `switch`: several possible options. `break` stops the other cases from running.

### Loops
```javascript
// for: counter, condition and increment are known
for (let counter = 1; counter <= 5; counter++) {
  alert('Value: ' + counter);
}
// while: checks the condition before entering
let n = 1;
while (n <= 5) {
  alert('Value: ' + n);
  n = n + 1;
}
// do...while: runs at least once, then checks
let m = 1;
do {
  alert('Value: ' + m);
  m++;
} while (m <= 5);
```

### `break`, `continue` and error handling
```javascript
for (let i = 1; i <= 5; i++) {
  if (i == 3) continue; // skip this iteration
  if (i == 5) break;    // end the loop
  console.log(i);       // 1, 2, 4
}

try {
  x = x + y; // y is not defined
} catch (e) {
  alert('Error: ' + e.message);
} finally {
  alert('Always runs');
}
```

| Keyword | Role |
|---|---|
| `break` | Stops the loop |
| `continue` | Skips to the next iteration |
| `try` | Code that may fail |
| `catch` | Handles the error |
| `finally` | Runs whether there was an error or not |

### Functions
A piece of code that stays inactive until an event or another instruction calls it.

```javascript
function add(a, b) {
  return a + b;
}
let result = add(4, 6); // 10

function popup() {
  alert('Hello world!!!');
}
```

```html
<button type="button" onclick="popup()">My first function</button>
```

Parts: `function` keyword, name, parameters in brackets, `return` (if there is a result).

### Built-in and anonymous functions
| Function / form | Purpose | Example |
|---|---|---|
| `alert()` | Show a message | `alert("Hello")` |
| `confirm()` | Ask, returns true/false | `confirm("Send?")` |
| `prompt()` | Ask the user for a value | `prompt("Password", "")` |
| `onload` | Event when the page loads | `window.onload = start` |
| Anonymous function | Function without a name assigned to a variable | `const square = function(n){ return n*n }` |

### Dates with `Date`
JavaScript has no simple date type; it uses the `Date` object.

```javascript
let now = new Date();
let dayOfMonth = now.getDate();
let dayOfWeek = now.getDay();   // 0 = Sunday
let month = now.getMonth();     // 0 = January
let year = now.getFullYear();
let hours = now.getHours();
let minutes = now.getMinutes();
```

| Method | Returns |
|---|---|
| `getDate()` | Day of the month |
| `getDay()` | Day of the week (0-6) |
| `getMonth()` | Month (0-11) |
| `getFullYear()` | 4-digit year |
| `getTime()` | Milliseconds since 1/1/1970 |

## Block 4: Objects, DOM and Navigation
### Objects, properties and methods
An **object** is an entity whose state is defined by properties and on which methods act.

```javascript
objectName.property            // property access
objectName.method(parameters)  // method call

window.name = 'window';
window.alert('Hello');
document.title;
```

- **Property:** data or feature of the object.
- **Method:** action the object can perform.

### The DOM (Document Object Model)
W3C standard to access and modify the elements of an HTML document.

```text
HTML (tags) → Browser loads the page → DOM (tree of objects) → JavaScript accesses nodes → content, structure or style changes
```

With the DOM you can modify attributes and styles, add or remove elements and attributes, respond to events and create new events or nodes dynamically.

### Node types
| Node type | Represents | Example |
|---|---|---|
| `document` | Root of the tree | `document` |
| `element` | An HTML tag | `html`, `body`, `p`, `h1` |
| `attr` | A tag attribute | `id="title"` |
| `text` | Text inside a tag | Paragraph |
| `comment` | HTML comment | `<!-- comment -->` |

Node access is only reliable once the HTML document has fully loaded.

### `window`
Top object of the hierarchy. Controls the browser window/tab and contains the other objects.

```javascript
window.name = 'window';
let myWindow = window.open(
  '',
  'window',
  'height=200,width=700,location=yes,scrollbars=yes'
);
myWindow.close();
```

| Member | Purpose |
|---|---|
| `name` | Set/get the window name |
| `open()` / `close()` | Open a new window / close one opened by script |
| `focus()` / `blur()` | Give / remove focus |
| `alert()`, `confirm()`, `prompt()` | Dialog boxes |

### Navigation objects
| Object | Info / control | Examples |
|---|---|---|
| `navigator` | Browser info | `userAgent`, `platform`, `cookieEnabled` |
| `screen` | Screen info | `width`, `height`, `availWidth` |
| `history` | Browsing history | `back()`, `forward()`, `go()` |
| `location` | Current URL, go to another | `href`, `pathname`, `assign()`, `reload()`, `replace()` |

```javascript
console.log(window.navigator.userAgent);
console.log(screen.width + 'x' + screen.height);
history.back();
location.href = 'https://www.utamed.com';
```

### `document`
Linked to `window`; contains every visible element of the loaded page.

```html
<html lang="en">
<head>
  <meta charset="utf-8" />
  <title>DOM example</title>
</head>
<body>
  <h1>Level 1 heading</h1>
  <p>Basic <strong>paragraph</strong></p>
</body>
</html>
```

The DOM creates the `document` root, `element` nodes for `html`, `head`, `body`, `h1`, `p`, `strong`, and `text` nodes for the texts. Nested tags become child nodes.

### Accessing nodes
| Method | Returns | Example |
|---|---|---|
| `getElementById(id)` | The element with that unique id | `document.getElementById("title")` |
| `getElementsByTagName(tag)` | Collection of elements with that tag | `document.getElementsByTagName("p")` |
| `querySelector(selector)` | First node matching a CSS selector | `document.querySelector("#title")` |
| `querySelectorAll(selector)` | All matching nodes | `document.querySelectorAll("h3")` |

```javascript
let title = document.getElementById('title');
let paragraphs = document.getElementsByTagName('p');
let first = document.querySelector('.highlighted');
let all = document.querySelectorAll('h3');
```

### Creating, inserting and removing nodes
```javascript
let newElement = document.createElement('h2');
let text = document.createTextNode('New element text');
newElement.appendChild(text);
document.body.appendChild(newElement);

// Insert before another node
parent.insertBefore(newElement, secondElement);
// Remove a child
parent.removeChild(child);
```

Order: 1) `createElement()` → 2) `createTextNode()` → 3) `appendChild()` text into element → 4) `appendChild()` / `insertBefore()` into the document → 5) `removeChild()` to delete.

## Block 5: Events
An **event** is an action by the user or the browser that JavaScript can respond to (click, mouse over an image, page finished loading, a form field changed). An **event handler** is the function/code that runs when the event happens.

### Three ways to attach handlers
| Way | Where | Example | Verdict |
|---|---|---|---|
| HTML attribute | Inside the HTML element | `onclick="greet()"` | Simple, but mixes HTML and JS |
| JS property | A function is assigned from JS | `element.onclick = changeColor` | Better separation |
| `addEventListener()` | From JS, standard model | `button.addEventListener("click", fn, false)` | Recommended by W3C |

Goal: separate structure, style and behaviour whenever possible.

### Via HTML attribute
```html
<input type="button" onclick="alert('Hello!');" value="greet" />
<input type="button" onclick="greet()" value="greet" />
<script>
  function greet() {
    alert('Hello!');
  }
</script>
```

Hard to maintain on big pages.

### Via JS property
```javascript
window.onload = function() {
  document.getElementById('Button').onclick = changeColor;
};
function changeColor() {
  document.form.text_box.style.backgroundColor = '#f88067';
}
```

`window.onload` waits for the HTML to load. If the element does not exist in the DOM yet, the handler can't be attached.

### `addEventListener()`
```javascript
let button = document.getElementById('send');
button.addEventListener('click', validate, false);
function validate() {
  alert('Validating form...');
}
```

Arguments: event name (`click`, `change`, `submit`...), function to run, boolean for the propagation order. `removeEventListener()` removes a handler added before.

### Event types
| Type | When | Examples |
|---|---|---|
| Mouse | User uses the mouse | `click`, `mouseover`, `mouseout` |
| Keyboard | User presses keys | `keydown`, `keyup` |
| Page | Page state changes | `load`, `unload`, `resize` |
| Form | A field changes or the form is sent | `submit`, `reset`, `change` |
| Standard / non-standard | By standardization and support | Check browser support |

### Events on links (current practice)
```html
<a href="/destination" id="link">Change colour</a>
<script>
  const link = document.getElementById('link');
  link.addEventListener('click', function (event) {
    event.preventDefault();
    document.getElementById('text').style.color = 'red';
  });
</script>
```

- Keep a real `href` so the link stays semantically a link.
- `preventDefault()` stops navigation when you need to intercept the click.
- Avoid `href="javascript:..."`: old technique that mixes navigation and behaviour.

## Block 6: Forms and Validation
### The `form` object
Sub-object of `document` matching the HTML `<form>` tag.

| Property / method | Purpose |
|---|---|
| `action` | URL the form is sent to |
| `method` | `GET` or `POST` |
| `name` | Unique form name |
| `target` | Window where the response is shown |
| `submit()` | Send the form from JS |
| `reset()` | Restore default values |

### Accessing forms and fields
```javascript
// Option 1: arrays created by the browser
let firstForm = document.forms[0];
let firstField = document.forms[0].elements[0];
// Option 2: by name
let mainForm = document.form1;
// Option 3: by id (most robust)
let form = document.getElementById('form1');
let field = document.getElementById('field1');
```

Access by position breaks if the HTML changes; `name` is more readable; `id` is the safest.

### Form events
| Event | When | Typical use |
|---|---|---|
| `onsubmit` | When trying to send the form | Validate and allow/cancel sending |
| `onreset` | When resetting the form | Confirm clearing |
| `onclick` | Click on a button | Specific actions |
| `onchange` | Field changes and focus moves on | Field-by-field validation |

```html
<form action="process.php" method="POST" onsubmit="return validate()">
  <!-- form fields -->
</form>
```

### `true` sends, `false` cancels
```javascript
function validate() {
  if (errorCondition) {
    console.log('[ERROR] Message to the user');
    return false; // not sent
  }
  return true; // sent
}
```

The server must also validate, because JavaScript can be disabled.

### Common validations
| Validation | Checks | Basic code |
|---|---|---|
| Required field | A value exists and is not just spaces | `value == null \|\| value.length == 0 \|\| /^\s+$/.test(value)` |
| Number | The value can be treated as a number | `isNaN(value)` |
| Email | Matches an email pattern | `/\w+...@.../.test(value)` |
| Date | A valid date can be built | `new Date(year, month, day)` |

### Required field
```javascript
function validateRequired() {
  const value = document.getElementById('name').value;
  if (value == null || value.trim().length === 0) {
    alert('Name is required');
    return false;
  }
  return true;
}
```

`trim()` removes leading/trailing spaces, so a field with only spaces counts as empty.

### Number and email
```javascript
function validateNumber() {
  const value = document.getElementById('age').value;
  return value !== '' && !Number.isNaN(Number(value));
}

function validateEmail() {
  const value = document.getElementById('email').value;
  const pattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
  return pattern.test(value);
}
```

`Number(value)` converts text to a number; `Number.isNaN()` checks the conversion failed; the RegExp is a basic email check. In a real form, combine with `type="email"` and validate again on the server.

## Cheat Sheet
| Clue | Answer |
|---|---|
| Where JS runs in a web page | Client (browser), interpreted |
| Update part of a page without reload | AJAX |
| Recommended way to include JS | External `.js` file with `<script src>` |
| Run after HTML is parsed, keep order | `defer` |
| Run as soon as downloaded, no order | `async` |
| Force variable declaration | `'use strict'` |
| Value that never changes | `const` |
| Block-scoped variable | `let` |
| Strict equality (value and type) | `===` |
| First array index | `0` |
| Always runs after `try/catch` | `finally` |
| Top object of the hierarchy | `window` |
| Root of the DOM tree | `document` |
| First element matching a CSS selector | `querySelector()` |
| Create element / text / add child | `createElement()` / `createTextNode()` / `appendChild()` |
| W3C-recommended way to handle events | `addEventListener()` |
| Stop a link from navigating | `event.preventDefault()` |
| Cancel form submission | `onsubmit="return validate()"` with `return false` |
| Change text without parsing HTML | `textContent` |

## Practice Exercises (solved)
**1. Identify the integration type.**

```html
<span onclick="alert('Hello');">Click</span>

<script src="code.js"></script>

<script>
  function greet() {
    alert('Hello');
  }
</script>
```

Line 1: inline (`onclick` attribute). Line 3: external `.js` linked with `src`. Lines 5-9: embedded code in `<script>`. Best for real projects: the external file.

**2. Explain the result.**

```javascript
let week = ['Monday', 'Tuesday', 'Wednesday'];
alert(week[1]);

let x = 80;
if (x >= 100) {
  alert('Greater than or equal to 100');
} else {
  alert('Less than 100');
}
```

`week[1]` shows "Tuesday" because indexes start at 0. `x = 80` does not meet `x >= 100`, so the `else` branch runs: "Less than 100".

**3. DOM and events.**

```javascript
window.addEventListener('load', function () {
  document.getElementById('button').addEventListener('click', change);
});
function change() {
  document.getElementById('message').textContent = 'Text changed';
}
```

`load` waits for the page and its resources. `getElementById()` finds the element. `addEventListener()` links `click` to `change`. `textContent` changes the text without treating it as HTML.

**4. Form validation.**

```javascript
function validate() {
  let value = document.getElementById('field').value;
  if (value.length == 0) {
    return false;
  }
  return true;
}
```

```html
<form onsubmit="return validate()">...</form>
```

`value` reads what the user typed, `length == 0` detects an empty field, `return false` cancels sending and `return true` allows it.

**5. What does this print?**

```javascript
for (let i = 1; i <= 5; i++) {
  if (i == 3) continue;
  if (i == 5) break;
  console.log(i);
}
```

`1`, `2`, `4`. At 3 it skips; at 5 it stops before printing.

## Exam Checklist
- Explain where JavaScript runs and what it cannot do alone (client vs server, interpreted vs compiled, AJAX).
- Tell apart inline, embedded and external JS; know `defer`, `async` and `'use strict'`.
- Use variables (`const`/`let`/`var`), operators, arrays, conditionals, loops, `try/catch/finally` and functions.
- Know the `window`, `navigator`, `screen`, `history`, `location` and `document` objects.
- Access, create, insert and remove DOM nodes.
- Understand `onclick`, `load`, `submit` and why `addEventListener()` is recommended.
- Validate required fields, numbers, email and dates with `return true/false`, and remember the server must validate too.

If you can explain the flow **event → function → DOM → result**, you have the practical core of the unit.

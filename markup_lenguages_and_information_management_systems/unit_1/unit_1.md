# Characteristics of Markup Languages

## Contents

- Markup languages
- Basic concepts
- Evolution
- Introduction to XML
- Namespaces

## Markup languages

A markup language adds marks (tags) to content. This lets you separate the parts of a document, say what each part means, and define how it should be displayed.

It is not a programming language.

Some examples: HTML, XML, Markdown...

```xml
<planetEarth>
    <age>4.5 billion years</age>
    <diameter unit="kilometers">12800</diameter>
</planetEarth>
```

Types of markup languages: presentational, procedural, descriptive (semantic), and lightweight markup languages (LML).

## Basic concepts

Main features: plain text, embedded markup, intuitive elements and versatility.

The 5 parts of a markup language: content, tags/marks, elements, attributes and metadata.

An empty element has no content.

Metadata can describe things like the author, the character set (charset) and a description.

## Evolution of markup languages

Most modern markup languages come from a common origin: SGML.
SGML is very powerful, but also very complex.

An SGML document has an SGML declaration, a DTD, the document instance and a parser.

HTML is the language of the web and is based on SGML.

XML is today the most widely used alternative to SGML. It is still powerful, but much less complex.

XML is extensible, descriptive, independent from presentation, interoperable, strict and open.

## Introduction to XML

The parts of an XML document are the prolog, the DOCTYPE declaration and the body.

XML has a set of minimum rules (well-formedness), and it also has special characters and entities.

Comments are written between `<!--` and `-->`.

Namespaces prevent conflicts when the same name means different things.

```xml
<earthdata
    xmlns:water="https://www.usgs.gov/water-science-school/science/how-much-water-there-earth"
    xmlns:wood="https://eu.usatoday.com/story/news/2015/09/02/earth-three-trillion-trees/71578324/">
</earthdata>
```

Example of namespaces with prefixes:

```xml
<earthdata
    xmlns:wtr="https://www.usgs.gov/water-science-school/science/how-much-water-there-earth"
    xmlns:wd="https://eu.usatoday.com/story/news/2015/09/02/earth-three-trillion-trees/71578324/">

    <wtr:water>
        <wtr:amount unit="liters">1.386 × 10²¹</wtr:amount>
    </wtr:water>

    <wd:wood>
        <wd:amount unit="trees">3 × 10¹²</wd:amount>
    </wd:wood>

</earthdata>
```

In this example, both elements are called "amount", but there is no conflict because each one belongs to a different namespace.

---

## Detailed Notes (from the class presentation)

### Block 1: Markup Languages
A markup language adds coding (marks/tags) to content to say which parts a document has, what each part means or how it should be shown.

```xml
<planetEarth>
    <age>4.5 billion years</age>
    <diameter unit="kilometers">12800</diameter>
</planetEarth>
```

The marks are not the main text: they are extra information so an application can interpret the text.

#### Markup language ≠ programming language

| Markup language | Programming language |
| :--- | :--- |
| Describes structure, presentation or meaning | Runs instructions and algorithms |
| No variables, logic or maths by itself | Variables, conditions, loops, functions |
| HTML, XML, Markdown | JavaScript, Python, PHP, Java |
| `<title>Unit 1</title>` | `if (grade >= 5) pass();` |

> A markup language *labels* information; a programming language *orders* actions.

#### Types

| Type | What it does | Examples |
| :--- | :--- | :--- |
| Presentational | Says how the text will look | Internal marks of Word, LibreOffice, OnlyOffice |
| Procedural | Tells the software what to do to display it | HTML, LaTeX |
| Descriptive / semantic | Describes text fragments without fixing presentation | SGML, XML |
| Lightweight (LML) | Simple markup, plain text, small | Markdown, reStructuredText, Textile |

#### Which one when

| Scenario | Choice | Why |
| :--- | :--- | :--- |
| Web page in a browser | HTML | Tags the browser understands |
| Data exchange between systems | XML | Structured and platform independent |
| Quick project docs | Markdown | Light, readable, easy to version |
| Technical doc with precise layout | LaTeX | Full control of the result |

#### General features
- **Plain text:** opened with any editor, portable.
- **Embedded marks:** the markup sits inside the content.
- **Intuitive elements:** documents adapted to each use.
- **Versatile:** web, books, formulas, graphics, syndication, data transfer.

---

### Block 2: Basic Concepts

| Concept | Meaning | Example |
| :--- | :--- | :--- |
| Content | The actual text/data | `Markup languages` |
| Tag / mark | Code added to the text | `<title>`, `</title>` |
| Element | Opening tag + content + closing tag | `<title>Markup languages</title>` |
| Attribute | Property inside a tag | `lang="en"` |
| Metadata | Data about other data | `<meta charset="utf-8">` |

#### Tags

| Tag | Form | Example |
| :--- | :--- | :--- |
| Opening | `<` ... `>` | `<p>` |
| Closing | `</` ... `>` | `</p>` |
| Empty | `<` ... `/>` | `<line/>` |

An empty element has no content (e.g. `<br>` in HTML).

#### Attributes rules
- Go inside the opening tag (or an empty tag), never in the closing tag.
- Written as `name="value"` or `name='value'`.
- Several attributes are separated by spaces; order doesn't matter.

```html
<html lang="en">
<meta charset="utf-8">
<meta name="author" content="Author name" />
<meta name="description" content="Page summary">
```

| Metadata | Use |
| :--- | :--- |
| `charset` | Character set |
| `author` | Author of the document |
| `description` | Summary of the page |

---

### Block 3: Evolution: SGML, HTML, XML

#### SGML: the common origin
SGML is a **metalanguage** (used to define other markup languages), an international non-proprietary standard to manage and exchange documents independently of hardware, software or OS.
- Descriptive coding.
- Introduces the concept of **document type**.
- Separates the document from how it's displayed.
- Problem: very powerful but very complex, so its general use was limited.

| SGML component | Function |
| :--- | :--- |
| SGML declaration | Characters, delimiters, syntax |
| DTD | Structure and grammar of the document |
| Document instance | The actual document (text + markup following the DTD) |
| Parser | Checks rules and validates the document |

#### HTML
Based on SGML but much simpler. Built to structure and show linked documents on the web with a limited set of tags.

| Pros | Limits |
| :--- | :--- |
| Simple, understood by browsers | Limited set of tags |
| Ideal for presenting info on the web | Old versions mixed structure and design |
| Helped the web grow | Not meant to store or process complex data |

> HTML **presents** data. XML **stores and transfers** data.

#### XML
A simpler alternative to SGML that keeps its power. A descriptive metalanguage that lets you create your own tags.

```xml
<invoice>
    <customer id="C102">Ana Pérez</customer>
    <amount currency="EUR">395.50</amount>
</invoice>
```

| Feature | Meaning |
| :--- | :--- |
| Extensible | Create your own tags and attributes |
| Descriptive | Describes the info, doesn't decide presentation |
| Structure separate from design | Easy to convert to other formats |
| Interoperable | Shares data between systems |
| Strict | The parser rejects badly formed documents |
| Open | Free to use, no licenses |

Uses: data exchange, storage, configuration, technical docs, app integration, MathML, RDF, XSL.

#### XML vs HTML

| XML | HTML |
| :--- | :--- |
| Metalanguage | Concrete markup language |
| Describes, stores, transfers data | Shows data in the browser |
| You create the tags | Predefined tags |
| Must close tags | Can be more permissive |
| Keeps whitespace | Doesn't keep whitespace the same way |
| Case-sensitive | Tags aren't case-sensitive |

#### XML vs SGML

| SGML | XML |
| :--- | :--- |
| Very complex | Simpler subset |
| Always requires validation | Introduces *well-formed* without requiring validation |
| Restricted use | Widely used |
| No HTML compatibility | Integrates with web technologies |

---

### Block 4: Introduction to XML

#### Parts of an XML document

| Part | Content | Example |
| :--- | :--- | :--- |
| Prolog | XML declaration | `<?xml version="1.0" encoding="utf-8"?>` |
| DOCTYPE (optional) | Document type, can link a DTD | `<!DOCTYPE book SYSTEM "book.dtd">` |
| Body | The data, in a hierarchy | `<book>...</book>` |

```xml
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE book SYSTEM "book.dtd">
<book>
    <title id="XML">Markup languages: XML</title>
    <author>Author name</author>
    <publisher>Publisher</publisher>
    <pages>270</pages>
</book>
```

`<book>` is the root; `<title>`, `<author>`, `<publisher>`, `<pages>` are children. In `<title id="XML">`, `title` is the element, `id` the attribute, `XML` the value.

#### Minimum rules

| Names | Structure |
| :--- | :--- |
| Can't start with a digit, a symbol or "xml" | Only one root element |
| Letters and digits; `-`, `_` and `.` allowed; no spaces or accents | Elements nested and closed in order |
| Case-sensitive | All text must be inside an element |

```xml
<a><b>Correct</b></a>      <!-- OK -->
<a><b>Wrong</a></b>        <!-- ERROR -->
```

Attributes: inside the opening tag, values in quotes, not repeated in the same element.

#### Entities

| Character | Entity |
| :--- | :--- |
| `<` | `&lt;` |
| `>` | `&gt;` |
| `&` | `&amp;` |
| `"` | `&quot;` |
| `'` | `&apos;` |

```xml
<text>3 &lt; 5 and 7 &gt; 2</text>
<company>Design &amp; Data</company>
```

#### Comments
`<!-- ... -->`, for humans, ignored by the parser. Never inside a tag or another comment.

```xml
<!-- This comment explains the data block -->
<student>
    <name>Ana</name>
</student>
```

#### Well-formed vs valid

| Well-formed | Valid |
| :--- | :--- |
| Follows XML syntax rules | Well-formed **and** follows a DTD or schema |
| One root, tags opened/closed correctly, attributes in quotes | Only allowed elements/attributes, right order and restrictions |

> Well-formed = doesn't break the syntax. Valid = also meets the structural contract.

---

### Block 5: Namespaces
The same name can mean different things (a country's *capital* vs financial *capital*). Namespaces give each vocabulary its own identity.

```xml
<earthdata
    xmlns:wtr="https://www.usgs.gov/water-science-school/science/how-much-water-there-earth"
    xmlns:wd="https://eu.usatoday.com/story/news/2015/09/02/earth-three-trillion-trees/71578324/">

    <wtr:water>
        <wtr:amount unit="liters">1.386 × 10²¹</wtr:amount>
    </wtr:water>

    <wd:wood>
        <wd:amount unit="trees">3 × 10¹²</wd:amount>
    </wd:wood>

</earthdata>
```

| Part | Meaning |
| :--- | :--- |
| `xmlns:prefix` | Declares a namespace and links a prefix to a URI |
| Prefix | Alias chosen by the author (not the real namespace) |
| URI | Unique identifier of the vocabulary (doesn't need to be a real web page) |

Both elements are called `amount`, but there's no conflict: each belongs to a different namespace. Namespaces identify vocabularies; they don't validate structure (that's DTD/XSD).

---

### Cheat Sheet

| Concept | Key point |
| :--- | :--- |
| Markup vs programming | Labels info vs runs actions |
| Types | Presentational, procedural, descriptive, lightweight |
| Tag vs element | `<p>` vs `<p>Text</p>` |
| SGML | Complex metalanguage, origin of HTML and XML |
| HTML vs XML | Presents data vs stores/transfers data |
| XML parts | Prolog, DOCTYPE, body |
| Entities | `&lt;` `&gt;` `&amp;` `&quot;` `&apos;` |
| Well-formed vs valid | Syntax OK vs syntax + DTD/XSD |
| Namespace | `xmlns:prefix="URI"` |

---

### Common Mistakes

| Mistake | Fix |
| :--- | :--- |
| Mixing up tag and element | Tag `<p>`; element `<p>Text</p>` |
| Saying XML presents web pages | XML describes, stores or transfers data |
| Forgetting XML is case-sensitive | `<Name>` ≠ `<name>` |
| Attributes without quotes | `id="A1"` |
| Two roots | Only one root element |
| Closing in the wrong order | Open A then B → close B then A |

---

### Exam Checklist
- [ ] Define markup language and tell it apart from a programming language and a metalanguage.
- [ ] Classify markup languages with examples and justify the type.
- [ ] Identify root, children, content, attributes and entities in an XML fragment.
- [ ] Explain SGML and its components.
- [ ] Compare XML/HTML and XML/SGML.
- [ ] Name the parts of an XML document.
- [ ] List the rules of a well-formed XML document.
- [ ] Explain well-formed vs valid.
- [ ] Explain what namespaces are for and how they're declared.

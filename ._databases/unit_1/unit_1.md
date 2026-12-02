# Information Storage Systems

## Contents

- Communication systems
- Information systems
- File systems
- Storage media
- Databases
- Database management systems

## Communication systems

As the amount of data and the demand for faster access kept growing, a better solution was needed.
Information systems were proposed as that solution.

## Information systems

An information system is a set of organized elements that relate to each other according to certain rules.

Basic functions: data gathering, data storage, data processing, and data elaboration and presentation.

Components of an information system: data, hardware, software and peopleware.

## File systems

A file is a set of organized and stored data, kept so it can be consulted or used later on.

Operations you can perform on a file: open, close, read, write, seek and eof (end of file).

Files can be classified by their storage format: plain text or binary.

Or by their internal organization: sequential, direct/random access, or indexed.

## Storage media

Data can be stored on many types of storage units. Here I only list permanent (non-volatile) storage: SSD, USB flash drives, SD and microSD cards, HDD, SSHD, floppy disks, CD, DVD, Blu-ray, magnetic tapes, etc.

## Databases

Databases are designed to be usable from any application or environment. What matters most is the stored information itself.
They focus on the data, not on the process.
They also aim to minimize redundancy.

Types of databases: hierarchical, network, relational, object-oriented, and object-relational.

## Database management systems

Characteristics of a DBMS:

- Data independence: the underlying data can change without having to modify the applications that use it.
- Minimal redundancy.
- Consistency.
- Security.
- Integrity.
- Makes it easier to create data backups.
- Manages concurrent access from multiple users and acts as a central control point to prevent inconsistencies in the database.

With a DBMS you can create and administer data structures, manipulate data, use recovery tools, make backups, and import and export data.

---

## Detailed Notes (from the class presentation)

### Communication systems
A communication system is a set of elements that allow information to be sent from one point to another.

- Data is a key asset for companies and society.
- Before computers, data was stored in files, drawers and folders.
- Computers cut the time needed to handle data and brought new tools to store and process it.
- Today a huge amount of information must be accessible from anywhere, fast and **organized**. That need led to **information systems**.

---

### Information systems
An information system (IS) is a set of elements related to each other in an orderly way, following certain rules.

#### Basic functions
1. Data gathering
2. Data storage
3. Data processing
4. Data elaboration and presentation

#### Components

| Component | What it is |
| :--- | :--- |
| Data | The information the system stores and manages |
| Hardware | Physical equipment used to manage the data |
| Software | Applications that manage the data |
| Human resources (peopleware) | The people who use the system |

---

### File systems
A **file** is a set of organized data stored to be consulted and used later.

#### File operations

| Operation | Meaning |
| :--- | :--- |
| `open` | Open the file |
| `close` | Close the file |
| `read` | Read data |
| `write` | Write data |
| `seek` | Move to a position |
| `eof` | End of file |

#### Types by storage format

| Plain (text) | Binary |
| :--- | :--- |
| Sequences of characters in an encoding (ASCII, Unicode...) | Information coded in binary for applications |
| Readable with a text editor (Notepad, vi) | Unreadable in a text editor |
| `.txt`, `.csv`, `.html` | Executables, `.docx`, `.pptx`, `.jpg`, `.mp3`, `.avi`, `.dll` |

#### Types by internal organization

| Organization | How it works | Pros / cons |
| :--- | :--- | :--- |
| **Sequential** | Data stored in physically contiguous positions; separator characters (e.g. `#`, `$`, `%`) mark fields and records | To reach a record you must read all previous ones |
| **Direct / random access** | Every record has fixed-size fields (e.g. 15 positions reserved for the name even if "Ruth" uses 4) | Direct jump to any record, faster, but the file gets much bigger |
| **Indexed** | One or more extra index files sort the key (e.g. NIF) and point to the line in the main file | Fast searches by key; usually uses pointers |

---

### Storage media
Permanent (non-volatile) storage: HDD, SSD, SSHD, USB flash drives, SD/microSD cards, floppy disks, CD, DVD, Blu-ray, magnetic tapes, etc.

---

### Databases
A database is a set of data organized so you can quickly get different types of information.

- A physical design valid for **all** applications of an organization.
- Focus on the **data**, not the process: storage is independent of the applications that use it.
- Redundancy is removed and sharing information between applications is easier.

#### Types (by how data is related)

| Model | Structure |
| :--- | :--- |
| Hierarchical | Tree |
| Network | Interconnected nodes (graph) |
| **Relational** | Entities and relationships between them, no fixed paths. The most widespread (Oracle, IBM, Microsoft, MySQL, SAP Sybase) |
| Object-oriented | Objects |
| Object-relational | Mix of relational and objects |

---

### Database management systems (DBMS)
A DBMS (SGBD in Spanish) is software that lets users process, describe, administer and retrieve the data stored in a database.

#### Characteristics

| Characteristic | Meaning |
| :--- | :--- |
| Independence | Change the schema without changing the applications that use it |
| Minimal redundancy | No repeated information |
| Consistency | Repeated data is updated everywhere at once |
| Security | Protects data from malicious users |
| Integrity | Guarantees the stored data is valid |
| Backup and recovery | Efficient backups of the data |
| Concurrency control | Many users at the same time without inconsistencies |

#### Tools
- Create and administer the physical storage structure.
- Manipulate data (insert, update, delete, query).
- Recovery tools.
- Backups.
- Import and export data.

---

### Cheat Sheet

| Concept | Key point |
| :--- | :--- |
| Information system | Data + hardware + software + people |
| IS functions | Gather, store, process, present |
| File operations | open, close, read, write, seek, eof |
| Plain vs binary | Readable in a text editor vs not |
| Sequential / direct / indexed | Read in order / fixed size records / index file with keys |
| Database | Centered on data, independent of applications |
| Most used model | Relational |
| DBMS | Software to define, manage and query a database |

---

### Exam Checklist
- [ ] Define communication system and information system.
- [ ] List the 4 functions and 4 components of an IS.
- [ ] List the file operations.
- [ ] Classify files as plain or binary, with examples.
- [ ] Explain sequential, direct access and indexed files, with pros and cons.
- [ ] Explain why databases replaced file systems.
- [ ] Name the database models and which one is the most used.
- [ ] Define DBMS and list its characteristics and tools.

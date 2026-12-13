# RepoTree

### A Lightweight Java Directory Tree Generator

RepoTree is a command-line application built in Java that scans a local directory and generates a clean, readable tree representation of its files and folders.

It helps developers quickly understand the structure of unfamiliar projects and repositories without manually navigating through multiple directories.

---

## Overview

Understanding a project's directory structure is often the first step when exploring an unfamiliar codebase.

RepoTree simplifies this process by scanning the provided directory, organizing its contents into a hierarchical tree, and displaying the structure directly in the terminal.

### Example Output

```text
Enter directory path: C:\Users\hp\Desktop\sorting_practice

sorting_practice
├── src [DIR]
│   ├── algorithms [DIR]
│   │   ├── BubbleSort.java [FILE]
│   │   └── QuickSort.java [FILE]
│   └── Main.java [FILE]
├── README.md [FILE]
└── .gitignore [FILE]
```

*Illustrative example of the expected output.*

---

## Features

- **Directory Scanning:** Reads the contents of a specified directory.
- **Hierarchical Representation:** Organizes files and folders into a parent-child tree structure.
- **Tree Visualization:** Displays directories and files using readable tree connectors.
- **Path Tracking:** Maintains directory nodes mapped to their corresponding filesystem paths.
- **Recursive Traversal:** Displays nested directories through recursive processing.
- **Command-Line Input:** Accepts a directory path through command-line arguments or interactive input.
- **Input Validation:** Checks whether the provided path exists and points to a directory.

---

## Project Architecture

RepoTree follows a modular object-oriented architecture. Each class has a separate responsibility, making the application easier to understand, maintain, and extend.

### Project Structure

```text
RepoTree/
│
├── src/
│   ├── core/
│   │   ├── FileNode.java
│   │   └── FolderTree.java
│   │
│   ├── main/
│   │   └── Main.java
│   │
│   └── util/
│       ├── GenerateFolderTree.java
│       └── MantainedPaths.java
│
├── .gitignore
└── README.md
```

### Core Components

| Class | Responsibility |
|---|---|
| `FileNode` | Represents a file or directory as a node in the tree. Stores its name, path, type, and child nodes. |
| `FolderTree` | Manages the root node, parent-child relationships, and tree visualization. |
| `GenerateFolderTree` | Scans the filesystem and constructs the directory tree. |
| `MantainedPaths` | Maintains a mapping between directory paths and their corresponding nodes using a HashMap. |
| `Main` | Handles user input, path validation, and application execution. |

---

## How It Works

The application follows a structured process to convert a filesystem directory into a hierarchical tree.

### Execution Flow

```text
       User Input
           |
           v
     Path Validation
           |
           v
    Filesystem Scanning
           |
           v
     FileNode Creation
           |
           v
   FolderTree Construction
           |
           v
    Parent-Child Mapping
           |
           v
    Recursive Tree Display
           |
           v
       Final Output
```

### Processing Steps

1. **Input:** The application receives a directory path through command-line arguments or prompts the user.
2. **Validation:** The path is checked to ensure that it exists and represents a directory.
3. **Scanning:** Java NIO's `Files.walk()` traverses the directory structure.
4. **Node Creation:** Each discovered file or directory is represented by a `FileNode` object.
5. **Tree Construction:** Nodes are connected through parent-child relationships using `FolderTree`.
6. **Path Mapping:** Directory paths are maintained in a `HashMap` to locate parent directory nodes efficiently.
7. **Display:** The completed structure is printed recursively using tree connectors.

---

## Data Structures & Concepts

The project demonstrates practical applications of fundamental data structures and object-oriented programming concepts.

| Data Structure / Concept | Application |
|---|---|
| Tree | Represents the hierarchical filesystem structure. |
| ArrayList | Stores child nodes of directories. |
| HashMap | Maps directory paths to their corresponding directory nodes. |
| Recursion | Displays nested directories and their contents. |
| Java NIO | Provides filesystem traversal and path handling. |
| Encapsulation | Controls access to node properties and tree operations. |
| Object-Oriented Programming | Separates responsibilities across dedicated classes. |

---

## Technologies Used

- **Programming Language:** Java
- **Filesystem API:** Java NIO (`java.nio.file`)
- **Collections Framework:** ArrayList, HashMap
- **Core Concepts:** Trees, Recursion, OOP, Filesystem Traversal

---

## Getting Started

### Prerequisites

- Java Development Kit (JDK)
- IntelliJ IDEA or another Java IDE (optional)

### Installation

**1. Clone the repository**

```bash
git clone https://github.com/MuhammadMuneebMubashar/RepoTree.git
```

**2. Open the project**

Open the cloned project directory in IntelliJ IDEA or your preferred Java IDE.

**3. Run the application**

Locate and run `Main.java`.

**4. Enter a directory path**

Provide the absolute path of the directory you want to visualize.

You can also pass the directory path as a command-line argument.

---

## Example Use Cases

- Exploring unfamiliar project structures.
- Understanding directory organization before reading source code.
- Visualizing nested folders and files.
- Getting a quick overview of local repositories.
- Practicing tree data structures and filesystem operations.

---

## Future Improvements

Potential enhancements for future versions:

- Configurable directory depth.
- File and directory filtering.
- Sorting options for displayed entries.
- Exporting directory trees to text files.
- Excluding selected folders and files.
- Additional output formatting options.

---

## Author

**Muhammad Muneeb Mubashar**

BS Software Engineering Student | Java Developer | Aspiring AI Engineer

- GitHub: [@MuhammadMuneebMubashar](https://github.com/MuhammadMuneebMubashar)

---

## License

This project is open-source. A license can be added to specify the terms under which others may use, modify, and distribute the project.
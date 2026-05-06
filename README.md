# Library Management System - Java OOPs Project

## Overview
Console-based Library Management System demonstrating core Java and OOPs concepts. Built for placement preparation and resume showcase.

## Key Features
- Add/Search Books by ID, Title, or Author
- Register Members with max 3 book limit
- Issue & Return books with real-time status update
- Exception handling for invalid operations
- Uses Java Collections: HashMap, ArrayList, Streams

## OOPs Concepts Demonstrated
| Concept | Implementation |
| --- | --- |
| **Encapsulation** | Private fields + getters/setters in Book, Member classes |
| **Inheritance** | Custom exceptions extend Exception class |
| **Polymorphism** | Method overriding: toString() in all classes |
| **Abstraction** | Library service hides complex issue/return logic from Main |

## Tech Stack
- **Language**: Java 17
- **Concepts**: OOPs, Collections Framework, Exception Handling, Streams API
- **Tools**: VS Code / IntelliJ, Git

## How to Run
```bash
javac com/library/**/*.java
java com.library.Main
```

## Future Enhancements
1. Add JDBC + MySQL for persistent storage
2. Build REST API using Spring Boot
3. Create Swing/JavaFX GUI

## For Resume
**Library Management System** | Java, OOPs, Collections | [GitHub Link]  
• Designed console-based system using 4 OOPs pillars: Encapsulation, Inheritance, Polymorphism, Abstraction  
• Implemented CRUD operations with HashMap for O(1) search and custom exceptions for error handling  
• Applied Java 8 Streams for filtering books by author; managed member book limit with business logic

# Student Record Management System  
### (File Handling, Collections, Comparator, Iterator, RandomAccessFile)

---

## Overview

This project implements a **Student Record Management System** with **persistent storage** using Java File Handling and the Java Collections Framework. The application reads student data from a file at startup, allows full record management during runtime, and saves all updated records back to the file when exiting.

The system demonstrates several core Java concepts, including:

- File Handling (FileReader, FileWriter, BufferedReader, BufferedWriter)
- Working with File Attributes (File class)
- Random file-based access using **RandomAccessFile**
- Persistent storage in `students.txt`
- Java Collections (ArrayList or HashMap)
- Sorting using **Comparator**
- Iteration using **Iterator**
- CRUD operations on student records

---

## Features

### Persistent Storage  
- Reads records from `students.txt` at application start.  
- Saves updated student records back to the same file on exit.  
- Ensures no data is lost between runs.

### Collection-Based Student Management  
- Uses **ArrayList** or **HashMap** to efficiently store student objects.  
- Allows fast searching, editing, and removal of records.

### Sorting Using Comparator  
- Sorts students based on marks, names, or roll numbers using custom Comparator implementations.

### Iterator Support  
- Displays student data using an **Iterator**, demonstrating traversal of collection objects.

### File Attributes (File Class)  
- Displays file size, permissions, absolute path, last modified time, etc.

### Random Access Reading  
- Uses **RandomAccessFile** to jump to specific file positions.  
- Demonstrates random read operations for understanding low-level file access.

### Operations Supported  
- Add new student  
- View all students  
- Sort by marks  
- Read specific record positions  
- Save data to file  
- Auto-load data from file  
- Display file properties  

---

## Project Structure
## StudentRecordManagementSystem
- ├── Student.java
- ├── StudentComparator.java
- ├── StudentManager.java
- ├── FileUtility.java
- ├── RandomAccessReader.java
- ├── Main.java
- └── students.txt

---

## Author

**Name:** Aditya Chouhan  
**Roll No:** 2401830001  
**Course:** B.Sc (H) Cybersecurity  

---

## Notes

- The project demonstrates both **sequential** and **random** file access.  
- The system is fully console-based for simplicity and clarity.  
- Sorting behavior can be extended using additional Comparator classes.  

---


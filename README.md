📘 Java Programming Lab – Complete Assignment Series
Assignments 1 to 5 | OOP • Inheritance • Exception Handling • Collections • File Handling • Capstone

This repository contains all five Java programming assignments completed as part of the Java Lab Manual for the semester.
Each assignment progressively builds your understanding of Object-Oriented Programming, exception handling, file handling, multithreading, and the Java Collections Framework.


Java Programming Lab Manual

📂 Assignment Overview
✅ Assignment 1 — Student Class Design & Basic Operations

A foundational program that introduces class design and object manipulation.
The system allows adding student details, displaying them, and computing grades.

Skills Demonstrated

Class creation (Student)

Attributes (roll number, name, course, marks, grade)

Methods: input, display, grade calculation

Simple menu-driven structure

OOP fundamentals

✅ Assignment 2 — Inheritance, Interfaces & Modular Design

Enhanced student management using inheritance and interfaces.

Implemented Features

Abstract Person class (name, email)

Student class extends Person

RecordActions interface implemented by StudentManager

Method overloading and overriding

Duplicate roll-number handling

CRUD operations (Add, Update, Delete, Search)

Concepts Used

Abstraction

Inheritance

Interfaces

Polymorphism

Modular code design

✅ Assignment 3 — Exception Handling, Multithreading & Wrapper Classes

A safe and responsive Student Management System with robust error handling.

Implemented Features

Custom exception: StudentNotFoundException

try-catch-finally, throw, throws

Input validation (empty fields, invalid marks, non-numeric input)

Loader animation using multithreading

Use of Integer / Double (wrapper classes)

Autoboxing & unboxing

Improved update/search/delete logic

Concepts Used

Built-in exceptions

Custom checked exceptions

Runnable threads

Wrapper classes

Defensive programming

✅ Assignment 4 — File Handling & Collections

A persistent Student Management System using Collections + File I/O.

Core Features

Load students from students.txt at startup

Save all records back on exit

Use of ArrayList<Student>

Sorting via Comparator

Display using Iterator

File metadata using File class

Random reading using RandomAccessFile

Concepts Used

File I/O (BufferedReader/Writer)

Collections Framework

Comparator sorting

Random access

File class attributes (size, last modified, path)

✅ Assignment 5 — Capstone Project: Advanced Student Record System

A consolidated, production-ready system using all concepts learned so far.

Full Feature Set

Add / Update / Delete / Search / View students

Persistent storage (students.txt)

Multithreading (loader during add/save)

Exception handling (built-in + custom)

Sorting by marks (descending)

OOP architecture with:

Abstract class Person

Student class extending Person

RecordActions interface

StudentManager implementing interface

Technologies Used

Abstraction, inheritance, interfaces

Collections

File handling

Multithreading

Exception handling

🛠 How to Run
Compile
javac FileName.java

Run
java FileName

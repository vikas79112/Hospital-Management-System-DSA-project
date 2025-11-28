---

# 🏥 Hospital Management System — DSA Implementation (Java)

A lightweight, console-based Hospital Management System implemented **purely with Data Structures & Algorithms**, *not* built-in collections.
This project showcases practical DSA application using **Linked List**, **Binary Search Tree (BST)**, and **Min-Heap Priority Queue**.

---

## 🚀 Features

### 👤 Patients — Custom Linked List

* Add new patient
* Delete patient by ID
* Search patient by ID
* Traverse and list all patients
* Under the hood: **manual Node implementation + pointer handling**

### 🩺 Doctors — Binary Search Tree (BST)

* Insert new doctor nodes
* Search doctor by ID
* Inorder traversal to list doctors in sorted order
* Demonstrates **tree recursion + BST insertion/search**

### 📅 Appointments — Min-Heap (Priority Queue)

* Schedule appointments using date priority
* Earliest upcoming appointment stays at the top
* Built on **min-heap logic (via PriorityQueue + Comparable)**

---

## 🧠 Data Structures Used

| Entity      | Data Structure           | Why                                                     |
| ----------- | ------------------------ | ------------------------------------------------------- |
| Patient     | Custom Linked List       | Demonstrates pointer operations and node traversal      |
| Doctor      | Binary Search Tree (BST) | Efficient search + sorted data without built-in sorting |
| Appointment | Min-Heap                 | Natural priority ordering by earliest date              |

---

## 🧮 Time Complexity

### 🔹 Linked List

| Operation | Complexity |
| --------- | ---------- |
| Insert    | O(n)       |
| Search    | O(n)       |
| Delete    | O(n)       |
| Traverse  | O(n)       |

### 🔹 Binary Search Tree

| Operation         | Average  | Worst |
| ----------------- | -------- | ----- |
| Insert            | O(log n) | O(n)  |
| Search            | O(log n) | O(n)  |
| Inorder traversal | O(n)     | O(n)  |

### 🔹 Min-Heap

| Operation     | Complexity |
| ------------- | ---------- |
| Insert        | O(log n)   |
| Peek smallest | O(1)       |
| Traverse      | O(n)       |

---

## 📂 Project Structure

```
 hospitalManagementSystem/
    ├── Main.java
    ├── Patient.java
    ├── PatientList.java
    ├── Doctor.java
    ├── DoctorBST.java
    ├── Appointment.java
    └── AppointmentMinHeap.java
```

---

## ▶️ How to Run

### **Compile**

From the `src` directory:

```bash
javac hospitalManagementSystem/*.java
```

### **Run**

```bash
java hospitalManagementSystem.Main
```

---

## 🎯 What This Project Demonstrates

* Real-world use of **custom DSA implementations**
* Understanding of recursion, node manipulation, and priority queues
* Clean object-oriented design
* Ability to build a complete system without relying on Java’s built-in collections
* Command-line application development

---

## ⭐ Possible Future Enhancements

* Convert to **AVL or Red-Black Tree** to guarantee O(log n)
* Persist data using file I/O or a database
* Add update/edit features
* Build a Swing/JavaFX GUI
* Convert into a Spring Boot REST API

---

## 📌 Author

**Vikas Kumar**
 DSA Enthusiast

---

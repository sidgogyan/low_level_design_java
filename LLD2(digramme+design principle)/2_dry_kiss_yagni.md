## 🧠 DRY Principle (Don't Repeat Yourself)

### ✅ Definition:
**DRY** stands for **Don't Repeat Yourself**.  
It is a software development principle that states:

> **"Do not write the same code or logic more than once."**

---

### 📌 Purpose:
- Avoid code duplication
- Improve maintainability
- Reduce bugs and inconsistencies

---

### ✅ Good Example:
```java
// Instead of repeating logic in multiple places
double calculateArea(double radius) {
    return Math.PI * radius * radius;
}

```

---

### ❌ Bad Example:
```java

double area1 = 3.14 * r1 * r1;
double area2 = 3.14 * r2 * r2;
// Hardcoded, repetitive — violates DRY


```


## 🧠 KISS Principle (Keep It Simple, Stupid)

**Definition:**  
KISS stands for **"Keep It Simple, Stupid."**  
It means:

> **"Design and write code in the simplest way possible."**

---

### 📌 Purpose:
- Make code easy to read, understand, and maintain  
- Avoid unnecessary complexity

---


### ✅ Good Example:
```java
// Simple and readable
boolean isEven(int n) {
    return n % 2 == 0;
}

```

---

### ❌ Bad Example:
```java

// Over-engineered logic just to check if a number is even
boolean isEven(int n) {
    return (Math.pow(n % 2, 2) - 1) == -1;
}


```


## 🧠 YAGNI Principle (You Aren't Gonna Need It)

**Definition:**  
**YAGNI** stands for **"You Aren’t Gonna Need It."**  
It means:

> **"Don't add functionality until it's necessary."**

---

### 🎯 Goal:
- Avoid writing code **for future use** that may never be needed  
- Keep the codebase clean and focused  
- Reduce development and maintenance overhead

---

### ✅ Good Example:
```java
class ReportGenerator {
    public void generatePDF() {
        // actual implementation
    }
}


```

---

### ❌ Bad Example:
```java

class ReportGenerator {
    public void generatePDF() {
        // actual implementation
    }

    public void generateExcel() {
        // Might be needed in future
    }

    public void generateCSV() {
        // Not needed yet, but just in case...
    }
}


```
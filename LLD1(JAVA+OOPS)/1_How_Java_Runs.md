### Java:-

1. java is object orianted platform independed langauge
2. java is portable (wora) WRITE ONCE AND RUN ANYWHERE.


### HOW JAVA WORKS INTERNALLY:-

```
 Java Source Code (.java)
        |
        |  (Compiled by javac)
        v
Bytecode (.class)
        |
        |  (Executed by JVM)
        v
Java Virtual Machine (JVM)
        |
        |  (Converts bytecode to machine code)
        v
Machine Code (Native OS Code)
        |
        v
Program Runs

```


### 🧩 Java Components

##### 1. JDK (Java Development Kit):
Includes JRE + development tools like javac, java, compiler,debugger etc. (Used for development)

##### 2. JRE (Java Runtime Environment):
Contains JVM + libraries required to run Java programs (but not to compile).

##### 3. JVM (Java Virtual Machine):
Executes bytecode and makes Java platform-independent.


### 📦 Java Editions (One-liners)

##### 1. JSE (Java Standard Edition):
For desktop and core applications (e.g., java.lang, java.util).

##### 2. JEE (Java Enterprise Edition):
For enterprise apps like web, REST APIs, EJBs, Servlets (now Jakarta EE).

##### 3. JME (Java Micro Edition):
For embedded and mobile devices (lightweight Java).


### ❓ Why only one public class per Java file?
✅ Because the JVM invokes the main method using the class name, and Java requires the file name to match the name of the public class for consistent loading.

##### 🧠 What if there are multiple public classes? 
jvm will confuse which class i need to trigerred.
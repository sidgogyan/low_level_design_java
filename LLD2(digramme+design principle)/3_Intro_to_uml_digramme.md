### ✅ What is UML?

UML (Unified Modeling Language) is a standard way to visualize the design of a software system.

### ✅ Types Of Uml Digramme

#### 1. 🧱 Structural Diagrams

> Focus on How The Codebase is Structured. (classes, components, structure).


| Diagram Type               | Purpose                                   | Example                  |
|----------------------------|-------------------------------------------|--------------------------|
| **Class Diagram**          | Shows classes and their relationships     | User, Admin, Product     |
| **Object Diagram**         | Snapshot of objects and values at runtime | user1:User, admin1:Admin |
| **Component Diagram**      | Shows system components/modules           | Auth Module, DB Module   |
| **Deployment Diagram**     | Shows hardware and software mapping       | Server, Database         |
| **Package Diagram**        | Organizes related classes/interfaces      | `com.user.*`             |
| **Composite Structure Diagram** | Internal structure of a class       | Ports and internal parts |

### 2. ⚙️ Behavioral Diagrams

> Focus on How the features work and how the system work and reperstanted diff features supported.


| Diagram Type                  | Purpose                                      | Example                          |
|------------------------------|----------------------------------------------|----------------------------------|
| **Use Case Diagram**         | Shows interactions between users and system  | Login, Register, Checkout        |
| **Sequence Diagram**         | Shows object interactions over time          | Login sequence: User → Auth      |
| **Activity Diagram**         | Workflow or business logic                   | Order processing steps           |
| **State Diagram**            | State transitions of an object               | Order state: New → Shipped       |
| **Communication Diagram**    | Object interactions and message flow         | Chat app message flow            |
| **Timing Diagram**           | Time-based behavior changes                  | Sensor data logging              |
| **Interaction Overview Diagram** | Combines activity + sequence           | Login → Validate → Dashboard     |



### ✅  Class Digramme:-

1. Class Digramme repersent differnet enitites in the software system.

    1. class 
    2. Abstract class
    3. interface
    4. enums

2. it also repersent relationship between classes and entities.

    1. who implements Interface

    2. who extends class

    3. having an attribute of another class.


3. ok so syntex for class,interface,abstract class and enum is in image

    1. Access Modifier :-(public = + , private = -, protacted = #)

    2. static means underline below attribute and method

    3. in interface no need to use access modifier as it defualt public

    4. abstract will written in italic 


    ![image](./images/image1.png)


4. relationship between classes

      ![image](./images/image2.png)

      ![image](./images/image3.png)



### ✅  Use Case Digramme:-

1. Use Case digramme repersents about the actions and features of software system and who is using that features.

2. It has 5 components

    1. system boundry: all features will come inside this and no 3rd party features.

    2. usecases: this is repersents core features like login and raise HR.

    3. Actors:- who is using a particuler features.

    4. Includes:- if parent features has subfeatures like to do checkout we need to pay and add address.
    parent to child arrow.

    5. Extends:- if multiple way to implement the features. child to parent arrow.

        ![image](./images/image4.png)
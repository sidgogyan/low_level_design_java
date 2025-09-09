### ✅ Class in Java:

1. A class in Java is a blueprint or template for creating objects. 
2. It defines properties (fields) and behaviors (methods) that the objects will have.

### Some Important Point for Java Classes:-

1. java class can only be Public and default. it cannot be private,protacted (Nested class can be).
   1. let suppose class is private :- if class is private then we cannot access this anywhere not even other class in same package.

    ```
      // ❌ Compile-time error
        private class MyClass { }

    ```

    2. now class is protacted:- if class is protacted
    then But top-level classes can't be subclasses unless they're accessible, so protected makes no sense here either.

    ```
        // ❌ Compile-time error
        protected class MyClass { }


       // it should be accessible to make it child class
        public class Main extends myclass{

        }

    ```

2. A top-level class cannot be static because static means it belongs to an enclosing class, and a top-level class doesn't have an enclosing class.

```
// ❌ Invalid in Java
static class MyClass {
    // Error: modifier 'static' is only allowed in inner classes
}

```

### ✅ Concrete Class:-

1. A concrete class is a class which object we can create.

2. all functions have their implementaion.


### ✅ Abstract Class:-

1. An abstract class is use to achive 0-100% abstraction.

2. abstract class object cannot be create as it has abstract method.

3. abstarct class can have both abstract and normal method.

4. abstract class can have constructor and using super keyword we can call it.

5. abstract class can extends by another abstarct class but when concrete class come it should override all the abstract method of all the parents in hararicy.

```
// Abstract base class
abstract class Animal {
    String name;

    // Constructor
    public Animal(String name) {
        this.name = name;
        System.out.println("Animal constructor called with name = " + name);
    }

    // Abstract method
    abstract void sound();
}

// Abstract class extending another abstract class
abstract class Mammal extends Animal {

    // Constructor using super
    public Mammal(String name) {
        super(name);  // Calls Animal constructor
        System.out.println("Mammal constructor called");
    }

    // Additional abstract method
    abstract void walk();
}

// Concrete class
class Dog extends Mammal {

    public Dog(String name) {
        super(name);  // Calls Mammal constructor
        System.out.println("Dog constructor called");
    }

    @Override
    void sound() {
        System.out.println(name + " says: Woof!");
    }

    @Override
    void walk() {
        System.out.println(name + " is walking on 4 legs.");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        // You can't create object of Animal or Mammal (they're abstract)
        Dog dog = new Dog("Buddy");

        dog.sound();  // Buddy says: Woof!
        dog.walk();   // Buddy is walking on 4 legs.
    }
}


```

### ✅ Super Class and Sub Class:-

1. if A class extends by B and A is a super class of B and B is sub class of A.

2. if a class not extends any other class it's implictly extends object class in java.





### ✅ Pojo Class:-

1. pojo class stands for plain old java object.

2. this is a class without any restriction.

3. no annotation should applied like @entity @controller

4. it should not inherit any other user defined class.

5. it should be public

6. it has variable and getter and setter

7. it has public defualt constructor.

8. generally used to map user request to the controller.


```
public class Person {
    private String name;
    int age;
    // any other also (protacted,public)

    public Person() {} // No-arg constructor


    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}


```


### ✅ Final Class:-

1. A final class in Java is a class that cannot be inherited. Once a class is declared final, no other class can extend it.

2. final class cannot be abstract bcz if it will be abastract then it should be extends by another class to override method but final class cannot be extends by another class.

```
public final class MyClass {
    private int value;

    public MyClass(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}


public class AnotherClass extends MyClass { // ❌ Compile-time Error
}


```



### ✅ Singalton Class:-

1. only one object can be create throught the project and can be accessible globally.

2. example of singalton class Logger ,Db Connections

3. Eager Loading:- issue with eager loading is memory overhead and startup of application time is high.

```
public final class Singleton {

    // 🔒 Step 1: Create the instance eagerly
    private static final Singleton instance = new Singleton();

    // 🔒 Step 2: Private constructor to prevent instantiation
    private Singleton() {
        System.out.println("Singleton instance created.");
    }

    // ✅ Step 3: Public method to provide access
    public static Singleton getInstance() {
        return instance;
    }
}

```

4. method synchronization :- in method synchronization even object is created then also other thread need to wait.

```
public class Singleton {

    private static Singleton instance;

    // Private constructor to prevent instantiation
    private Singleton() {
        System.out.println("Singleton instance created.");
    }

    // Synchronized method for lazy initialization (thread-safe)
    public static synchronized Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}


```

5. double check locking:- this is good but we need to understand how memory work so we have multi core cpu which have l1 caching if we not use valtile each code first check in cache if not each core create new instance but with volatile each core read and write data from primary memory not from cache. 
it is not reading from cache so it is little bit slow but good solution.
```
public class Singleton {

    // Step 1: Declare the instance volatile
    private static volatile Singleton instance;

    // Step 2: Private constructor to prevent instantiation
    private Singleton() {
        System.out.println("Singleton instance created.");
    }

    // Step 3: Provide a global access method with double-checked locking
    public static Singleton getInstance() {
        if (instance == null) { // First check (no locking)
            synchronized (Singleton.class) {
                if (instance == null) { // Second check (with lock)
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}


```

6. Bill Pugh Solution:- we can create nested private static class with eager loading so it will not initaiate once programme start. it is static also so create only once.

```
public class Singleton {

    // Step 1: Private constructor
    private Singleton() {
        System.out.println("Singleton instance created.");
    }

    // Step 2: Static inner class - loaded only when getInstance() is called
    private static class SingletonHelper {
        private static final Singleton INSTANCE = new Singleton();
    }

    // Step 3: Global access method
    public static Singleton getInstance() {
        return SingletonHelper.INSTANCE;
    }
}


```

7. enum :-

```
enum DBConnection{
    INSTANCE
}
```


### ✅ Immutable Class:-
1. we cannot change the value of object once it is created.

2. class is final so no once can inherit that.

3. all member should be private.

4. no setter method provided.

5. getter method should return copy not the exject member.

6. example String,Wrapper

```
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public final class Employee {

    private final int id;
    private final String name;
    private final List<String> skills;

    // Constructor - Deep copies the List to ensure immutability
    public Employee(int id, String name, List<String> skills) {
        this.id = id;
        this.name = name;
        this.skills = new ArrayList<>(skills);  // Defensive copy
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // Return an unmodifiable copy to prevent mutation
    public List<String> getSkills() {
        return new ArrayList<String>(skills);
    }
}


```

### ✅ Nested Class:-

1. A class within another class called nested class.

2. it will act as class varible of outer class so scope will be same as outer class.

2. there are many nested class type:-

    - ##### static nested class
    - ##### Non static nested class/inner class
        - ###### Local Inner Class
        - ###### Member Inner Class
        - ###### Anaynomus Inner Class


#### 1. Static Nested Class:-

1. Static Nested class can access only static variable of outer class.

```
public class Outer {

    static int outerStaticVar = 10;
    int outerInstanceVar = 20; // ❌ Not accessible in static inner class

    static class Inner {
        int intVal = 5;               // primitive
        String strVal = "Hello";      // reference
        static String staticVal = "Static Member";

        void display() {
            System.out.println("intVal: " + intVal);
            System.out.println("strVal: " + strVal);
            System.out.println("outerStaticVar: " + outerStaticVar); // ✅ Allowed
        }

        static void staticMethod() {
            System.out.println("Inside static method of Inner class.");
            System.out.println("StaticVal: " + staticVal);
        }
    }

    public static void main(String[] args) {
        // Create static inner class object
        Outer.Inner obj = new Outer.Inner();
        obj.display();

        // Call static method of static inner class
        Outer.Inner.staticMethod();
    }
}

```

2. it can be public,defualt protacted and private


```
public class Outer {

    // public static inner class
    public static class PublicInner {
        public void show() {
            System.out.println("Public Inner");
        }
    }

    // private static inner class
    private static class PrivateInner {
        public void show() {
            System.out.println("Private Inner");
        }
    }

    // protected static inner class
    protected static class ProtectedInner {
        public void show() {
            System.out.println("Protected Inner");
        }
    }

    // default (package-private) static inner class
    static class DefaultInner {
        public void show() {
            System.out.println("Default Inner");
        }
    }

    // Method to access private inner class (from within outer)
    public static void callPrivateInner() {
        PrivateInner obj = new PrivateInner();
        obj.show();
    }
}


```

call from same package:-

```
public class Main {
    public static void main(String[] args) {

        // ✅ public class
        Outer.PublicInner pub = new Outer.PublicInner();
        pub.show(); // OK

        // ✅ protected class (only if same package or subclass)
        Outer.ProtectedInner prot = new Outer.ProtectedInner();
        prot.show(); // OK if same package

        // ✅ default/package-private (only if in same package)
        Outer.DefaultInner def = new Outer.DefaultInner();
        def.show(); // OK if same package

        // ❌ private class - Not accessible here
        // Outer.PrivateInner pri = new Outer.PrivateInner(); // ❌ Compile error

        // ✅ Access private class via public method inside Outer
        Outer.callPrivateInner(); // OK
    }
}


```

call from another package but subclass:-

```
public class Main extends Outer {
    public static void main(String[] args) {

        // ✅ public class
        Outer.PublicInner pub = new Outer.PublicInner();
        pub.show(); // OK

        // ✅ protected class (only if same package or subclass)
        Outer.ProtectedInner prot = new Outer.ProtectedInner();
        prot.show(); // OK if same package

        //  ❌ default/package-private (only if in same package)
        Outer.DefaultInner def = new Outer.DefaultInner();
        def.show(); // OK if same package      //❌ compile error
  
        // ❌ private class - Not accessible here
        // Outer.PrivateInner pri = new Outer.PrivateInner(); // ❌ Compile error

        // ✅ Access private class via public method inside Outer
        Outer.callPrivateInner(); // OK
    }
}


```


call from another package but not subclass:-


```
public class Main extends Outer {
    public static void main(String[] args) {

        // ✅ public class
        Outer.PublicInner pub = new Outer.PublicInner();
        pub.show(); // OK

        // ❌ protected class (only if same package or subclass)
        Outer.ProtectedInner prot = new Outer.ProtectedInner();
        prot.show(); // OK if same package   //❌ compile error

        //  ❌ default/package-private (only if in same package)
        Outer.DefaultInner def = new Outer.DefaultInner();
        def.show(); // OK if same package      //❌ compile error
  
        // ❌ private class - Not accessible here
        // Outer.PrivateInner pri = new Outer.PrivateInner(); // ❌ Compile error

        // ✅ Access private class via public method inside Outer
        Outer.callPrivateInner(); // OK
    }
}


```

3. if outer is defulat we can not inititate this outside the package.


4. 
| Outer Class Modifier | Inner Static Class Modifier | Accessible Outside Package? | Notes                                                                 |
|----------------------|-----------------------------|-----------------------------|-----------------------------------------------------------------------|
| public               | public                      | ✅ Yes                      | Fully accessible anywhere                                             |
| public               | protected                   | ✅ Yes                      | Accessible because outer is public                                   |
| public               | default (no modifier)       | ✅ Yes                      | Accessible because outer is public                                   |
| public               | private                     | ❌ No                       | Only accessible inside the outer class                               |
| default              | public                      | ❌ No                       | Outer class not accessible outside package                           |
| default              | protected                   | ❌ No                       | Outer class not accessible; `protected` has no meaning here          |
| default              | default                     | ❌ No                       | Both outer and inner are package-private                             |
| default              | private                     | ❌ No                       | Only accessible inside the outer class                               |



#### 2.  Non Static Nested Class / Inner Class:-

1. this can access instance and static variable both




### ✅ Enum Class:-

1. Enum class is used to create constants and each variable is explicitly constant in enum class.(static final).

2. we cannot create object of enum class bcz once it's convert in bytecode it generate a private constructor.

3. it cannot extends other class bcz it's extends JAVA.LANG.ENUM implicilty

4. it can implement interface

5. no other class extends enum class

6. it can have abstract method but all constants should override this...



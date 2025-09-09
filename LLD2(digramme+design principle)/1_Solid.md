
### Design Principle :-

- Priniciple Means Rules and GuideLine.

- What we are Desiging ? Software

- Design principles are fundamental guidelines or best practices used to create clean, efficient, and maintainable software systems.

### What all Are Properties of Good software :-

1. Extensible

2. Moduler

3. Reusable

4. easly testable

5. Readable

6. maintainable

7. Robust


### Design A Bird :-

> Requirement : - Design a software system which stored info about bird and their behaviour.


!["Version1"](images/image5.png)


In Above Image we have Certain issue with makeSound() function


1. code is not readble.

2. if new bird comes then we need to change bird class makeSound() means we need to add another if else.

3. code resuablity is issue let's suppose two type bird is making Same sound then code is repeted.


#### ✳️ Single Responsblity principle :-

1. in above code make sound fuction is responsible for all type bird sound.

2. > Every Code unit (class,method,package) in codebase should have one responsblity. There should be only one reason to change the code.

3. How to find srp voilites or not

    - Multiple If else which are independed or not logic.

    - monster method :- when the method doing more then what it name suggest. like 
    

    ```
     public void savetodb(){
        // get the query
        //connect to db logic
        // run the query
        //save to db
     }

    ```

    above method is doing 4 task but name suggest it should save to db only.

    - Utilites / Common class are voilites SRP.



#### ✳️ Open Close Principle :-

1. In above code if any new bird came we need to change exitsing code(method) to add that birdtype sound. which is not good for regression.some old features may work wrongly.

2. > Codebase Should be Open for Extension But Close For Modification.


#### Bird Design With SRP AND OCP :-


!["Version2"](images/image6.png)

- As Above Digramme bird class should not be specfic for any bird it is generlized.so we make it abstract.

- every child class can override the method fly and makesound so there is only one reason of change.

- also added new birdtype peacock will not effect any pre written code.


### 🐞 issue With above Design 

- Let's think A new Bird Came Penguin Which Cannot Fly How u will handle this.

- And Also if i need a List of Bird Who Can Fly How will u Get This.

!["Version2"](images/image7.png)

- we will extends Bird Class and then we throw error from fly or we make it empty.

- But in this Approach we are able to call fly method from client side which should not be there for nonflying bird.


!["Version2"](images/image8.png)

- Now in above digramme we will create 2 more abstract class fly and bird .

- but now problem is if some bird can dance or some not then ?

- so for each combination (2^n) will u create abstatrct class.


- so now Problem is multiple inheritance cannot achive by class so we will use Interface.


!["version3"](images/image9.png)

- in above digramme if a bird can fly and dance both can inherit that interface and we can inherit multiple interface so only n combination here.


#### ✳️ Liskov Substitution Principle (LSP) :-

-  > Objects of a superclass should be replaceable with objects of its subclasses without breaking the correctness of the program.

- if parent class has fly then all it's child class should not give special treatment to it's child function. means error and all.

```
Bird b=new Bird();

// if replaced by this

Bird b=new Penguin();
b.fly()
// should workd same
```
 


#### ✳️ Interface Seggrations Principle :-

- > Interface should be as light as possible.as less method as possible .ideally 1 method.

- now in above code we cannot create a same interface for fly and dance.


### 🐞 Issue with bird design :-

- let's suppose 2 bird have same flying behaviour so there is code duplicate.

!["version3"](images/image10.png)

- so we can make  class of common flyingbehaviour and pass this to every class.

!["version3](images/image11.png)



#### ✳️ Dependency Inversion Principle :-

- now in above code each one concrette class is dependent of another class.wwhich is not good bcz class can not have this makefly method.

- > No 2 concrette class should depedent to each other they should dependent by interface.

- we can think bank and upi example if we need to change from one bank to other need to change only object.



### Depednecy injection vs dependency inversion:-

- dependancy injection is how one class object is injected to another class.

- we have many injection type

- constructor,field,setter injection


!["version5"](images/image13.png)

- now it is not my responsblity which class object will inject here code should work same.





## Final Bird Design:-

!["version4"](images/image12.png);
















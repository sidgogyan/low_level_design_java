package Prototype;

public class Main {
    public static void main(String[] args) {


        IntelligentStudent s1=new IntelligentStudent();

       s1.setBatch("Apr24");
       s1.setBatchCRName("deepak");


        StudentRegistry registry=new StudentRegistry();

        registry.register("Apr24",s1);

        Student copy=registry.get("Apr24").clone();

        copy.setName("sid");
        copy.setRoll(1);

        System.out.println(copy.getBatch());



        IntelligentStudent s2=s1.clone();

        System.out.println(s2.getIq()+" "+s2.getName());






//        Student s1=new Student();
//        s1.setName("siddharth");
//        s1.setBatch("Apr2023");
//        s1.setRoll(1);
//        s1.setBatchCRName("Deepak");
//
//
//        Student s2=new Student();
//        s2.setName(s1.getName());
//        s2.setBatch(s1.getBatch());
//        s2.setRoll(s1.getRoll());


    }
}

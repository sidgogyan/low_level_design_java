package Prototype;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Student implements Prototype<Student> {

   private String name;

   private String batch;

   private String batchCRName;

   private int roll;

   public  Student(){

   }
   public Student(Student var){

      this.name=var.name;
      this.batch=var.batch;
      this.batchCRName=var.batchCRName;
      this.roll=var.roll;
   }

   @Override
   public Student clone() {
      return new Student(this);


   }
}

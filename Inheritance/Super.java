class Person { // super class
  public String name;
  
  Person() {
    System.out.println("Parent default");
  }
  
  Person(String name) { //initialize super class properties
    this.name = name;
    System.out.println("Person class Constructor " + name);
  }
}

class Student extends Person { // sub class
  Student(String name) {
    // super(name);
    System.out.println("Student class Constructor");
  }
}

public class Super {
  public static void main(String[] args) {
    Student std = new Student("Maya");
    System.out.println("Student name: " + std.name);
  }
}

/* OUTPUT:
without default constructor in parent class, without super-
-----------------------------------------------------------
throws compile error -> parent constructor Person() is undefined
bcz- JVM AUTHOMATICALLY TRIES TO CALL DEFAULT CONSTRUCTOR OF PARENT

With Default constructor, no super-
-----------------------------------
Parent default
Student class Constructor

With parameterized constructor, with super(name)-
----------------------------------------------------
Person class Constructor Maya
Student class Constructor

*/ 


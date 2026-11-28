/*
Dynamic Method Dispatch / Runtime Polymorphism-
Problem: Create multiple employee types and calculate their bonuses.

Requirements:
- Parent class Employee has calculateBonus().
- Manager receives ₹10,000.
- Developer receives ₹5,000.
- Intern receives ₹1,000.
- Store all objects in an Employee[].
- Use one loop to calculate bonuses.

Now, Add a TeamLead class with a bonus of ₹15,000. Don't modify the loop.
*/

//Parent class
class Employee { 

    int calculateBonus() {
        return 0;
    }
}

//child classes
class Manager extends Employee {

    @Override
    int calculateBonus() {
        return 10000;
    }
}

class Developer extends Employee {

    @Override
    int calculateBonus() {
        return 5000;
    }
}

class Intern extends Employee {

    @Override
    int calculateBonus() {
        return 1000;
    }
}

//New child class
class TeamLead extends Employee {

    @Override
    int calculateBonus() {
        return 15000;
    }
}


public class DynamicMethodDispatch {
    public static void main(String[] args) {

        Employee[] employees = {
            new Manager(),
            new Developer(),
            new Intern(),
            new TeamLead() // New object added
        };

        for (Employee employee : employees) {
            System.out.println(employee.calculateBonus());
        }
    }
}

/* 
Note- Reference type is Employee, but actual object type determines the overridden method.

OUTPUT:
10000
5000
1000
15000
*/


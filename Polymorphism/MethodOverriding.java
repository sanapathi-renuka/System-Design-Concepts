/*
MethodOverriding - Example of Runtime Polymorphism
*/

class Animal {

    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }

    void eats() {
        System.out.println("Dog eats bones");
    }
}

class Cat extends Animal {

    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {

        Animal a1 = new Dog();
        Animal a2 = new Cat();

        a1.sound();
        //a1.eats(); // This would cause a compile-time error since the reference type is Animal
        a2.sound();
    }
}

/*
OUTPUT:
Dog barks
Cat meows

NOTE:
Reference type (Animal) determines which methods you can access at compile time.
Actual object type (Dog) determines which overridden implementation executes at runtime.

Here is the important difference:
----------------------------------
Child reference	                                              Parent reference
Dog dog = new Dog()	                                          Animal animal = new Dog()
Can access Dog-specific and inherited accessible methods      Can access methods declared in Animal (and overridden implementations)
Tightly coupled to Dog	                                      Works with different Animal implementations
Less flexible for generic processing	                      Supports runtime polymorphism through a common type

Real benefit: Imagine you have 100 animals
Dog dog = new Dog();
Cat cat = new Cat();
Dog dog2 = new Dog();..........

better way:
 Animal[] animals = {
            new Dog(),
            new Cat(),
            new Dog()
        };

for (Animal animal : animals) {
            animal.sound();
        }

*/


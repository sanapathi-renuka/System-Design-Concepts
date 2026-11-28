/*
Unrelated classes can share a common interface and be used through its reference type.
Problem: Create different devices that implement a common RemoteControl interface.

Requirements:
- Interface contains powerOn().
- TV, AC, and Projector implement it.
- Use one interface reference to call each implementation.
*/

interface RemoteControl {
    void powerOn();
}

class TV implements RemoteControl {

    @Override
    public void powerOn() {
        System.out.println("TV is ON");
    }
}

class AC implements RemoteControl {

    @Override
    public void powerOn() {
        System.out.println("AC is ON");
    }
}

class Projector implements RemoteControl {

    @Override
    public void powerOn() {
        System.out.println("Projector is ON");
    }
}

public class InterfacePolymorphism {
    public static void main(String[] args) {

        RemoteControl remote;

        remote = new TV();
        remote.powerOn();

        remote = new AC();
        remote.powerOn();

        remote = new Projector();
        remote.powerOn();
    }
}

class Animal {
    public void sound() {
        System.out.println("The animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("The dog barks");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal generic = new Animal();
        generic.sound();    // Output: The animal makes a sound

        Dog rex = new Dog();
        rex.sound();        // Output: The dog barks

        Animal polymorphic = new Dog();
        polymorphic.sound(); // Output: The dog barks
    }
}

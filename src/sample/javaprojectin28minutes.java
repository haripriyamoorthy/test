package sample;

// Abstract class
abstract class Animal {
    // Abstract method (no body)
    abstract void makeSound();

    // Concrete method
    void eat() {
        System.out.println("This animal eats food.");
    }
}

// Concrete subclass
class Dog extends Animal {
    // Providing implementation for the abstract method
    @Override
    void makeSound() {
        System.out.println("Woof! Woof!");
    }
}

// Another subclass
class Cat extends Animal {
    // Providing implementation for the abstract method
    @Override
    void makeSound() {
        System.out.println("Meow! Meow!");
    }
}

public class javaprojectin28minutes {
    public static void main(String[] args) {
        // Using abstraction
        Animal myDog = new Dog();
        myDog.makeSound(); // Output: Woof! Woof!
        myDog.eat();       // Output: This animal eats food.

        Animal myCat = new Cat();
        myCat.makeSound(); // Output: Meow! Meow!
        myCat.eat();       // Output: This animal eats food.
    }
}


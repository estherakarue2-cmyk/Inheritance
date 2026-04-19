class Animal {
    void eat() {
        System.out.println("Animals eat");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    void meow() {
        System.out.println("Cat meows");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog d = new Dog();
        Cat c = new Cat();

        d.eat();   // inherited from Animal
        d.bark();  // Dog's own method

        c.eat();   // inherited from Animal
        c.meow();  // Cat's own method
    }
}
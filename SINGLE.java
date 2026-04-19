class Animal {
    void eat() {
        System.out.println("Animals eat");
    }
}

class Horse extends Animal {
    void neigh() {
        System.out.println("Horse neighs");
    }
}

public class Main {
    public static void main(String[] args) {
        Horse h = new Horse();

        h.eat();    // inherited from Animal
        h.neigh();  // Horse's own method
    }
}
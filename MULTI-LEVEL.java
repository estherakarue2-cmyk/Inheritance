class Animal {
    void eat() {
        System.out.println("Animals eat");
    }
}

class Horse extends Animal {
    void run() {
        System.out.println("Horse runs");
    }
}

class BabyHorse extends Horse {
    void play() {
        System.out.println("Baby horse plays");
    }
}

public class Main {
    public static void main(String[] args) {
        BabyHorse b = new BabyHorse();

        b.eat();  // from Animal
        b.run();  // from Horse
        b.play(); // from BabyHorse
    }
}

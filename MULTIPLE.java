interface Runner {
    void run();
}

interface Swimmer {
    void swim();
}

class Mice implements Runner, Swimmer {
    public void run() {
        System.out.println("Mice run quickly");
    }

    public void swim() {
        System.out.println("Mice can swim");
    }
}

public class Main {
    public static void main(String[] args) {
        Mice m = new Mice();

        m.run();
        m.swim();
    }
}
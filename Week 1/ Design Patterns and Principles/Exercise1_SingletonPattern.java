class Singleton {
    private static Singleton instance = new Singleton();

    private Singleton() {
    }

    static Singleton getInstance() {
        return instance;
    }

    void display() {
        System.out.println("Singleton Object");
    }
}

class Exercise1_SingletonPattern {
    public static void main(String[] args) {
        Singleton obj = Singleton.getInstance();
        obj.display();
    }
}
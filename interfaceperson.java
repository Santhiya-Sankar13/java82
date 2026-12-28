interface student {
    void study();
}

interface employee {
    void work();
}

class persons implements student {
    public void study() {
        System.out.println("student is studying:");
    }

    public void work() {
        System.out.println("employee is working");
    }
}

public class interfaceperson {
    public static void main(String[] args) {
        persons p = new persons();
        p.study();
        p.work();

    }
}

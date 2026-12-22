public class inheritanceemployee {
    String emp_name = "santhiya";
    int salary = 50000;
    int emp_id = 101;

    void displayinheritanceemployee() {
        System.out.println("name:" + emp_name);
        System.out.println("salary:" + salary);
        System.out.println("emp_id:" + emp_id);
    }

    public static void main(String[] args) {
        Developer d = new Developer();
        Manager m = new Manager();
        d.displayinheritanceemployee();
        m.displayinheritanceemployee();
    }
}

class Developer extends inheritanceemployee {

}

class Manager extends inheritanceemployee {

}

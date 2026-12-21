class employeegs {
    private int salary = 30000;
    int age = 20;
    protected String dept = "AI&DS";
    public String name = "santhiya";

    public void displayDetails() {
        System.out.println(salary);
        System.out.println(age);
        System.out.println(dept);
        System.out.println(name);
    }

    public static void main(String[] args) {
        employeegs e = new employeegs();
        e.displayDetails();
        System.out.println("Name:" + e.name);
        System.out.println("Age:" + e.age);
        System.out.println("Department:" + e.dept);
        System.out.println("Salary:" + e.salary);

    }
}

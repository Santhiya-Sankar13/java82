class employee {
    int empId;
    String empName;
    double salary;

    employee(int id, String name, double sal) {
        empId = id;
        empName = name;
        salary = sal;
    }

    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Employee Salary: " + salary);
    }

    public static void main(String[] args) {
        employee emp1 = new employee(101, "santhiya", 1000000);
        employee emp2 = new employee(102, "akalya", 3000000);
        emp1.display();
        System.out.println();
        emp2.display();
    }
}

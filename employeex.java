public class employeex {
    private String name;
    private int emp_id;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;

    }

    public void setEmp_id(int emp_id) {
        this.emp_id = emp_id;
    }

    public int getEmp_id() {
        return emp_id;
    }

    public static void main(String[] args) {
        employeex s = new employeex();
        s.setName("santhiya");
        s.setEmp_id(101);
        System.out.println("Name:" + s.getName());
        System.out.println("Emp_id:" + s.getEmp_id());

    }

}

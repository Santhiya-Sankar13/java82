public class studentt {
    private String name;
    private int rollno;
    private int age;

    public void setName(String name) {
        this.name = name;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getRollno() {
        return rollno;
    }

    public int getAge() {
        return age;
    }

    public static void main(String[] args) {
        studentt s = new studentt();
        s.setName("santhiya");
        s.setAge(18);
        s.setRollno(101);
        System.out.println("Name:" + s.getName());
        System.out.println("Age:" + s.getAge());
        System.out.println("Roll no:" + s.getRollno());

    }

}

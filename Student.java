import java.util.Scanner;

public class Student {
    String name;
    int age;
    int id;
    int reg_no;
    String course;
    public Scanner input = new Scanner(System.in);
    
    public Student(String name, int age, int id, String course, int reg_no){
        this.id = id;
        this.name = name;
        this.age = age;
        this.reg_no = reg_no;
        this.course = course;
    }

    protected int getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }
    public int getAge(){
        return this.age;
    }
    public int getReg_no(){
        return this.reg_no;
    }

    public void displayStudent() {
    System.out.println(
        "ID=" + id +
        "{Name= " + name +
        ", Age= " + age +
        ", Course =" + course +
        ", Reg_no =" + reg_no + "}"
    );
}

}

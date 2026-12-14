/**
 * @author omraj
 **/

class data{
    String name;
    int id;
    int rollNo;
    String Email;

    public String getName(){
        return name;
    }
    public int getId(){
        return id;
    }
    public int getRollNo(){
        return rollNo;
    }
    public String getEmail(){
        return Email;
    }
}
public class members {
    public static void main(String[] args) {
        data student =new data();
        student.name = "OM";
        student.id = 101;
        student.rollNo = 12;
        student.Email = "rajputom@gmail.com";

        System.out.println(student.getEmail()
        );
    }
}

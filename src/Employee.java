import java.util.Scanner;

public class Employee {
    static void main(String[] args) {
        String name,emailaddress, jobtitle, department, group, gender, password;
        int employeeid, phonenumber, age;
        Scanner scanner=new Scanner(System.in);
        System.out.println("enter your name");
        name= scanner.next();

        System.out.println("enter your employeeid");
        employeeid= scanner.nextInt();

        System.out.println("enter your phone number");
        phonenumber= scanner.nextInt();

        System.out.println("enter your email address");
        emailaddress= scanner.next();

        System.out.println("enter your job title");
        jobtitle= scanner.next();

        System.out.println("enter your department");
        department= scanner.next();

        System.out.println("group");
        group= scanner.next();

        System.out.println("age");
        age= scanner.nextInt();

        System.out.println("gender");
        gender= scanner.next();

        System.out.println("password");
        password= scanner.next();


        System.out.println(name);
        System.out.println(employeeid);
        System.out.println(phonenumber);
        System.out.println(emailaddress);
        System.out.println(jobtitle);
        System.out.println(department);
        System.out.println(group);
        System.out.println(age);
        System.out.println(gender);
        System.out.println(password);
    }
}

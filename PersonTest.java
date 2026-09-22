import java.util.Scanner;
public class PersonTest {
    public static void main(String args[])
    {
        Scanner input = new Scanner(System.in);
        Person p1 = new Person();
        Person p2 = new Person();
        System.out.println("Please enter your name.");
        p1.setName(input.nextLine());
        System.out.println("Please enter your age.");
        p1.setAge(input.nextInt());
        input.nextLine();
        System.out.println("Please enter your email.");
        p1.setEmail(input.nextLine());
        System.out.println("Please enter your name.");
        p2.setName(input.nextLine());
        System.out.println("Please enter your age.");
        p2.setAge(input.nextInt());
        input.nextLine();
        System.out.println("Please enter your email.");
        p2.setEmail(input.nextLine());
        p1.displayInfo();
        p2.displayInfo();
    }//ends main
}//ends class

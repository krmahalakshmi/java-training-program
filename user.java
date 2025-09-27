import java.util.*;
class user{
    public static void main(String args[]){
        Scanner s= new Scanner(System.in);
         System.out.println("Age: ");
        int age=s.nextInt();
         s.nextLine();
        System.out.println("Name: ");
        String name=s.nextLine();
        System.out.println("User Details: ");
        System.out.println("Name :"+name);
        System.out.println("AGE: "+age);
    }
}
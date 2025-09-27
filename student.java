import java.util.*;
class student{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        System.out.println("Name: ");
        String name=s.nextLine();
        System.out.println("Age: ");
        int age=s.nextInt();
        System.out.println("CGPA: ");
        float CGPA=s.nextFloat();
        System.out.println("Grade: ");
        String grade=s.next();
        System.out.println("NAME: "+name);
        System.out.println("AGE: "+age);
        System.out.println("CGPA: "+CGPA);
        System.out.println("GREAD: "+grade);
        
    }
    
}
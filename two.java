import java.util.*;
class two{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the First number : ");
        int a=s.nextInt();
        System.out.println("Enter the Second number : ");
        int b=s.nextInt();
        if(a>b){
            System.out.println(a+" is largest");
        }else{
            System.out.println(b+ " is largest");
        }
       
    }
}
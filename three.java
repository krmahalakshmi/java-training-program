import java.util.*;
class three{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the  three number : ");
        int a=s.nextInt();
        int b=s.nextInt();
        int c=s.nextInt();
        if(a>b){
            System.out.println(a+" is largest");
        }else if(b>c){
            System.out.println(b+" is largest");
        }else{
            System.out.println(c+" is largest");
        }
       
    }
}
import java.util.*;
class area{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the length in m: ");
        int a=s.nextInt();
        System.out.println("Enter the breath in sqm: ");
        int b=s.nextInt();
        System.out.println("The required length is "+ 2*(a+b) + 'm');
        System.out.println("The required area of carpet is "+ a*b+"sqm");
    }
}

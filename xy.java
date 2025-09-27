import java.util.*;
class xy{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the x value : ");
        int x=s.nextInt();
        System.out.println("Enter the y value: ");
        int y=s.nextInt();
        int p=x*y;
        if(p<=12){
            System.out.println(+p);
        }
        else{
            System.out.print(+ p - 12);
        }
    }
}

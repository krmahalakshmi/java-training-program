import java.util.*;
class water{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the radius : ");
        int r=s.nextInt();
        System.out.println("Enter the height: ");
        int h=s.nextInt();
        double R=3.14*r*r*h ;
        System.out.println("The amount of water will able to store on a particular day is "+R);
        
    }
}

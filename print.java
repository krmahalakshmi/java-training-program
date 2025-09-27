import java.util.*;
class print{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        System.out.println("Total no of copies: ");
        int c=s.nextInt();
        System.out.println("Rupees per copy: ");
        int R=s.nextInt();
        System.out.println("Rupees  to create per copy: ");
        int N=s.nextInt();
        int x=N*c;
        System.out.println("Total Rupees : "+(((c*R)-x)-100));
        }
    }


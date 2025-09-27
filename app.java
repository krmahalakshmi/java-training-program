import java.util.*;
class app{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the min to convert into sec: ");
        int N=s.nextInt();
        double R=N*60;
        System.out.println(+N+"*60 = "+R+"sec");
    }
}
  
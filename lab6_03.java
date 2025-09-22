import java.util.Scanner;

public class lab6_03 {
    public static void main(String[] args){
       double[] num = new double[15];
       String in = "";
        Scanner input = new Scanner(System.in);
        int inputNum ;
       for(int i=0;i<15;i++){
           System.out.println("enter value "+ (i+1) +" : ");
           num[i] =input.nextInt();
           in += num[i]+" ";

       }
       System.out.println("change any value in the array \n " +
               "Enter value : ");
       inputNum = input.nextInt();
       System.out.println("Enter new value :");
       num[inputNum-1] = (input.nextInt());

       System.out.println(in);
       for (int j=0;j< 15;j++){
           System.out.print(num[j] + " ");
        }

    }
}

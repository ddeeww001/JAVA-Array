import java.util.Scanner;

public class lab6_02 {
    public static void main(String[] args){
        double[] num = new double[10];
        Scanner input = new Scanner(System.in);
        int count = 0;
        double inNum = 0;

        for (int i=0;i<10;i++){
            num[i] = input.nextInt();
        }

        System.out.println("Enter the number : ");
        inNum = input.nextInt();



        for (int i=0; i<10; i++){
            count ++;
            if (inNum == num[i]) {
                System.out.println("the new received double is inside the array [/]");
                break;
            }else if(count == 10){
                System.out.println("the new received double isn'n inside the array [x]");
            }

        }

    }
}

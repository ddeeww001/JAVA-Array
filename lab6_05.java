import java.util.Scanner;
public class lab6_05 {
    public static void main(String[] args) {
        int[] num = {1, 5, 9, 11, 12, 13, 14, 15, 19, 22};
        Scanner input = new Scanner(System.in);
        int count = 0;
        int inputNum ;
        System.out.print("[Before] : ");
        for (int j = 0; j < 10; j++) {
            System.out.print(num[j] + " ");
        }
        System.out.println();


        System.out.print("Enter new value: ");
        inputNum = input.nextInt();


        while (count < 10  && num[count] < inputNum) {
            count++;
        }


        for (int i = 9; i > count; i--) {
            num[i] = num[i - 1];
        }


        num[count] = inputNum;

        System.out.print("[After]  : ");
        for (int j = 0; j < num.length; j++) {
            System.out.print(num[j] + " ");
        }
        System.out.println();
    }
}


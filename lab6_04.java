import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class lab6_04 {
    public static void main(String[] args) {
        String name[] = new String[5];
        int heigh[] = new int[name.length];
        Scanner input = new Scanner(System.in);
        int tall = 0,num = 0;
        String keepTallest="";


        for(int i=0;i<5;i++) {
           System.out.println("Enter " + (i+1) + " name :");
           name[i] = input.nextLine();

           System.out.println("Enter " + (i + 1) + " student heigh :");
           heigh[i] = input.nextInt();
           input.nextLine();

            if (heigh[i] > tall){
                tall = heigh[i];

                keepTallest=  "name :" +  name[i] +  " heigh :" + heigh[i]+ "\n";
                }
            }
        for(int j=0 ;j<5 ;j++) {
            System.out.println((j+1) + "name :" +  name[j] +  " heigh :" + heigh[j]);
        }
        System.out.println("The tallest -> "+keepTallest);


        }
    }

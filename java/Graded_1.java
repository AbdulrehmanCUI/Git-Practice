import java.util.Scanner;
public class Graded_1{
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        int count = 1;
        double sum = 0.0;
        double number;
        int positivenumber = 0;
        int negativenumber = 0;
        while (count <= 10){
            System.out.printf("Enter %d number: ", count);
            number = console.nextDouble();
            if (number > 0){
                positivenumber++;
                sum += number;
            }else if (number < 0){
                negativenumber++;
                sum += number;
            }else{
                System.out.println("Invalid");
                break;
            }
            
            count++;
        }
        double average = sum / 10.0;
        System.out.printf("The total is: %.1f  and the average is: %.1f \nPositive numbers: %d and negative numbers: %d", sum, average,positivenumber, negativenumber );

          
    }
}















import java.util.Scanner;

public class Graded_3 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        String name;
        System.out.print("Enter the number of students: ");
        int n = console.nextInt();
        console.nextLine();

        String topStudent = "";
        int highestScore = Integer.MIN_VALUE; 

        int count = 1; 

        while (count <= n) {
            System.out.printf("Enter student %d name: ",count);
            name = console.nextLine();

            System.out.print("Enter " + name + "'s score: ");
            int score = console.nextInt();
            console.nextLine(); 

            if (score > highestScore) {
                highestScore = score;
                topStudent = name;
            }

            count++; // move to next student
        }

        System.out.println("\nThe student with the highest score is: " + topStudent);
        System.out.println("Highest score: " + highestScore);

        
    }
}

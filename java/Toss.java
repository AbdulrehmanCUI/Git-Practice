import java.util.Scanner;
public class Toss {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        int count = 1;
        int result;
        int head = 0;
        int tail = 0;
        while (count <= 100){
            result = (int) (Math.random() * 2);
            if (result == 0){
                head++;
            }else{
                tail++;
            }
            count++;
            
        }
        System.out.printf("Heads = %d & Tails = %d",head, tail);
    }
}

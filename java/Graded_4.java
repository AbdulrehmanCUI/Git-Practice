public class Graded_4 {
    public static void main(String[] args){
        int count = 0;
        int number = 100;

        while(number <= 1000){
            if(number % 30 == 0){
                System.out.print(number + " ");

                if(number % 10 == 0){
                    System.out.println();
                }
            }
            number++;
        }
    }
}

            
            

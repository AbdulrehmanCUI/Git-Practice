public class Graded_2 {
    public static void main(String[] args) {
        System.out.printf("%-12s%-12s | %-12s%-12s\n","Kilograms", "Pounds", "Pounds", "Kilograms");
        
        int kg = 1;     
        int pounds = 20; 

        while (kg <= 199 && pounds <= 515) {
            double poundsFromKg = kg * 2.2;
            double kgFromPounds = pounds / 2.2;

            System.out.printf("%-12d%-12.1f | %-12d%-12.2f\n",kg, poundsFromKg, pounds, kgFromPounds);

            kg += 2;     
            pounds += 5;
        }
    }
}
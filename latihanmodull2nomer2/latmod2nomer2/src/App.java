import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {

        Scanner input = new Scanner(System.in);
        System.out.println("Masukka suhu dalam celcius : ");
        double suhu = input.nextDouble();

        input.nextLine();

        double fahrenheit = (suhu * 9/5) + 32;
        double reamur = suhu * 4/5;
        double kelvin = suhu + 273.15;

        System.out.printf("Fahrenheit: %.2f\n", fahrenheit);
        System.out.printf("Kelvin: %.2f\n", kelvin);
        System.out.printf("Reamur: %.2f\n", reamur);
        input.close();

    }
}

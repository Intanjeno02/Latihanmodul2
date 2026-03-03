import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan panjang permukaan (salam meter): ");
        double panjang = input.nextDouble();

        input.nextLine();

        System.out.println("Masukkan lebar permukaan (salam meter): ");
        double lebar = input.nextDouble();

        input.nextLine();

        System.out.println("Masukkan tinggi permukaan (salam meter): ");
        double tinggi = input.nextDouble();

        double luas = 2 * tinggi * ( panjang + lebar );

        System.out.println( "Luas permukaan 4 sisi (tanpa atap dan lantai) = " + (luas));

        double literCat = Math.ceil(luas / 10);
        
        input.close();

    }
}

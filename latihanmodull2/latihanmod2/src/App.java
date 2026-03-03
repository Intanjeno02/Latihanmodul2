import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        String nama = "Intan";
        int sks = 2;
        double ipk = 4.0;
        boolean islulus = true;


        System.out.println("Nama : " + nama);
        System.out.println("SKS : " + sks + "dengan IPK : " + ipk);
        System.out.println("Apakah saya lulus : " + islulus);

        int a = 20, c = 10;
        int b = 10, d = 3;
        double hasil = c/d;

        System.out.println( "hasil perkalian 20 dan 10 : " + (a*b));
        System.out.println( "hasil pembagian 10/3 = " + (c/d));
        System.out.println( "hasil pembagian 10/3 = " + ((double)c/d));
        System.out.println( "hasil pembagian 10/3 = " + hasil);
        System.out.println( "hasil pengurangan 20 dan 10 : " + (a-b));
        System.out.println( "hasil penjumlahan 20 dan 10 : " + (a+b));
        System.out.println( "modulus = " + (c%d));

        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan tanggal lahir : ");
        int tanggallahir = input.nextInt();

        input.nextLine();

        System.out.print("Masukkan Nama Lengkap : ");
        String Namalengkap = input.nextLine();

        System.out.println (Namalengkap + " " + tanggallahir);
        input.close();
    }
}

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println(" ====== SISTEM PAYROLL PERUSAHAAN ====== ");
        System.out.print("Masukkan Nama Karyawan : ");
        String nama = input.nextLine();

        System.out.print("Masukkan Gaji Pokok : ");
        double gaji = input.nextDouble();

        System.out.print("Jumlah Jam Lembur : ");
        int jam = input.nextInt();
        System.out.println(" ======================================= ");

        double upahLembur = gaji / 173;
        double totalUangLembur = jam * upahLembur;
        double gajiKotor = gaji + totalUangLembur;
        double pajak = 0.05 * gajiKotor;
        double potonganBpjs = 0.01 * gaji;
        double gajiBersih = gajiKotor - pajak - potonganBpjs;

        System.out.println(" ====== SLIP GAJI ====== ");
        System.out.println("Nama Karyawan : " + nama);
        System.out.println("Upah Lembur/Jam : " + upahLembur);
        System.out.println("Total Uang Lembur : " + totalUangLembur);
        System.out.println("Gaji Bruto : " + gajiKotor);
        System.out.println("-------------------------------------");
        System.out.println("Potongan Pajak : " + pajak);
        System.out.println("Potongan BPJS : " + potonganBpjs);
        System.out.println("-------------------------------------");
        System.out.println("Gaji Bersih : " + gajiBersih);
        System.out.println(" ======================================= ");

        input.close();
    }
}
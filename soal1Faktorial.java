import java.util.Scanner;

public class soal1Faktorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        //meminta input angka dari pengguna
        System.out.println("masukkan sebuah angka positif:");
        int angka = input.nextInt();

        //validasi input
        if (angka <0) {
            System.out.println("harap masukkan angka positif.");
        } else {
            long faktorial = 1;

            //proses menghitung faktorial
            for (int i = 1; i <= angka; i++) {
                faktorial *= i;
            }  
            
            // tampilkan hasil faktorial
            System.out.println("Faktorial dari " + angka + " adalah: " + faktorial);
        }
        input.close();
    }
}

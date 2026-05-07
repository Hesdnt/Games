import java.util.Scanner;

public class ArenaPertarungan {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Musuh[] wave = new Musuh[3];
        wave[0] = new Slime();
        wave[1] = new Naga();
        wave[2] = new Zombie();

        System.out.println("===========================");
        System.out.println("Wave Monster");
        System.out.println("===========================");
        System.out.println("Awas Wave Berikutnya !");

        boolean isBermain = true;

        while (isBermain) {

            System.out.println("\n--- Status Monster ---\n");

            for (int i = 0; i < wave.length; i++) {
                System.out.println((i + 1) + ". " + wave[i].namaMusuh + " (HP : " + wave[i].healthPoint + ")");
            }

            System.out.println("4. Kabur Dari Pertarungan");
            System.out.print("\nPilih Target Monster Yang Ingin Diserang (1/2/3) Atau 4 untuk Kabur :");

            int target = input.nextInt();

            if (target == 4) {
                System.out.println("Anda Kabur Dari Arena Pertarungan !");
                isBermain = false;
            } else if (target < 1 || target > 3) {

                System.out.print("Pilihan Tidak Valid ! Anda Membuang Giliran Anda");

            } else {

                System.out.print("Masukan Damage Serangan Anda (10 - 100) : ");
                int power = input.nextInt();

                System.out.println("\n>>>> Hasil Serangan Anda <<<<");

                int indeksMonster = target - 1;
                wave[indeksMonster].terimaDamage(power);
            }

            System.out.println("\n<<<< Giliran Monster Membalas >>>>\n");
            for (int i = 0; i < wave.length; i ++) {
                if (wave[i].healthPoint > 0) {
                    wave[i].suara();
                    wave[i].serangPemain();
                } else {
                    System.out.println(wave[i].namaMusuh + " Sudah Tidak Berdaya Dan Tidak Bisa Menyerang.");
                }
                System.out.println("=================================================");
            }
        }
         input.close();
            System.out.println("Permainan Berakhir");
    }
}
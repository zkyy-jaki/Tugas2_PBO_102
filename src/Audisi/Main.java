/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Audisi;

/**
 *
 * @author LENOVO
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Participant> participants = new ArrayList<>();

    public static void startAudition(Participant p) {

        p.performSoundcheck();

        try {
            p.validateCrew();
            System.out.println("Jumlah kru valid.");
        } catch (InvalidMemberException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int pilihan;

        do {

            System.out.println("=== SISTEM AUDISI FESTIVAL MUSIK ===");
            System.out.println("1. Add Participant");
            System.out.println("2. Cek Participant");
            System.out.println("3. Start Audition");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:

                    System.out.println("1. Soloist");
                    System.out.println("2. Band");
                    System.out.print("Pilih kategori: ");
                    int kategori = input.nextInt();
                    input.nextLine();

                    System.out.print("Masukkan nama: ");
                    String nama = input.nextLine();

                    System.out.print("Masukkan jumlah kru: ");
                    int kru = input.nextInt();

                    Participant p;

                    if (kategori == 1) {
                        p = new Soloist(nama, kru);
                    } else {
                        p = new Band(nama, kru);
                    }

                    participants.add(p);

                    System.out.println("Participant berhasil ditambahkan.\n");

                    break;

                case 2:

                    if (participants.isEmpty()) {
                        System.out.println("Belum ada participant.\n");
                    } else {

                        System.out.println("=== DAFTAR PARTICIPANT ===");

                        for (int i = 0; i < participants.size(); i++) {

                            Participant pList = participants.get(i);

                            System.out.println(
                                    (i + 1) + ". "
                                    + pList.getName()
                                    + " | Crew: "
                                    + pList.getTotalCrew()
                            );

                        }

                        System.out.println();
                    }

                    break;

                case 3:

                    if (participants.isEmpty()) {
                        System.out.println("Belum ada participant.\n");
                    } else {

                        System.out.println("=== START AUDITION ===");

                        for (Participant pAudisi : participants) {
                            startAudition(pAudisi);
                        }

                    }

                    break;

                case 4:

                    System.out.println("Program selesai.");

                    break;

                default:

                    System.out.println("Menu tidak tersedia.\n");

            }

        } while (pilihan != 4);

    }

}

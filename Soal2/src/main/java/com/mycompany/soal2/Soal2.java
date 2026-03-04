/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.soal2;

/**
 *
 * @author ANNISA F L
 */
import java.util.Scanner;

public class Soal2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int batasAwal, batasAkhir;
        int jumlahGanjil = 0;

        System.out.print("Masukkan batas awal: ");
        batasAwal = input.nextInt();

        System.out.print("Masukkan batas akhir: ");
        batasAkhir = input.nextInt();

        for (int i = batasAwal; i <= batasAkhir; i++) {
            if (i % 2 != 0) {
                jumlahGanjil++;
            }
        }

        System.out.println("Banyaknya bilangan ganjil: " + jumlahGanjil);
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.soal1;

/**
 *
 * @author ANNISA F L
 */
import java.util.Scanner;

public class Soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n;

        System.out.print("Masukkan nilai n (n >= 1): ");
        n = input.nextInt();

        if (n >= 1) {
            for (int i = 1; i <= n; i++) {
                System.out.println(i);
            }
        } else {
            System.out.println("Input tidak valid, n harus >= 1");
        }
    }
}

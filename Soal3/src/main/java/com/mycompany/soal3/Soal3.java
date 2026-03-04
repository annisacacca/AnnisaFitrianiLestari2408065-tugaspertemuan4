/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.soal3;

/**
 *
 * @author ANNISA F L
 */
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n;
        int faktorial = 1;

        System.out.print("Masukkan nilai n (n >= 0): ");
        n = input.nextInt();

        if (n >= 0) {
            System.out.print(n + "! = ");

            for (int i = n; i >= 1; i--) {
                faktorial *= i;
                System.out.print(i);
                if (i > 1) {
                    System.out.print("*");
                }
            }

            System.out.println(" = " + faktorial);
        } else {
            System.out.println("Input tidak valid, n harus >= 0");
        }
    }
}

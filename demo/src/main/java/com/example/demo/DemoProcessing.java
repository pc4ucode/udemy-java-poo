package com.example.demo;

import java.util.Locale;
import java.util.Scanner;

public class DemoProcessing {
  public static void main(String[] args) {
    /* Ex 1 */
    // int x, y;
    // x = 5;
    // y = 2 * x;
    // System.out.println(x);
    // System.out.println(y);

    /* Ex 3 */
    // int a;
    // double b;
    // a = 5;
    // b = 2 * a;
    // System.out.println(a);
    // System.out.println(b);

    /* Ex 3 */
    // double b, B, h, area;
    // b = 6.0;
    // B = 8.0;
    // h = 5.0;
    // area = (b + B) / 2.0 * h;
    // System.out.println(area);

    /* Ex 4 */
    // int a, b;
    // double resultado;
    // a = 5;
    // b = 2;
    // resultado = a / b;
    // System.out.println(resultado);

    /* Ex 5 */
    // double a;
    // int b;
    // a = 5.0;
    // b = (int) a;
    // System.out.println(b);

    /* Ex 5 */
    // Scanner sc = new Scanner(System.in);
    // String x;
    // x = sc.next();
    // System.out.println("Você digitou: " + x);
    // sc.close();

    /* Ex 6 */
    // Scanner sc = new Scanner(System.in);
    // int x;
    // x = sc.nextInt();
    // System.out.println("Você digitou: " + x);
    // sc.close();

    /* Ex 7 */
    // Locale.setDefault(Locale.US);
    // Scanner sc = new Scanner(System.in);
    // double x;
    // x = sc.nextDouble();
    // System.out.printf("Você digitou: %.2f%n", x);
    // sc.close();

    /* Ex 8 */
    // Locale.setDefault(Locale.US);
    // Scanner sc = new Scanner(System.in);
    // char x;
    // x = sc.next().charAt(0);
    // System.out.printf("Você digitou: %c%n", x);
    // sc.close();

    /* Ex 8 */
    // Locale.setDefault(Locale.US);
    // Scanner sc = new Scanner(System.in);
    // String x;
    // int y;
    // double z;
    // x = sc.next();
    // y = sc.nextInt();
    // z = sc.nextDouble();
    // System.out.println("Dados digitados:");
    // System.out.println(x);
    // System.out.println(y);
    // System.out.println(z);
    // sc.close();

    /* Ex 9 */
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);
    String x;
    int y;
    double z;
    x = sc.next();
    y = sc.nextInt();
    z = sc.nextDouble();
    System.out.println("Dados digitados:");
    System.out.println(x);
    System.out.println(y);
    System.out.println(z);
    sc.close();
  }
}

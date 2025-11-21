// package tp3;

import java.util.Scanner;

public class Triangle {

	public static void main(String[] args) {
		System.out.println("Entrer la valeur de ligne:");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {

			for (int s = 1; s <= n - i; s++)

				System.out.print(" ");

			for (int a = 1; a <= 2 * i - 1; a++)

				System.out.print("*");

			System.out.println();
		}

		sc.close();
	}
}

/*
Microsoft Windows [version 10.0.19045.6466]
(c) Microsoft Corporation. Tous droits réservés.

C:\Users\USER\Desktop\java-tp-3\Exercice-2-tp-3>javac Triangle.java

C:\Users\USER\Desktop\java-tp-3\Exercice-2-tp-3>java Triangle
Entrer la valeur de ligne:
4
   *
  ***
 *****
*******

C:\Users\USER\Desktop\java-tp-3\Exercice-2-tp-3>
*/

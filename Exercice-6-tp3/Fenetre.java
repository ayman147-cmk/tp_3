import java.util.Scanner;

public class Fenetre {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] T = new int[n];
        for (int i = 0; i < n; i++) {
            T[i] = sc.nextInt();
        }

        final int MAXV = 100000;
        int[] freq = new int[MAXV + 1]; 
        int distinct = 0;

        for (int i = 0; i < k; i++) {
            if (freq[T[i]] == 0) {
                distinct++;
            }
            freq[T[i]]++;
        }

        System.out.print(distinct);

        for (int i = k; i < n; i++) {
            int out = T[i - k]; 
            freq[out]--;
            if (freq[out] == 0) {
                distinct--;
            }

            int in = T[i]; 
            if (freq[in] == 0) {
                distinct++;
            }
            freq[in]++;

            System.out.print(" " + distinct);
        }

        System.out.println();
    }
} 

/*

(c) Microsoft Corporation. Tous droits réservés.

C:\Users\USER\Desktop\java-tp-3\Exercice-6-tp3>javac Fenetre
error: Class names, 'Fenetre', are only accepted if annotation processing is explicitly requested
1 error

C:\Users\USER\Desktop\java-tp-3\Exercice-6-tp3>javac Fenetre.java

C:\Users\USER\Desktop\java-tp-3\Exercice-6-tp3>java Fenetre
8 4
1 2 2 3 2 1 4 2
3 2 3 4 3

C:\Users\USER\Desktop\java-tp-3\Exercice-6-tp3>*/



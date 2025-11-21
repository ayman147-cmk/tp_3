public class Main {
    public static void main(String[] args) {
        double[][] t1 = {{1,2,3},{4,5,6}};
        double[][] t2 = {{6,5,4},{3,2,1}};

        System.out.println("Tableau t1 :");
        TabUtil.affiche(t1);

        System.out.println("t1 régulier ? " + TabUtil.regulier(t1));

        System.out.println("Somme des lignes de t1 :");
        double[] s = TabUtil.sommeLignes(t1);
        for (double v : s) System.out.print(v + " ");
        System.out.println();

        System.out.println("Somme de t1 et t2 :");
        double[][] sum = TabUtil.somme(t1, t2);
        if (sum != null) TabUtil.affiche(sum);
        else System.out.println("Tableaux incompatibles");
    }
}

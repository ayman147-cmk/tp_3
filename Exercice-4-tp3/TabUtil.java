class TabUtil {
    static void affiche(double[][] t) {
        for (double[] ligne : t) {
            for (double v : ligne) System.out.print(v + " ");
            System.out.println();
        }
    }

    static boolean regulier(double[][] t) {
        int n = t[0].length;
        for (double[] ligne : t) if (ligne.length != n) return false;
        return true;
    }

    static double[] sommeLignes(double[][] t) {
        double[] s = new double[t.length];
        for (int i = 0; i < t.length; i++)
            for (double v : t[i]) s[i] += v;
        return s;
    }

    static double[][] somme(double[][] t1, double[][] t2) {
        if (!regulier(t1) || !regulier(t2)) return null;
        if (t1.length != t2.length || t1[0].length != t2[0].length) return null;
        double[][] res = new double[t1.length][t1[0].length];
        for (int i = 0; i < t1.length; i++)
            for (int j = 0; j < t1[i].length; j++)
                res[i][j] = t1[i][j] + t2[i][j];
        return res;
    }
}


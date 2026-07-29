public class ShoeSalesApp {

    public static void main(String[] args) {

        int[] nike = {100, 88, 75, 65};
        int[] adidas = {150, 92, 45, 95};
        int[] reebok = {70, 103, 90, 175};

        int[][] brands = {nike, adidas, reebok};
        String[] quarters = {"Q1", "Q2", "Q3", "Q4"};

        System.out.println("ULTIMATE SHOE SALES");
        System.out.println("--------------------------------------------------");
        System.out.println("QUARTER\t\tNIKE\tADIDAS\tREEBOK");
        System.out.println("--------------------------------------------------");

        for (int i = 0; i < quarters.length; i++) {
            System.out.println(quarters[i] + "\t\t" + nike[i] + "\t" + adidas[i] + "\t" + reebok[i]);
        }

        System.out.println("--------------------------------------------------");

        int[] totals = new int[brands.length];
        double[] averages = new double[brands.length];
        int[] mins = new int[brands.length];
        int[] maxs = new int[brands.length];

        for (int i = 0; i < brands.length; i++) {

            int[] currentBrand = brands[i];

            int total = 0;
            for (int j = 0; j < currentBrand.length; j++) {
                total = total + currentBrand[j];
            }
            totals[i] = total;

            averages[i] = (double) total / currentBrand.length;

            int min = currentBrand[0];
            for (int j = 1; j < currentBrand.length; j++) {
                if (currentBrand[j] < min) {
                    min = currentBrand[j];
                }
            }
            mins[i] = min;

            int max = currentBrand[0];
            for (int j = 1; j < currentBrand.length; j++) {
                if (currentBrand[j] > max) {
                    max = currentBrand[j];
                }
            }
            maxs[i] = max;
        }

        System.out.println("TOTAL:\t\t" + totals[0] + "\t" + totals[1] + "\t" + totals[2]);
        System.out.println("AVERAGE:\t" + averages[0] + "\t" + averages[1] + "\t" + averages[2]);
        System.out.println("MIN:\t\t" + mins[0] + "\t" + mins[1] + "\t" + mins[2]);
        System.out.println("MAX:\t\t" + maxs[0] + "\t" + maxs[1] + "\t" + maxs[2]);
    }
}
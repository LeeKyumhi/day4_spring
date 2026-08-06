public class array6 {
    public static void main(String[] args) {
        int[][] a = {
                {10, 20, 30},
                {11, 12, 13},
                {14, 15, 16}};
        int q = 0;
        for (int i = 0; i < a.length; i++) {
            for (int l = 0; l < a[i].length; l++) {
                q += a[i][l];
            }
        }
        System.out.println(q);
    }
}

public class array2 {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40,50};
        int b = 0;
        int c = a.length;
        for (int s : a){
            b+=s;
        }
        System.out.println(b);
        float d = b/c;
        System.out.println(d);

    }
}
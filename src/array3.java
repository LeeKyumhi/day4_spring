public class array3 {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40,50};
        int b = 0;
        int c = 0;
        for (int s : a){
            if (s > c){
                c = s;
            }else{
                continue;
            }
        }
        System.out.println(c);


    }
}


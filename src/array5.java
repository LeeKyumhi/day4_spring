import java.util.Arrays;

public class array5 {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40,50};
        int b = 40;
        for (int i : a){
            if (b == i) {
                System.out.println("값이 안에 있습니다. ");
                break;
            }
        }
    }
}

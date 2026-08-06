
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class switch_practice {
    public static void main(String[] args) {
        int month =  12;
        switch (month){
            case 12, 1, 2 :
                System.out.println("겨울입니다.");
                break;
            case 3,  4, 5 :
                System.out.println("봄입니다.");
                break;
            default :
                System.out.println("잘못.");
        }

    }
}
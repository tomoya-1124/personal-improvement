package java_practice;

//自分の回答

// public class basic {
//     public static void main(String[] args) {
//         int a = 3500;
//         // System.out.println("Hello Java");
//         double b = 3500 * 1.1;
//         System.out.println(b);
//     }
// }

//模範解答
public class basic {
    public static void main(String[] args) {
        int price = 3500;
        double taxRate = 0.1;
        int totalPrice = (int)(price * (1 + taxRate));
        System.out.println("税込価格：" + totalPrice + "円");
    }
}
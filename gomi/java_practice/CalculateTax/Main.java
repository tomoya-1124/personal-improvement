package java_practice.CalculateTax;

public class Main {
    public static void main(String[] args) {
        int price = 3500;
        double taxRate = 0.1;
        int totalPrice = (int)(price * (1 + taxRate));
        System.out.println("税込価格：" + totalPrice + "円");
    }
}

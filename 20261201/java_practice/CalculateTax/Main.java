package java_practice.CalculateTax;

public class Main {
    public static void main(String[] args) {
        
        // コマンドライン引数のチェック
        if (args.length != 2){
            System.out.println("引数の数が正しくありません。");
            System.out.println("使用方法: java Main <価格> <税率>");
            return;
        }
        // 引数を変換
        int price = Integer.parseInt(args[0]);
        double taxRate = Double.parseDouble(args[1]);

        //インスタンスの生成
        TaxCalculator taxCalculator = new TaxCalculator();

        //メソッド呼び出し
        int totalPrice = taxCalculator.calculateTaxIncludePrice(price, taxRate);
        
        System.out.println("税込価格：" + totalPrice + "円");
    }
}

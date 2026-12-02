package java_practice.CalculateTax;

public class TaxCalculator {
    
    public int calculateTaxIncludePrice(int price, double taxRate){
        int totalPrice = (int)(price * (1 + taxRate));
        return totalPrice;
    }
}
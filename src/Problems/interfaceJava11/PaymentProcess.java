package Problems.interfaceJava11;

interface PaymentService{
    private boolean isValidaAmount(double amount){
        return amount > 0 && amount < 100_000;
    }
    private void applyFee(double amount, double feeRate){
        System.out.println("Fee: $ " + (amount * feeRate));
    }
    static String getSupportedCurrencies(){
        return "USD";
    }
    default void processCreditCard(double amount){
        if(isValidaAmount(amount)){
            applyFee(amount, 0.02);
            System.out.println("Credit card charges amount : " + amount);
        }
    }
    default void processPayPal(double amount){
        if (isValidaAmount(amount)){
            applyFee(amount, 0.03);
            System.out.println("Paypal charges amount : " + amount);
        }
    }
}
public class PaymentProcess implements PaymentService{
    public static void main(String[] args) {
        PaymentProcess process = new PaymentProcess();
        process.processCreditCard(500);
        process.processPayPal(200);

        System.out.println(PaymentService.getSupportedCurrencies());
    }
}

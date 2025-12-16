import java.util.ArrayList;


public class Main {

    public static void main(String [] args){


        CashOnDelivery cod = new CashOnDelivery(5000.00, "LKR", "123 Main Street");
        BankTransfer bankTransfer = new BankTransfer(10000.00, "LKR", "Commercial Bank", "1234567890", "REF001");
        CreditCardPayment creditCardPayment = new CreditCardPayment(1500.00, "LKR", "411111111111111", "irosh chamath", "12/25", 50000.00);
        DebitCardPayment debitCardPayment = new DebitCardPayment(8000.00, "LKR", "4222222222222", "jane Smith", "06/24", 20000.0);

        Payment[] payments = {cod, bankTransfer, creditCardPayment, debitCardPayment};

        System.out.println("Processing individual payments: ");
        System.out.println("==============================");

        for (Payment payment : payments) {
            System.out.println("\n-----Processing " + payment.getClass().getSimpleName() + "---");

            payment.processPayment();
            payment.generateReceipt();
            System.out.println("Status: " + payment.getStatus());

            if (payment instanceof CreditCardPayment) {
                ((CreditCardPayment) payment).applyInterest();
            }
            if (payment instanceof DebitCardPayment) {
                ((DebitCardPayment) payment).checksufficientBalance();

                ArrayList<Payment> paymentList = new ArrayList<>();
                paymentList.add(cod);
                paymentList.add(bankTransfer);
                paymentList.add(creditCardPayment);
                paymentList.add(debitCardPayment);

                for (Payment Payment : paymentList){
                    System.out.println("\nType: " + Payment.getClass().getSimpleName());
                    System.out.println("Amount: " + Payment.getAmount() + " " + Payment.getCurrency());

                    Payment.processPayment();
                }

                System.out.println("\n==== All payments processed successfully! ===");
            }

        }




    }
}

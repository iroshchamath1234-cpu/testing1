public class DebitCardPayment extends CardPayment {
    public double availableBalance;

    public DebitCardPayment(double amount, String currency, String cardNumber, String cardHolderName, String expiryDate, double availableBalance) {
        super(amount, currency, cardNumber, cardHolderName, expiryDate);
        this.availableBalance = availableBalance;

    }
    public double getAvailableBalance() {
        return availableBalance;
    }

    public void setAvailableBalance(double availableBalance) {
        this.availableBalance = availableBalance;
    }

    @Override
    public void processPayment() {
        System.out.println(" Debiting from account balance " + availableBalance + " for amount " + getAmount());
        checksufficientBalance();
        super.processPayment();
    }

    public void checksufficientBalance() {
        System.out.println(" Checking if balance covers amount ");
        if (availableBalance >= getAmount()) {
            System.out.println(" Sufficient balance available ");
        } else {
            System.out.println(" Insufficient balance ");
        }
    }
}

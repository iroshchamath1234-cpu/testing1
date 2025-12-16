import java.sql.SQLOutput;

public class CashOnDelivery extends Payment {
    public String deliveryAddress;

    public CashOnDelivery(double amount, String currency, String deliveryAddress){
        super(amount, currency);
        this.deliveryAddress = deliveryAddress;
    }

    public String getDeliveryAddress(){
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress){
        this.deliveryAddress = deliveryAddress;
    }

    @Override
    public void processPayment(){
        System.out.println("Cash will be collected at delivery address: " + deliveryAddress);
        System.out.println("Amount to collect: " + getAmount() + " " + getCurrency());
    }
}

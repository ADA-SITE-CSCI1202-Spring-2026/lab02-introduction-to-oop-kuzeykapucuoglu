package week03.invoice;

public class Invoice {

    private String partNumber;
    private String partDes;
    private int quantity;
    private double priceforItem;
    public Invoice(String partNumber, String partDescription,
                   int quantity, double priceforItem) {

        this.partNumber = partNumber;
        this.partDes = partDescription;
        setQuantity(quantity);
        setpriceforItem(priceforItem);
    }
    public String getPartNumber() {
        return partNumber;
    }

    public String getPartDescription() {
        return partDes;
    }

    public int getQuantity() {
        return quantity();
    }

    public double getpriceforItem() {
        return priceforItem;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            this.quantity = 0;
        } else {
            this.quantity = quantity;
        }
    }

    public void setpriceforItem(double priceforItem) {
        if (priceforItem < 0) {
            this.priceforItem = 0.0;
        } else {
            this.priceforItem = priceforItem;
        }
    }
    public double getInvoiceAmount() {
        return quantity * priceforItem;
    }
}

package ct.prac.sifat.models;

public class BillItem {
    private String itemName;
    private double unitPrice;
    private int quantity;
    private String category;

    public BillItem(String itemName, double unitPrice, int quantity, String category) {
        this.itemName = itemName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
        this.category = category;
    }

    public String getItemName() { return itemName; }
    public double getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }
    public String getCategory() { return category; }
}

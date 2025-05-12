public class InventoryItem {
    private final Product product;
    private int qtyTotal;
    private int qtyReserved;
    private int qtyReorder;
    private int qtyLow;
    private double salesPrice;

    public InventoryItem(Product product, int qtyTotal, int qtyReorder, int qtyLow, double salesPrice) {
        this.product = product;
        this.qtyTotal = qtyTotal;
        this.qtyReserved = 0;
        this.qtyReorder = qtyReorder;
        this.qtyLow = qtyLow;
        this.salesPrice = salesPrice;
    }

    public Product getProduct() { return product; }
    public int getQtyTotal() { return qtyTotal; }
    public int getQtyReserved() { return qtyReserved; }
    public double getSalesPrice() { return salesPrice; }

    public boolean reserveItem(int quantity) {
        if (qtyTotal - qtyReserved >= quantity) {
            qtyReserved += quantity;
            return true;
        }
        return false;
    }

    public void releaseItem(int quantity) {
        qtyReserved = Math.max(0, qtyReserved - quantity);
    }

    public boolean sellItem(int quantity) {
        if (qtyTotal >= quantity) {
            qtyTotal -= quantity;
            qtyReserved = Math.max(0, qtyReserved - quantity);
            if (qtyTotal <= qtyLow) {
                placeInventoryOrder();
            }
            return true;
        }
        return false;
    }

    public void placeInventoryOrder() {
        qtyTotal += qtyReorder;
        System.out.println("Ordered " + qtyReorder + " more of " + product.getName() + ". New total: " + qtyTotal);
    }
}
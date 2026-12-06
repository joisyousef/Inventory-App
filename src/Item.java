public class Item implements Comparable<Item> {
    private final String sku;
    private final String name;
    private final String category;
    private final double price;
    private int quantity;

    public Item(String sku, String name, String category, double price, int quantity){
        this.sku = sku;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public String getSku() { return sku; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public boolean addStock(int amount) {
        if (amount <= 0) {
            return false;
        }
        quantity += amount;
        return true;
    }
    public boolean removeStock(int amount) {
        if (amount <= 0 || amount > quantity) {
            return false;
        }
        quantity -= amount;
        return true;
    }
    public double totalValue(){
        return price * quantity;
    }
    @Override
    public int compareTo(Item other){
        return name.compareTo(other.name);
    }
    public String describe(){
        return String.format("%-8s %-20s %-12s %9.2f x %d", sku, name, category, price, quantity);
    }
}

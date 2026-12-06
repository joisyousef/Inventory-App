import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Inventory {
    private final Map<String, Item> items = new LinkedHashMap<>();   // SKU -> Item
    private final Set<String> categories = new TreeSet<>();          // unique, sorted
    private final List<String> history = new ArrayList<>();          // ordered log

    public boolean addItem(String sku, String name, String category, double price, int quantity) {
        String key = sku.trim().toUpperCase();
        String cat = category.trim().toLowerCase();
        if (key.isEmpty() || name.isBlank() || cat.isEmpty() || price < 0 || quantity < 0) {
            return false;
        }
        if (items.containsKey(key)) {          // Map: instant check, no loop
            return false;
        }
        items.put(key, new Item(key, name.trim(), cat, price, quantity));
        categories.add(cat);                   // Set ignores duplicates automatically
        log("ADDED " + key + " x" + quantity);
        return true;
    }

    public Item find(String sku) {
        return items.get(sku.trim().toUpperCase());   // null if missing
    }

    public boolean sell(String sku, int amount) {
        Item item = find(sku);
        if (item == null || !item.removeStock(amount)) {
            return false;
        }
        log("SOLD " + item.getSku() + " x" + amount);
        return true;
    }

    public boolean restock(String sku, int amount) {
        Item item = find(sku);
        if (item == null || !item.addStock(amount)) {
            return false;
        }
        log("RESTOCKED " + item.getSku() + " x" + amount);
        return true;
    }

    public List<Item> searchByName(String text) {
        List<Item> result = new ArrayList<>();
        String needle = text.trim().toLowerCase();
        for (Item item : items.values()) {     // values() = all the Items, without the keys
            if (item.getName().toLowerCase().contains(needle)) {
                result.add(item);
            }
        }
        return result;
    }

    public List<Item> byCategory(String category) {
        List<Item> result = new ArrayList<>();
        String cat = category.trim().toLowerCase();
        for (Item item : items.values()) {
            if (item.getCategory().equals(cat)) {
                result.add(item);
            }
        }
        return result;
    }

    public List<Item> lowStock(int threshold) {
        List<Item> result = new ArrayList<>();
        for (Item item : items.values()) {
            if (item.getQuantity() <= threshold) {
                result.add(item);
            }
        }
        return result;
    }

    public List<Item> allSorted() {
        List<Item> list = new ArrayList<>(items.values());   // copy, so the map stays untouched
        Collections.sort(list);                              // uses Item.compareTo
        return list;
    }

    public double totalValue() {
        double total = 0;
        for (Item item : items.values()) {
            total += item.totalValue();
        }
        return total;
    }

    // Read-only views: outsiders can look but can't modify our internals
    public Set<String> getCategories() {
        return Collections.unmodifiableSet(categories);
    }

    public List<String> getHistory() {
        return Collections.unmodifiableList(history);
    }

    private void log(String message) {
        history.add((history.size() + 1) + ". " + message);
    }
}
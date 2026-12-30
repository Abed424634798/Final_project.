package model;

public class SupplyItem {

    private String itemId;
    private String itemName;
    private int quantity;
    private String category;

    public SupplyItem(String itemId, String itemName, int quantity, String category){
        this.itemId = itemId;
        this.itemName = itemName;
        this.quantity = quantity;
        this.category = category;
    }

    public String getItemId(){ return itemId; }
    public String getItemName(){ return itemName; }
    public int getQuantity(){ return quantity; }
    public String getCategory(){ return category; }

    public void setItemName(String itemName){ this.itemName = itemName; }
    public void setQuantity(int quantity){ this.quantity = quantity; }
    public void setCategory(String category){ this.category = category; }

    public void addQuantity(int delta){
        this.quantity += delta;
    }

    public boolean isEmpty(){
        return quantity <= 0;
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (!(obj instanceof SupplyItem)) return false;
        SupplyItem other = (SupplyItem) obj;
        return this.itemId.equals(other.itemId);
    }

    @Override
    public int hashCode(){
        return itemId.hashCode();
    }

    @Override
    public String toString(){
        return itemId + " | " + itemName + " | Qty: " + quantity + " | " + category;
    }
}

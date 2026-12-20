package model;

public abstract class Item {
    private String itemName;
    private String location;

    public Item(String itemName, String location) {
        this.itemName = itemName;
        this.location = location;
    }

    public String getItemName() {
        return itemName;
    }

    public String getLocation() {
        return location;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public abstract void displayDetails();
}

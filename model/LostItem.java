package model;

public class LostItem extends Item {
    private String itemId;
    private String category;
    private String contactInfo;
    private String status;

    public LostItem(String itemId, String itemName, String category,
                    String location, String contactInfo, String status) {
        super(itemName, location);
        this.itemId = itemId;
        this.category = category;
        this.contactInfo = contactInfo;
        this.status = status;
    }

    public String getItemId() {
        return itemId;
    }

    public String getCategory() {
        return category;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public String getStatus() {
        return status;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public void displayDetails() {
        System.out.println("Item ID: " + itemId);
        System.out.println("Item Name: " + getItemName());
        System.out.println("Category: " + category);
        System.out.println("Location: " + getLocation());
        System.out.println("Contact: " + contactInfo);
        System.out.println("Status: " + status);
    }
}

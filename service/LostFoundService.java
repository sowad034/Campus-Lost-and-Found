package service;

import java.util.ArrayList;
import model.LostItem;

public class LostFoundService {
    private ArrayList<LostItem> items = new ArrayList<>();

    public LostFoundService() {
        items.add(new LostItem("LF-101", "Black Dell Charger", "Electronics", "CSE Lab 302", "01712-345678", "Found"));
        items.add(new LostItem("LF-102", "Student ID Card", "ID / Document", "Central Library", "01815-987654", "Lost"));
        items.add(new LostItem("LF-103", "Blue Water Bottle", "Personal", "Cafeteria Table 4", "01911-223344", "Claimed"));
        items.add(new LostItem("LF-104", "Casio Calculator", "Stationery", "Room 405", "01678-556677", "Found"));
    }

    public boolean addItem(LostItem item) {
        if (searchItem(item.getItemId()) != null) {
            return false;
        }
        items.add(item);
        return true;
    }

    public ArrayList<LostItem> getAllItems() {
        return items;
    }

    public LostItem searchItem(String id) {
        for (LostItem item : items) {
            if (item.getItemId().equalsIgnoreCase(id)) {
                return item;
            }
        }
        return null;
    }

    public boolean updateItem(String id, String itemName, String category,
                              String location, String contactInfo, String status) {
        LostItem item = searchItem(id);
        if (item != null) {
            item.setItemName(itemName);
            item.setCategory(category);
            item.setLocation(location);
            item.setContactInfo(contactInfo);
            item.setStatus(status);
            return true;
        }
        return false;
    }

    public boolean deleteItem(String id) {
        LostItem item = searchItem(id);
        if (item != null) {
            items.remove(item);
            return true;
        }
        return false;
    }

    public int countByStatus(String status) {
        int count = 0;
        for (LostItem item : items) {
            if (item.getStatus().equalsIgnoreCase(status)) {
                count++;
            }
        }
        return count;
    }
}

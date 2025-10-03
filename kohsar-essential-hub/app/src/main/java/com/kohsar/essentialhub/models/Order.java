package com.kohsar.essentialhub.models;

import java.util.ArrayList;
import java.util.List;

public class Order {
    public enum Status { PENDING, ACCEPTED, PICKED_UP, DELIVERING, DELIVERED, CANCELLED }

    private String id;
    private String customerId;
    private String vendorId;
    private String riderId;
    private List<OrderItem> items = new ArrayList<>();
    private Status status = Status.PENDING;
    private double totalPrice;
    private double customerLat;
    private double customerLng;

    public static class OrderItem {
        private String productId;
        private int quantity;
        private double unitPrice;

        public OrderItem() {}
        public OrderItem(String productId, int quantity, double unitPrice) {
            this.productId = productId; this.quantity = quantity; this.unitPrice = unitPrice;
        }

        public String getProductId() { return productId; }
        public int getQuantity() { return quantity; }
        public double getUnitPrice() { return unitPrice; }
        public void setProductId(String productId) { this.productId = productId; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
        public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }
    }

    public Order() {}

    public String getId() { return id; }
    public String getCustomerId() { return customerId; }
    public String getVendorId() { return vendorId; }
    public String getRiderId() { return riderId; }
    public List<OrderItem> getItems() { return items; }
    public Status getStatus() { return status; }
    public double getTotalPrice() { return totalPrice; }
    public double getCustomerLat() { return customerLat; }
    public double getCustomerLng() { return customerLng; }

    public void setId(String id) { this.id = id; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public void setVendorId(String vendorId) { this.vendorId = vendorId; }
    public void setRiderId(String riderId) { this.riderId = riderId; }
    public void setItems(List<OrderItem> items) { this.items = items; }
    public void setStatus(Status status) { this.status = status; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public void setCustomerLat(double customerLat) { this.customerLat = customerLat; }
    public void setCustomerLng(double customerLng) { this.customerLng = customerLng; }
}

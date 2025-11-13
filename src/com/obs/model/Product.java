package com.obs.model;
public class Product {
    private int id;
    private String name;
    private double basePrice;
    private double highestBid;
    private String bidderName;

    public Product() {}
    public Product(int id, String name, double basePrice, double highestBid, String bidderName) {
        this.id = id; this.name = name; this.basePrice = basePrice; this.highestBid = highestBid; this.bidderName = bidderName;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public double getBasePrice() { return basePrice; }
    public double getHighestBid() { return highestBid; }
    public String getBidderName() { return bidderName; }
}

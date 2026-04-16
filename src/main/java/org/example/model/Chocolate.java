package org.example.model;

public class Chocolate extends ProductForSale{

    private boolean isBitter;
    public boolean isBitter() {
        return isBitter;
    }
    public Chocolate(String type, double price, String description) {
        super(type, price, description);
    }
    public Chocolate(String type, double price, String description, boolean isBitter) {
        super(type, price, description);
        this.isBitter = isBitter;
    }
    @Override
    public double getSalesPrice(int quantity) {
        return quantity * this.getPrice();
    }
    @Override
    public String showDetails(){
        return "Type: " + this.getType() + ", Price: " +
                this.getPrice() + ", Description: " + this.getDescription() +
                ", Is Fresh: " + this.isBitter();

    };
}

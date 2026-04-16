package org.example.model;

public class Bread extends ProductForSale{

    private boolean isFresh;

    public boolean isFresh() {
        return isFresh;
    }
    public Bread(String type, double price, String description) {
        super(type, price, description);
    }
    public Bread(String type, double price, String description, boolean isFresh) {
        super(type, price, description);
        this.isFresh = isFresh;
    }
    @Override
    public double getSalesPrice(int quantity) {
        return quantity * this.getPrice();
    }
    @Override
    public String showDetails(){
        return "Type: " + this.getType() + ", Price: " +
                this.getPrice() + ", Description: " + this.getDescription() +
                ", Is Fresh: " + this.isFresh();

    }

}


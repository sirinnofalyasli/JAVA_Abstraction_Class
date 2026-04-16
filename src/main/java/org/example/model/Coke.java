package org.example.model;

public class Coke extends ProductForSale{
    private boolean isLight;
    public boolean isLight() {
        return isLight;
    }
    public Coke(String type, double price, String description) {
        super(type, price, description);
    }
    public Coke(String type, double price, String description, boolean isLight) {
        super(type, price, description);
        this.isLight = isLight;
    }
    @Override
    public double getSalesPrice(int quantity) {
        return quantity * this.getPrice();
    }
    @Override
    public String showDetails(){
        return "Type: " + this.getType() + ", Price: " +
                this.getPrice() + ", Description: " + this.getDescription() +
                ", Is Light: " + this.isLight();

    };
}

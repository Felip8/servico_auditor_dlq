package com.example.demo.core.domain.bo;

public class ItemBO {
    private Long sku;
    private int amount;

    public ItemBO(Long sku, int amount) {
        this.sku = sku;
        this.amount = amount;
    }

    public Long getSku() {
        return sku;
    }

    public void setSku(Long sku) {
        this.sku = sku;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    
    

}

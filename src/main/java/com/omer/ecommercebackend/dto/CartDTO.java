package com.omer.ecommercebackend.dto;

public class CartDTO {

    private Long id;
    private String userEmail;
    private Long productId;
    private Integer quantity;

    public CartDTO() {
    }

    public CartDTO(Long id, String userEmail, Long productId, Integer quantity) {
        this.id = id;
        this.userEmail = userEmail;
        this.productId = productId;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public Long getProductId() {
        return productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
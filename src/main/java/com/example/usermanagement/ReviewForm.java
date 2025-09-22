package com.example.usermanagement;

public class ReviewForm {
    private String category;
    private Long productId;
    private Integer rating;
    private String comment;

   
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
}
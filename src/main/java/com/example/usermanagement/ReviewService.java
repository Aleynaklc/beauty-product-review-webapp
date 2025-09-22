package com.example.usermanagement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {
	
	@Autowired
    private ProductService productService;


    @Autowired
    private ReviewRepository reviewRepository;

    public List<Review> getReviewsForProduct(Long productId) {
        return reviewRepository.findByProductId(productId);
        
    }

    public Review saveReview(Review review) {
        return reviewRepository.save(review);
        
    }
    public void addReview(Long productId, int rating, String comment) {
        Product product = productService.getProductById(productId);

        Review review = new Review();
        review.setRating(rating);
        review.setComment(comment);
        review.setProduct(product);

        reviewRepository.save(review);
       }

	public void save(Review review) {
		
	}
	public List<Review> getAllReview() {
        return reviewRepository.findAll();
    }
    
   

}
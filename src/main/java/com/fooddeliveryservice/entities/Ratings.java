package com.fooddeliveryservice.entities;
 
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
 
@Entity
@Table(name = "Ratings")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ratings {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer ratingId;
 
    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    @NotNull(message = "Order reference cannot be null")
    private Orders order;
 
    @ManyToOne
    @JoinColumn(name = "restaurant_id", nullable = false)
    @NotNull(message = "Restaurant reference cannot be null")
    private Restaurant restaurant;
 
    @Column(nullable = false)
    @Min(value = 1, message = "Rating must be at least 1")
    @Max(value = 5, message = "Rating must not exceed 5")
    private Integer rating;
 
    @Column(columnDefinition = "TEXT")
    @Size(max = 1000, message = "Review must not exceed 1000 characters")
    private String review;
}
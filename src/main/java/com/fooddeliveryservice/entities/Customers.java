package com.fooddeliveryservice.entities;
 
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
 
 
@Entity
@Table(name = "customers")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Customers {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Integer customerId;
 
    @NotBlank(message = "Customer name is required")
    @Size(max = 255, message = "Customer name cannot exceed 255 characters")
    @Column(name = "customer_name", length = 255)
    private String customerName;
 
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 255, message = "Email cannot exceed 255 characters")
    @Column(name = "customer_email", length = 255)
    private String customerEmail;
 
    @NotBlank(message = "Phone number is required")
    @Size(max = 20, message = "Phone number cannot exceed 20 characters")
    @Column(name = "customer_phone", length = 20)
    private String customerPhone;
}
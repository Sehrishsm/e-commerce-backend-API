package com.smgraphics.e_commerce_backend_API.Model;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long id;


    private String name;
    private double price;
    private String description;
    private Integer quantity;

    private LocalDateTime createdAt = LocalDateTime.now();
  @ManyToOne
  @JoinColumn(name = "category_id")
  private Category category;

}

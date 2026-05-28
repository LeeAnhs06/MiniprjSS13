package org.example.miniprjss13.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.miniprjss13.model.constant.Status;

import java.util.Date;

@Entity
@Table(name = "supplies")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Supply {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private double price;
    private Integer quantity;
    private String category;
    private boolean isDeleted=false;
    private Date createdAt;
    private Date updatedAt;
    private Status status;
}

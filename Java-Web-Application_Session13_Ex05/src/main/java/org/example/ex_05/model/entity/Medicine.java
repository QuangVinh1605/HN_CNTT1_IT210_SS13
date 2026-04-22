package org.example.ex_05.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "medicine")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prescription_id", nullable = false)
    private Prescription prescription;

    @Column(name = "medicine_name", nullable = false, length = 100)
    private String medicineName;

    @Column(name = "quantity", nullable = false)
    @Min(value = 0, message = "Số lượng không được âm")
    private Integer quantity;

    @Column(name = "dosage", length = 100)
    private String dosage;

    @Column(name = "unit", length = 20)
    private String unit;

    @Column(name = "price")
    private Double price;
}

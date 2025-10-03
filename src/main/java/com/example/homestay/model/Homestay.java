package com.example.homestay.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "homestays")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Homestay {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "homestay_id")
    private Long id;

    @NotBlank(message = "Tên homestay không được để trống")
    @Size(max = 150, message = "Tên homestay quá dài")
    @Column(nullable = false, length = 150)
    private String name;

    @Min(value = 1, message = "Số phòng ngủ phải lớn hơn 0")
    @Column(name = "number_of_bedrooms")
    private int numberOfBedrooms;

    @Min(value = 1, message = "Số phòng vệ sinh phải lớn hơn 0")
    @Column(name = "number_of_bathrooms")
    private int numberOfBathrooms;

    @Positive(message = "Giá phải là số dương")
    private double price;

    @NotBlank(message = "Mô tả không được để trống")
    @Column(columnDefinition = "TEXT")
    private String description;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "city_id", nullable = false)
    @NotNull(message = "Vui lòng chọn thành phố")
    private City city;
}


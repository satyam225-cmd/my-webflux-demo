package com.satya.webfluxdemo.data;

import lombok.*;
import org.springframework.stereotype.Component;

@Component
@Builder
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Car {
    private int id;
    private String make;
    private String model;
    private double price;
    private int year;
    private String color;
}

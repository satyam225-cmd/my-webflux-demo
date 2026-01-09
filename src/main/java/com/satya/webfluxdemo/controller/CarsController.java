package com.satya.webfluxdemo.controller;

import com.satya.webfluxdemo.data.Car;
import com.satya.webfluxdemo.data.MockData;
import com.satya.webfluxdemo.data.Person;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;
@RestController
@RequestMapping("/cars")
public class CarsController {

    static List<Car> cars = MockData.loadCarsFromJson("cars.json");
    static List<Person> people = MockData.loadPersonsFromJson("people.json");

    @GetMapping("/all")
    public Flux<Car> getAllCars()
    {
        return Flux.fromIterable( cars);
    }
}

package com.satya.webfluxdemo.data;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

/**
 * Utility class to load mock Person data from a JSON file.
 */
@Component
public class MockData {

    /**
     * Reads a JSON file and converts it into a list of Person objects.
     *
     * @param filePath path to the JSON file
     * @return List of Person objects, or empty list if an error occurs
     */
    public static List<Person> loadPersonsFromJson(String filePath) {
        ObjectMapper mapper = new ObjectMapper();
        ClassPathResource resource = new ClassPathResource(filePath);
        try {
            return mapper.readValue(
                    resource.getFile(),
                    new TypeReference<List<Person>>() {
                    }
            );
        } catch (IOException e) {
            System.err.println("Error reading JSON file: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public static List<Car> loadCarsFromJson(String filePath) {
        ObjectMapper mapper = new ObjectMapper();
        ClassPathResource resource = new ClassPathResource(filePath);
        try {
            return mapper.readValue(
                    resource.getFile(),
                    new TypeReference<List<Car>>() {
                    }
            );
        } catch (IOException e) {
            System.err.println("Error reading JSON file: " + e.getMessage());
            return Collections.emptyList();
        }
    }

//    // Example usage
//    public static void main(String[] args) {
//        String jsonFilePath = "people.json"; // Path to your JSON file
//        List<Person> people = loadPersonsFromJson(jsonFilePath);
//        List<Car> cars = loadCarsFromJson("cars.json");
//
//        people.stream().forEach(System.out::println);
//        cars.stream().forEach(System.out::println);
//
//    }
}

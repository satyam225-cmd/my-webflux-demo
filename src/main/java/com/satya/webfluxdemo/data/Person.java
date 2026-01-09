
package com.satya.webfluxdemo.data;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents a Person entity mapped from JSON.
 * Lombok annotations generate boilerplate code automatically.
 */
@Data                   // Generates getters, setters, toString, equals, and hashCode
@NoArgsConstructor      // Generates a no-argument constructor
@AllArgsConstructor     // Generates an all-arguments constructor
@Builder                // Enables the builder pattern
public class Person {

    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String gender;
    private int age;
}

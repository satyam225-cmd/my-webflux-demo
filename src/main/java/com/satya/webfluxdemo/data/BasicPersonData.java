package com.satya.webfluxdemo.data;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class BasicPersonData {
    Integer id;
    String firstName;
    String lastName;
    int age;

    public static BasicPersonData map(Person person) {
        return BasicPersonData.builder().id(person.getId())
                .firstName(person.getFirstName())
                .lastName(person.getLastName())
                .age(person.getAge())
                .build();
    }
}

package org.example.bankSystem.model;

import lombok.*;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@ToString

public class BasePersonInfo {

    private int personId;
    private String firstName;
    private String lastName;
    private int age;
    private int birthYear;
    private Gender gender;

    public BasePersonInfo(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

}

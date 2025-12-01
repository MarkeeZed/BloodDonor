package com.markos.blooddonor;

import jakarta.validation.constraints.*;

public class Donor {

    // User input error for name field
    @NotNull(message="A name is required")
    @NotBlank(message="Name must be at least 2 characters")
    @Size(min=2, max=50, message="Name must be between 2 and 50 characters")
    private String firstName;

    // User input error for age field
    @Min(value=0, message="Age must be a positive number")
    @Max(value=130, message="Age must be 130 or less")
    private int age;

    // User input error for weight field
    @Min(value=5, message="Weight must be at least 5lbs.")
    @Max(value=600, message="Weight must be 600lbs or less")
    private int weight;

    public Donor() {}

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }
}

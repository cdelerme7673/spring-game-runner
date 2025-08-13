package com.tutorial.udemy_course.exercises.business_service;

import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class MySQLDataService implements DataService {
    @Override
    public int[] retrieveData() {
        // Fetch data from MySQL
        return new int[] {1, 2, 3, 4, 5};
    }

    @Override
    public String toString() {
        return Arrays.toString(retrieveData());
    }
}

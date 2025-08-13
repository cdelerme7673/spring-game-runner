package com.tutorial.udemy_course.exercises.business_service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Primary
public class MongoDbDataService implements DataService {
    @Override
    public int[] retrieveData() {
        // Fetch data from MongoDB
        return new int[] {11, 22, 33, 44, 55};
    }

    @Override
    public String toString() {
        return Arrays.toString(retrieveData());
    }
}

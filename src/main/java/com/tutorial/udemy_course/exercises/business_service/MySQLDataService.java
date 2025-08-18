package com.tutorial.udemy_course.exercises.business_service;

//import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.Arrays;

//@Component
@Repository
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

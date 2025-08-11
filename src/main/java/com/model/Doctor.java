package com.model;

import java.time.LocalDate;
import java.util.*;

public class Doctor {


    private Map<String, List<LocalDate>> doctorSchedule = new HashMap<>();

    
    public Doctor() {
        doctorSchedule.put("1", Arrays.asList(
                LocalDate.of(2025, 4, 10),
                LocalDate.of(2025, 4, 12)
        ));

        doctorSchedule.put("2", Arrays.asList(
                LocalDate.of(2025, 4, 11)
        ));
    }

    public boolean isAvailable(String doctorId, LocalDate date) {
        return doctorSchedule.containsKey(doctorId) &&
               doctorSchedule.get(doctorId).contains(date);
    }
}

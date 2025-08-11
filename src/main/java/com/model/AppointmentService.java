package com.model;



import java.time.LocalDate;

public class AppointmentService {

    private Doctor doctorRepo;

    // Setter for Spring injection
    public void setDoctorRepo(Doctor doctorRepo) {
        this.doctorRepo = doctorRepo;
    }

    public String book(String doctorId, String dateStr) {
        LocalDate date = LocalDate.parse(dateStr);

        if (doctorRepo.isAvailable(doctorId, date)) {
            return "Appointment confirmed, Doctor available";
        } else {
            return "Appountment not confirmed, Doctor not available";
        }
    }
}

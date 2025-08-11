package com.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.model.AppointmentService;

public class HealthcareMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        AppointmentService appointmentService = (AppointmentService) context.getBean("appointmentService");

        String result1 = appointmentService.book("1", "2025-05-10");
        System.out.println(result1);  

       // String result2 = appointmentService.book("2", "2025-04-15");
       // System.out.println(result2);  
	}

}





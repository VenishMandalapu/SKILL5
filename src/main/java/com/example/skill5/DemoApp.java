package com.example.skill5;

import com.example.skill5.config.AppConfig;
import com.example.skill5.model.Student;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DemoApp {
    public static void main(String[] args) {
        // Load Spring IoC container using Java config
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Retrieve Student bean (Spring autowires Certification)
        Student student = context.getBean(Student.class);

        // Set student details
        student.setId(1);
        student.setName("John Doe");
        student.setGender("Male");

        // Print details including injected Certification
        System.out.println("Student details: " + student);
        System.out.println("Certification injected via @Autowired: " + student.getCertification());

        // Close context
        context.close();
    }
}


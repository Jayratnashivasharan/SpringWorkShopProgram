package com.honey.Config;

import com.honey.ProjectConfig;
import com.honey.bean.Vehicle;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DemoApplication {

    public static void main(String[] args) {

        // Create Spring Container
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(ProjectConfig.class);

        // Get Bean (Best Practice - without name)
        Vehicle vehicle = context.getBean(Vehicle.class);

        // Output
        System.out.println("Vehicle Name: " + vehicle.getName());

        // Close context
        context.close();
    }
}
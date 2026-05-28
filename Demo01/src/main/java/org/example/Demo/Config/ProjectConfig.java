package org.example.Demo.Config;

import org.example.Demo.Beans.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/*
* @configuration
* */
@Configuration
public class ProjectConfig {

    @Bean
    Vehicle vehicle(){
//    return new Vehicle();
        var vehicle = new Vehicle();
        vehicle.setColor("Red");
        vehicle.setName("Audi");
        return vehicle;

    }

    @Bean
    String HelloWorld(){
        return "Hello World!";
    }

    @Bean
    Integer HelloWorldInt(){
        return 1;
    }

}

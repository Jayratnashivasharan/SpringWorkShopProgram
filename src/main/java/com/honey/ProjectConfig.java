package com.honey;

import com.honey.bean.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class ProjectConfig {
    @Bean(value = {"veh1","xx"})
    public Vehicle vehicle1() {
        Vehicle veh = new Vehicle();
        veh.setName("veh1");
        return veh;
    }
    @Primary
    @Bean(value = {"veh2","xx"})
    public Vehicle vehicle2() {
        Vehicle veh = new Vehicle();
        veh.setName("veh2");
        return veh;
    }
}
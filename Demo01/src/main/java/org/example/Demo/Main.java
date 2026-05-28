package org.example.Demo;

import org.example.Demo.Beans.Vehicle;
import org.example.Demo.Config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        Vehicle vehicle = new Vehicle();
        vehicle.setColor("Blue");
        vehicle.setName("Tesla");
        IO.println(vehicle);

        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        var x =context.getBean(Vehicle.class);
        x =null;
        var x1 =context.getBean(Vehicle.class);
        var x2 =context.getBean(Vehicle.class);
        var x3 =context.getBean("vehicle");
        System.out.println(x);
        System.out.println(vehicle.counter);
        System.out.println(context);
        String s = context.getBean(String.class);
        System.out.println(s);
        System.out.println(context);
        int xs = context.getBean(Integer.class);
        System.out.println(xs);
        System.out.println(context);
    }
}

package in.bhargait.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import in.bhargait.binding.Passenger;

import javax.swing.*;
import java.io.File;

public class JsonToJava {
    public static void main(String[] args)throws Exception {
        ObjectMapper mapper=new ObjectMapper();
        Passenger passenger = mapper.readValue(new File("src/main/resources/archetype-resources/passenger.json"),Passenger.class);
        System.out.println(passenger);
    }
}

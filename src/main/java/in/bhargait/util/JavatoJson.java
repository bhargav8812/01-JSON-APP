package in.bhargait.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import in.bhargait.binding.Adrress;
import in.bhargait.binding.Passenger;


import java.io.File;

public class JavatoJson {
    public static void main(String[] args) throws Exception{
        Adrress adrress=new Adrress();
        adrress.setCity("hyd");
        adrress.setCity("Telangana");
        adrress.setCountry("India");

        Passenger passenger=new Passenger();
        passenger.setName("Raju");
        passenger.setFrom("hyd");
        passenger.setTo("Delhi");
        passenger.setGender("Male");
        passenger.setAdrress(adrress);

        ObjectMapper mapper=new ObjectMapper();
        mapper.writeValue(new File("passenger.json"),passenger);

        System.out.println("Done..");

    }
}

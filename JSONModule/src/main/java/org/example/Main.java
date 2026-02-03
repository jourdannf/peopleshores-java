package org.example;

import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

import static com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility.ANY;
import static com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility.NONE;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        Student s1 = new Student("Jourdann", "Fraser", 27, true, Arrays.asList(100, 70, 85, 90));
        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        mapper.setVisibility(PropertyAccessor.ALL, NONE);
        mapper.setVisibility(PropertyAccessor.FIELD, ANY);

        String jsonString = mapper.writeValueAsString(s1);

        System.out.println(jsonString);

        String input = "{\"type\":\"Cat\",\"name\":\"fluffles\",\"age\":3}";

        Animal fluffles = mapper.readValue(input, Animal.class);
        System.out.println(fluffles);

        Student jourdann = mapper.readValue(jsonString, Student.class);
        System.out.println(jourdann);

    }
}
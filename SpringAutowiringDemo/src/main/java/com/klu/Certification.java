package com.klu;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 301;
    private String name = "Spring Core";
    private String dateOfCompletion = "25-Jan-2026";

    public String toString() {
        return "Certification [id=" + id +
                ", name=" + name +
                ", dateOfCompletion=" + dateOfCompletion + "]";
    }
}
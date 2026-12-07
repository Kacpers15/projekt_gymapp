package org.example.projekt_gymapp.transfer;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
public class ClassData {
    private String name;
    private String description;
    private String trainerEmail;
    private String startTime;
    private String endTime;
    private Integer capacity;
    private String room;
    private String status;
}

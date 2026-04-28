package cl.sanosalvo.main.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PetCreateDTO {
    private String name;
    private String type;
    private String color;
    private String description;
    private String status; // LOST or FOUND
    private Double latitude;
    private Double longitude;
    private String breed;
    private String gender;
    private Integer age;
    private String additionalNotes;
}

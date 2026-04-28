package cl.sanosalvo.main.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PetResponseDTO {
    private Long id;
    private String name;
    private String type;
    private String color;
    private String description;
    private String status;
    private Double latitude;
    private Double longitude;
    private String imageUrl;
    private LocalDateTime reportedAt;
    private String reportStatus;
    private String breed;
    private String gender;
    private Integer age;
    private String additionalNotes;
    private Long userId;
    private String userName;
    private String userPhoneNumber;
}

package org.example.back_end.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class JobDTO {
    private Integer id;

    @NotBlank(message = "job title is mandatory")
//    @Pattern(regexp = "^[\\p{L}0-9 .,'&()/-]{2,100}$", message = "invalid characters")
    private String jobTitle;

    @NotBlank(message = "company is mandatory")
//    @Pattern(regexp = "^[a-zA-Z ]+$" , message = "Company name should contain only alphabets")
    private String company;

    @NotBlank(message = "location is mandatory")
    private String location;

    @NotBlank(message = "type is mandatory")
    private String type;

    @Size(min = 10, max = 100, message = "Job description must be between 10 and 100 characters")
    private String jobDescription;

    private String status;
}

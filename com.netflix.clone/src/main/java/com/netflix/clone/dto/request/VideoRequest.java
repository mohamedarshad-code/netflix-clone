package com.netflix.clone.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class VideoRequest {


    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(max=4000,message = "Description should be less than 4000 characters")
    private String description;







    private Integer year;

    private String rating;

    private String duration;

    private String src;


    private String poster;


    private String publishedDate;
    
    
    private String genre;




}

package com.week4.prod_ready_features.prod_ready_features.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PostDTO {
    // we can add the validation checks here , by adding the validation dependency and keep a general validation check before taking any data as this DTO
    private Long id;
    private String title;
    private String description;
}

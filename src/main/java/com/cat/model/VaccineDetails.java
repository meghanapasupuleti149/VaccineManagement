package com.cat.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity

public class VaccineDetails 
{
	@Id
    private Long id;
    private String vaccineName;
    private String vaccineCompany;
    private Double price;
    
}

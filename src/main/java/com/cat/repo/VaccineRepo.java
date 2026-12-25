package com.cat.repo;

import java.io.Serializable;

import org.springframework.data.repository.CrudRepository;

import com.cat.model.VaccineDetails;

public interface VaccineRepo extends CrudRepository<VaccineDetails, Long> 
{
     
}

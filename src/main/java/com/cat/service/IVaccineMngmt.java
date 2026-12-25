package com.cat.service;

import java.util.List;
import java.util.Optional;

import com.cat.model.VaccineDetails;

public interface IVaccineMngmt 
{
   public String registerVaccine(VaccineDetails vaccine);
   
   public List<VaccineDetails> registerInBatch(List<VaccineDetails> vaccines);
   
   public Long getVaccineCount();
   
   public Boolean checkAvailability(Long id);
   
   public Iterable<VaccineDetails> fetchAllDetails();
   
   public Iterable<VaccineDetails> fetchAllDetailsById(List<Long> ids);
   
   public Optional<VaccineDetails> fetchById(Long id);
   
   public String removeVaccineById(Long id);
   
   public String removeVaccineByObject(VaccineDetails obj);
   
   public String removeVaccineByIds(List<Long> ids);
   
   
   
}

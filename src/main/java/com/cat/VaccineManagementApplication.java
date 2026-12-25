package com.cat;

import com.cat.model.VaccineDetails;
import com.cat.service.VaccineMngmtService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class VaccineManagementApplication 
{

	private final VaccineMngmtService vaccineMngmtService;

	VaccineManagementApplication(VaccineMngmtService vaccineMngmtService) {
		this.vaccineMngmtService = vaccineMngmtService;
	}

	public static void main(String[] args)
	{
		ConfigurableApplicationContext context = SpringApplication.run(VaccineManagementApplication.class, args);
		VaccineMngmtService service = context.getBean(VaccineMngmtService.class);
//		VaccineDetails vc=new VaccineDetails();
//		vc.setId(101L);
//		vc.setVaccineName("HPV");
//		vc.setVaccineCompany("Moderna");
//		vc.setPrice(1755.00);
//		
//		System.out.println(service.registerVaccine(vc));
		
//		VaccineDetails vc1=new VaccineDetails(102L,"Polio","Sanofi",1800.00);
//		
//		VaccineDetails vc2=new VaccineDetails(103L,"BCG","Pfizer",1200.00);
//		
//		VaccineDetails vc3=new VaccineDetails(104L,"Covaxin","Serum Institute of India",680.00);
//		
//		List<VaccineDetails> list=new ArrayList<>();
//		list.add(vc1);
//		list.add(vc2);
//		list.add(vc3);
//		
//		System.out.println(service.registerInBatch(list));
		
//		long count=service.getVaccineCount();
//		System.out.println("Number of vaccines added so far:"+count);
		
//		Boolean status = service.checkAvailability(104L);
//		if(status)
//		{
//			System.out.println("Vaccine is available");
//		}
//		else
//		{
//			System.out.println("Vaccine is not available");
//		}
		
//		service.fetchAllDetails().forEach(vc->System.out.println(vc));
		
//		List<Long> idlist=new ArrayList<>();
//		idlist.add(101L);
//		idlist.add(102L);
//		idlist.add(103L);
//		Iterable<VaccineDetails> vcs = service.fetchAllDetailsById(idlist);
//		vcs.forEach(vc->System.out.println(vc));
		
//		Optional<VaccineDetails> optional=service.fetchById(102L);
//		if(optional.isPresent())
//		{
//			System.out.println(optional.get());
//		}
//		else
//		{
//			optional.orElseThrow(()->new IllegalArgumentException("Record is not present with given id"));
//		}
		
//		String status=service.removeVaccineById(108L);
//		System.out.println(status);
		
//		VaccineDetails vc=new VaccineDetails(106L, "Bharat Biotech", "COVID-19", 3000.00);
//		String status=service.removeVaccineByObject(vc);
//		System.out.println(status);
		
		List<Long> ids=new ArrayList<>();
		ids.add(105L);
		ids.add(104L);
		String status=service.removeVaccineByIds(ids);
		System.out.println(status);
		
	}
}

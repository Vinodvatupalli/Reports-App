package com.vinod.runner;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.vinod.model.CitizenPlansInfoModel;
import com.vinod.repo.CitizenRepository;

@Component
public class LoadData implements ApplicationRunner{

	@Autowired
	CitizenRepository citizenRepo;
	
	@Override
	public void run(ApplicationArguments args) throws Exception {
		
		citizenRepo.deleteAll();
		
		Set<CitizenPlansInfoModel> citizenList = new HashSet<CitizenPlansInfoModel>();
		
		CitizenPlansInfoModel c1 = new CitizenPlansInfoModel();
		c1.setCitizenName("Ram");
		c1.setPlanName("Cash");
		c1.setPlanStatus("Approved");
		c1.setBenifiAmt(5000.00);
		c1.setPlanStartDate(LocalDate.now());
		c1.setPlanEndDate(LocalDate.now().plusMonths(6));
		citizenList.add(c1);
		
		CitizenPlansInfoModel c2 = new CitizenPlansInfoModel();
		c2.setCitizenName("Syam");
		c2.setPlanName("Cash");
		c2.setPlanStatus("Denied");
		c2.setDenielReason("Rental Income");
		citizenList.add(c2);
		
		CitizenPlansInfoModel c3 = new CitizenPlansInfoModel();
		c3.setCitizenName("John");
		c3.setPlanName("Cash");
		c3.setPlanStatus("Terminated");
		c3.setPlanStartDate(LocalDate.now().minusMonths(4));
		c3.setPlanEndDate(LocalDate.now().plusMonths(6));
		c3.setBenifiAmt(5000.00);
		c3.setTerminationDate(LocalDate.now());
		c3.setTerminationReason("Employed");
		citizenList.add(c3);
		
		CitizenPlansInfoModel c4 = new CitizenPlansInfoModel();
		c4.setCitizenName("Ramesh");
		c4.setPlanName("Food");
		c4.setPlanStatus("Approved");
		c4.setBenifiAmt(5000.00);
		c4.setPlanStartDate(LocalDate.now());
		c4.setPlanEndDate(LocalDate.now().plusMonths(6));
		citizenList.add(c4);
		
		CitizenPlansInfoModel c5 = new CitizenPlansInfoModel();
		c5.setCitizenName("Suresh");
		c5.setPlanName("Food");
		c5.setPlanStatus("Denied");
		c5.setDenielReason("Rental Income");
		citizenList.add(c5);
		
		CitizenPlansInfoModel c6 = new CitizenPlansInfoModel();
		c6.setCitizenName("Vamsi");
		c6.setPlanName("Food");
		c6.setPlanStatus("Terminated");
		c6.setPlanStartDate(LocalDate.now().minusMonths(4));
		c6.setPlanEndDate(LocalDate.now().plusMonths(6));
		c6.setBenifiAmt(5000.00);
		c6.setTerminationDate(LocalDate.now());
		c6.setTerminationReason("Employed");
		citizenList.add(c6);
		
		citizenRepo.saveAll(citizenList);
	}

}

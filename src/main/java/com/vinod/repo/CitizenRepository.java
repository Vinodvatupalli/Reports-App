package com.vinod.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.vinod.model.CitizenPlansInfoModel;

public interface CitizenRepository extends JpaRepository<CitizenPlansInfoModel, Long> {

	@Query("select distinct(planName) from CitizenPlansInfoModel")
	public List<String> getPlanNames();
	
	@Query("select distinct(planStatus) from CitizenPlansInfoModel")
	public List<String> getPlanStatus();
}

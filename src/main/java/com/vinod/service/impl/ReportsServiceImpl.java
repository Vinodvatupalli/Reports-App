package com.vinod.service.impl;

import java.util.List;

import com.vinod.bean.SearchRequest;
import com.vinod.model.CitizenPlansInfoModel;
import com.vinod.repo.CitizenRepository;
import com.vinod.service.ReportsService;

public class ReportsServiceImpl implements ReportsService{
	
	private CitizenRepository citizenRepo;
	
	public ReportsServiceImpl(CitizenRepository citizenRepo) {
		this.citizenRepo = citizenRepo;
	}

	@Override
	public List<String> getPlanNames() {
		List<String> planNames = citizenRepo.getPlanNames();
		return planNames;
	}

	@Override
	public List<String> getPlanStatus() {
		List<String> planStatus = citizenRepo.getPlanStatus();
		return planStatus;
	}

	@Override
	public List<CitizenPlansInfoModel> getSearchRequestData(SearchRequest searchRequest) {
		
		return null;
	}

	@Override
	public boolean exportReportData(String exportType) {
		return false;
	}

}

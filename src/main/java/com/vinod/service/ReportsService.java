package com.vinod.service;

import java.util.List;

import com.vinod.bean.SearchRequest;
import com.vinod.model.CitizenPlansInfoModel;

public interface ReportsService {
	
	public List<String> getPlanNames();
	
	public List<String> getPlanStatus();
	
	public List<CitizenPlansInfoModel> getSearchRequestData(SearchRequest searchRequest);
	
	public boolean exportReportData(String exportType);

}

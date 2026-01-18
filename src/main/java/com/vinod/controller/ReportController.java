package com.vinod.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.vinod.bean.SearchRequest;

@Controller
public class ReportController {
	
	@GetMapping
	public String getIndexPage(Model model) {
		SearchRequest searchObj = new SearchRequest();
		model.addAttribute("search", searchObj);
		return "index";
	}

}

package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
@Controller
public class EmploysController {
	@Autowired
	private EmploysService service;
	@GetMapping("/open")
	public String saveRec() {
		return "WelcomePage";
	}
	@GetMapping("/insert1")
	public String insertpage() {
		return "Insert";
	}
	@PostMapping("/save")
	public String saveRecords(@ModelAttribute Employs emp,Model model) {
	    service.saveData(emp);	
	    model.addAttribute("msg", "Record added successfully");
	    return "Response";
	}
	@GetMapping("/getAll" )
	public String getAllRecords(Model model){
		List<Employs> list=service.getData();
		//System.out.println("Records"+" "+list);
		model.addAttribute("records",list);
		return "display";
	}
	
	
	/*
	 * public String getRecordsById(@ModelAttribute Employs emp,@RequestParam int
	 * eid) { Optional<Employs> ist=Optional.of(service.getById(emp, eid)); return
	 * "Response"; }
	 */
	@GetMapping("/update1")
	public String updatePage() {
	    return "Update";
	}
	@PostMapping("/update")
	public String updateRecords(@ModelAttribute Employs emp,Model model,@RequestParam int eid) {
		boolean updated=service.updateById(emp, eid);
		if(updated) model.addAttribute("msg", "Record Updated Successfully");
		else model.addAttribute("msg", "Record Not Found");
		return "Response";
	}
	@GetMapping("/delete1")
	public String deletePage() {
	    return "Delete";
	}
	@PostMapping("/delete")
	public String deleteRecord(@ModelAttribute Employs emp,Model model,@RequestParam int eid) {
		boolean deleteId=service.deleteById(emp, eid);
		if(deleteId) model.addAttribute("msg","Record Deleted Successfully");
		else model.addAttribute("msg", "Record Not Found");
		return "Response";
	}
	
	

}

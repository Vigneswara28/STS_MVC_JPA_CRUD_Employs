package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class EmploysService {
	@Autowired
	private EmploysRepo repo;
	
	public Employs saveData(Employs emp) {
		return repo.save(emp);
	}
	
	public List<Employs> getData(){
		return repo.findAll();
	}

	
	/*
	 * public Employs getById(Employs emp,int eid) { Optional<Employs>
	 * ist=repo.findById(emp.getEid()); return ist.orElseThrow(null);
	 * 
	 * }
	 */
	 
	public boolean updateById(Employs emp,int eid) {
		Optional<Employs> ist=repo.findById(emp.getEid());
		if(ist.isPresent()) {
			Employs e=ist.get();
			e.setEname(emp.getEname());
			e.setEsal(emp.getEsal());
			repo.save(e);
			return true;
		}
		return false;
	}
	
	public boolean deleteById(Employs emp,int eid) {
		Optional<Employs> ist=repo.findById(emp.getEid());
		if(ist.isPresent()) {
			repo.deleteById(eid);
			return true;
		}
		return false;
	}
	

}

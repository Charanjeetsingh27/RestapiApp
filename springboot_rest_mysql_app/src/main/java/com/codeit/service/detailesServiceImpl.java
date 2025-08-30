package com.codeit.service;
import java.io.Serializable;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codeit.binding.detailes;
import com.codeit.repo.DetailesRepository;

@Service
public class detailesServiceImpl implements detailesService {
	
	@Autowired
	private DetailesRepository detailesRepo;

	@Override
	public String upsert(detailes detailes) {

		detailesRepo.save(detailes);  // upsert (insert / update based on primary key)
		return "success";
	}

	@Override
	public detailes getById(Integer id) {
		Optional<detailes> findById = detailesRepo.findById(id);
		
		if(findById.isPresent()) {
			return findById.get();
			
		}
		return null;
	}

	@Override
	public List<detailes> getAlldetailes() {
		return detailesRepo.findAll();
	}

	@Override
	public String deleteById(Integer id) {
		if(detailesRepo.existsById(id)) {
			detailesRepo.deleteById(id);
			return "Delete Success";
		}
		else
		{
			return "No Record Found";
		}
	}

}

package com.codeit.service;

import java.util.List;

import com.codeit.binding.detailes;

public interface detailesService {
	
	public String upsert(detailes detailes);
	public detailes getById(Integer id);
	public List<detailes> getAlldetailes();
	public String deleteById(Integer id);
	
}

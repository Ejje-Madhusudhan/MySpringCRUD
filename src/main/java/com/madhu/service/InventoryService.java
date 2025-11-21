package com.madhu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.madhu.Entitiy.BankDetails;
import com.madhu.repository.InventoryRepository;

@Service
public class InventoryService {
	
	@Autowired
	private InventoryRepository repo;
	
	public BankDetails saveData(BankDetails bd) {
		BankDetails details = repo.save(bd);
		return details;
	}
	
	public List<BankDetails> readData() {
		
		List<BankDetails> b1 = repo.findAll();
		return b1;
	}
	
	

}

package com.madhu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.madhu.Entitiy.BankDetails;
import com.madhu.service.InventoryService;

@Controller
@RequestMapping("/data")
public class Inventorycontroller {
	
	@Autowired
	private InventoryService ser;
	
	@PostMapping("/insert")
	public ResponseEntity<BankDetails> saveAllData(@RequestBody BankDetails bd) {
		BankDetails details = ser.saveData(bd);
		return ResponseEntity.ok(bd);
		
	}
	 @GetMapping("/seedetails")
	public List<BankDetails> getData() {
		
		List<BankDetails> b1 = ser.readData();
		return b1;
		
	}

}

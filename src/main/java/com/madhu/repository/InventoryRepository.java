package com.madhu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.madhu.Entitiy.BankDetails;

@Repository
public interface InventoryRepository extends JpaRepository<BankDetails, Integer> {

}

package com.pss.HospitalManagementSystem.services;

import com.pss.HospitalManagementSystem.models.Bill;
import com.pss.HospitalManagementSystem.repositories.BillRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BillService {

    private static final Logger logger = LoggerFactory.getLogger(BillService.class);

    @Autowired
    private BillRepository billRepository;

    public Page<Bill> getAllBills(int page, int size){
        try {
            logger.info("Attempting to fetch all bills.");
            System.out.println("into service layer");
            Pageable pageable = PageRequest.of(page, size);
            return billRepository.findAll(pageable);
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while fetching all bills: {}", e.getMessage());
            return null;
        }
    }

//    public List<Bill> getAllBills(){
//        try {
//            logger.info("Attempting to fetch all bills.");
//            System.out.println("into service layer");
//            return billRepository.findAll();
//        } catch (Exception e){
//            System.out.println("Error message: "+e.getMessage());
//            logger.error("An error occurred while fetching all bills: {}", e.getMessage());
//            return null;
//        }
//    }

    public Bill getBillById (Long id){
        try {
            logger.info("Attempting to fetch bill with ID: {}", id);
            System.out.println("into service layer");
            Optional<Bill> optionalBill = billRepository.findById(id);
            return optionalBill.orElse(null);
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while fetching bill with ID {}: {}", id, e.getMessage());
            return null;
        }
    }

    public Bill createBill (Bill bill){
        try {
            logger.info("Attempting to create a new bill with details: {}", bill);
            System.out.println("into service layer");
            return billRepository.save(bill);
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while creating a new bill: {}", e.getMessage());
            return null;
        }
    }

    public void deleteBill (Long id){
        try {
            logger.info("Attempting to delete bill with ID: {}", id);
            System.out.println("into service layer");
            billRepository.deleteById(id);
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while deleting bill with ID {}: {}", id, e.getMessage());
        }
    }

    public Bill updateBill (Long id, Bill updatedBill){
        try {
            logger.info("Attempting to update bill with ID: {}", id);
            System.out.println("into service layer");
            Optional<Bill> existingBill = billRepository.findById(id);
            if(existingBill.isPresent()){
                Bill b = existingBill.get();
                b.setAmount(updatedBill.getAmount());
                b.setStatus(updatedBill.getStatus());
                b.setPatientId(updatedBill.getPatientId());
                b.setDate(updatedBill.getDate());
                billRepository.save(b);
                return updatedBill;
            }
            else {
                logger.error("Bill with ID {} not found", id);
                return null;
            }
        } catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while updating bill with ID {}: {}", id, e.getMessage());
            return null;
        }
    }
}
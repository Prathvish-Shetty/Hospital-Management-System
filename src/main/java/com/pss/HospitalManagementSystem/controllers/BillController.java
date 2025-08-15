package com.pss.HospitalManagementSystem.controllers;

import com.pss.HospitalManagementSystem.models.Bill;
import com.pss.HospitalManagementSystem.services.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bills")
public class BillController {

    @Autowired
    private BillService billService;

    @GetMapping
    public Page<Bill> getAllBills(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "2") int size){
        System.out.println("Fetching all bills");
        return billService.getAllBills(page, size);
    }

//    @GetMapping
//    public List<Bill> getAllBills(){
//        System.out.println("Fetching all bills");
//        return billService.getAllBills();
//    }

    @PostMapping
    public Bill createBill(@RequestBody Bill bill){
        System.out.println("Creating bill");
        return billService.createBill(bill);
    }

    @GetMapping("/{id}")
    public Bill getBillById(@PathVariable Long id){
        System.out.println("Fetching bill by ID: "+id);
        return billService.getBillById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteBillBy(@PathVariable Long id){
        System.out.println("Deleting bill with ID: "+id);
        billService.deleteBill(id);
    }

    @PutMapping("/{id}")
    public Bill updateBill(@PathVariable Long id, @RequestBody Bill bill){
        System.out.println("Updating bill with ID: "+id);
        return billService.updateBill(id, bill);
    }
}

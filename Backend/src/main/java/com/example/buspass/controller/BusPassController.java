package com.example.buspass.controller;

import com.example.buspass.model.BusPass;
import com.example.buspass.service.BusPassService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/passes")
public class BusPassController {

	@Autowired
    BusPassService service;
	
    @GetMapping
    public List<BusPass> getAllPasses() {
        return service.getAllBusPasses();
    }

    @GetMapping("/{id}")
    public BusPass getPassById(@PathVariable int id) {
        return service.getBusPassById(id);
    }

    @PostMapping
    public void createPass(@RequestBody BusPass pass) {
        service.createBusPass(pass);
    }

    @PutMapping("/{id}")
    public void updatePass(@PathVariable int id, @RequestBody BusPass pass) {
        service.updateBusPass(id, pass);
    }

    @DeleteMapping("/{id}")
    public void deletePass(@PathVariable int id) {
        service.deleteBusPass(id);
    }
}

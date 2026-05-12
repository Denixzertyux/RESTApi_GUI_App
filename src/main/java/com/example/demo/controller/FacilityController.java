package com.example.demo.controller;

import com.example.demo.entity.Beds;
import com.example.demo.service.FacilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facility")
@CrossOrigin(origins = "*") //
public class FacilityController {

    @Autowired
    private FacilityService facilityService;

    @GetMapping("/beds")
    public List<Beds> getAllBeds() {
        return facilityService.getAllBeds();
    }

    @GetMapping("/beds/available")
    public List<Beds> getAvailable() {
        return facilityService.getAvailableBeds();
    }

    @PutMapping("/beds/{roomId}/{bedNum}/{status}")
    public ResponseEntity<String> updateBed(@PathVariable String roomId, @PathVariable int bedNum, @PathVariable boolean status) {
        facilityService.updateBedStatus(roomId, bedNum, status);
        return ResponseEntity.ok("Bed updated successfully"); //
    }

    @PostMapping("/beds")
    public Beds addBed(@RequestBody Beds bed) {
        return facilityService.saveBed(bed);
    }

    @PutMapping("/beds/{roomId}/{bedNum}")
    public ResponseEntity<Beds> updateBedFull(@PathVariable String roomId, @PathVariable int bedNum, @RequestBody Beds bed) {
        Beds updated = facilityService.updateBed(roomId, bedNum, bed);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/beds/{roomId}/{bedNum}")
    public ResponseEntity<Void> deleteBed(@PathVariable String roomId, @PathVariable int bedNum) {
        facilityService.deleteBed(roomId, bedNum);
        return ResponseEntity.noContent().build();
    }
}
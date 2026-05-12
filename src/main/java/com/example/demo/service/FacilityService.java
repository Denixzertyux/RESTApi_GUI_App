package com.example.demo.service;

import com.example.demo.entity.BedId;
import com.example.demo.entity.Beds;
import com.example.demo.repository.BedRepository;
import com.example.demo.repository.RoomsRepository;
import com.example.demo.repository.WardsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FacilityService {
    @Autowired
    private WardsRepository wardRepo;
    @Autowired private RoomsRepository roomRepo;
    @Autowired private BedRepository bedRepo;

    public List<Beds> getAllBeds() {
        return bedRepo.findAll();
    }

    public List<Beds> getAvailableBeds() {
        return bedRepo.findByOccupiedFalse();
    }

    public Optional<Beds> getBedById(String roomId, int bedNum) {
        BedId id = new BedId(roomId, bedNum);
        return bedRepo.findById(id);
    }

    public Beds saveBed(Beds bed) {
        return bedRepo.save(bed);
    }

    // Logic for the Composite Key
    public void updateBedStatus(String roomId, int bedNum, boolean status) {
        BedId id = new BedId(roomId, bedNum);
        bedRepo.findById(id).ifPresent(bed -> {
            bed.setOccupied(status);
            bedRepo.save(bed);
            
            // Increment/Decrement ward capacity if it exists
            updateWardCapacity(roomId, status);
        });
    }

    private void updateWardCapacity(String roomId, boolean isOccupying) {
        roomRepo.findById(roomId).ifPresent(room -> {
            String wardId = room.getWardId();
            if (wardId != null) {
                wardRepo.findById(wardId).ifPresent(ward -> {
                    // Logic: if occupying, decrease capacity (available beds)
                    // if freeing up, increase capacity
                    if (isOccupying) {
                        ward.setCapacity(Math.max(0, ward.getCapacity() - 1));
                    } else {
                        ward.setCapacity(ward.getCapacity() + 1);
                    }
                    wardRepo.save(ward);
                });
            }
        });
    }

    public Beds updateBed(String roomId, int bedNum, Beds bed) {
        BedId id = new BedId(roomId, bedNum);
        return bedRepo.findById(id).map(existing -> {
            boolean oldStatus = existing.isOccupied();
            existing.setOccupied(bed.isOccupied());
            Beds updated = bedRepo.save(existing);
            
            if (oldStatus != bed.isOccupied()) {
                updateWardCapacity(roomId, bed.isOccupied());
            }
            
            return updated;
        }).orElseGet(() -> {
            // If not found, maybe it's a new bed or ID changed
            return bedRepo.save(bed);
        });
    }

    public void deleteBed(String roomId, int bedNum) {
        BedId id = new BedId(roomId, bedNum);
        bedRepo.deleteById(id);
    }
}

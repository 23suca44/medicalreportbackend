package com.example.medical.controller;

import com.example.medical.model.MedicalRecord;
import com.example.medical.service.MedicalRecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = {
        "http://localhost:3000",
        "http://localhost:3001"
})
@RestController
@RequestMapping("/api/records")
public class MedicalRecordContoller {

    private final MedicalRecordService service;

    public MedicalRecordContoller(MedicalRecordService service) {
        this.service = service;
    }

    @GetMapping
    public List<MedicalRecord> getAll() {
        return service.getAllRecords();
    }

    @PostMapping
    public MedicalRecord create(@RequestBody MedicalRecord record) {
        return service.createRecord(record);
    }

    @PutMapping("/{id}")
    public MedicalRecord update(
            @PathVariable Long id,
            @RequestBody MedicalRecord record) {
        return service.updateRecord(id, record);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteRecord(id);
    }
}

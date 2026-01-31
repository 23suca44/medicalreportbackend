package com.example.medical.service;

import com.example.medical.model.MedicalRecord;
import com.example.medical.repository.MedicalRecordRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicalRecordService {

    private final MedicalRecordRepository repository;

    public MedicalRecordService(MedicalRecordRepository repository) {
        this.repository = repository;
    }

    public List<MedicalRecord> getAllRecords() {
        return repository.findAll();
    }

    public MedicalRecord createRecord(MedicalRecord record) {
        return repository.save(record);
    }

    public MedicalRecord updateRecord(Long id, MedicalRecord record) {
        record.setRecordId(id);
        return repository.save(record);
    }

    public void deleteRecord(Long id) {
        repository.deleteById(id);
    }
}

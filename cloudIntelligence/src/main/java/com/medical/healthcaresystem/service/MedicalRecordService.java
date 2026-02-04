package com.medical.healthcaresystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.medical.healthcaresystem.entity.MedicalRecord;
import com.medical.healthcaresystem.entity.Patient;
import com.medical.healthcaresystem.repository.MedicalRecordRepository;
import com.medical.healthcaresystem.repository.PatientRepository;
import com.medical.healthcaresystem.repository.UserRepository;

@Service
public class MedicalRecordService {

    @Autowired
    private MedicalRecordRepository medicalRepo;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PatientRepository patientRepo;

    public MedicalRecord saveRecord(MedicalRecord record, Long patientId) {

        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        record.setPatient(patient);

        return medicalRepo.save(record);
    }

	public List<MedicalRecord> getRecordsByPatient(Long patientId) {
		// TODO Auto-generated method stub
		return null;
	}

	

   

	
}


    
	
	


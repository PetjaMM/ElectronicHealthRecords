package com.example.electronichealthrecordsehr.ViewHolder;

import androidx.lifecycle.MutableLiveData;

import com.example.electronichealthrecordsehr.Model.Patient;

public class PatientViewModel {
    private final MutableLiveData<Patient> patientData = new MutableLiveData<>();

    public PatientViewModel() {
        patientData.setValue(new Patient()); // Initialize with a new patient object
    }

    public MutableLiveData<Patient> getPatientData() {
        return patientData;
    }
}

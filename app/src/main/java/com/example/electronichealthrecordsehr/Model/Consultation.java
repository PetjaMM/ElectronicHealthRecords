package com.example.electronichealthrecordsehr.Model;

import java.util.Date;


    public class Consultation {

        // --- Fields ---

        // Metadata
        private long consultationId;
        private long patientId;
        private long doctorId;
        private Date consultationDate;

        // Vitals from the input fields
        private String bloodPressure; // e.g., "120/80"
        private int heartRate;
        private double temperature;
        private int spo2; // Oxygen saturation

        // Consultation notes
        private String chiefComplaint;
        private String diagnosis;
        private String generalNotes;

        // List of prescribed medications



        // --- Constructor ---

        public Consultation() {

            this.consultationDate = new Date(); // Default to current time
        }


        // --- Getters and Setters ---

        public long getConsultationId() {
            return consultationId;
        }

        public void setConsultationId(long consultationId) {
            this.consultationId = consultationId;
        }

        public long getPatientId() {
            return patientId;
        }

        public void setPatientId(long patientId) {
            this.patientId = patientId;
        }

        public long getDoctorId() {
            return doctorId;
        }

        public void setDoctorId(long doctorId) {
            this.doctorId = doctorId;
        }

        public Date getConsultationDate() {
            return consultationDate;
        }

        public void setConsultationDate(Date consultationDate) {
            this.consultationDate = consultationDate;
        }

        public String getBloodPressure() {
            return bloodPressure;
        }

        public void setBloodPressure(String bloodPressure) {
            this.bloodPressure = bloodPressure;
        }

        public int getHeartRate() {
            return heartRate;
        }

        public void setHeartRate(int heartRate) {
            this.heartRate = heartRate;
        }

        public double getTemperature() {
            return temperature;
        }

        public void setTemperature(double temperature) {
            this.temperature = temperature;
        }

        public int getSpo2() {
            return spo2;
        }

        public void setSpo2(int spo2) {
            this.spo2 = spo2;
        }

        public String getChiefComplaint() {
            return chiefComplaint;
        }

        public void setChiefComplaint(String chiefComplaint) {
            this.chiefComplaint = chiefComplaint;
        }

        public String getDiagnosis() {
            return diagnosis;
        }

        public void setDiagnosis(String diagnosis) {
            this.diagnosis = diagnosis;
        }

        public String getGeneralNotes() {
            return generalNotes;
        }

        public void setGeneralNotes(String generalNotes) {
            this.generalNotes = generalNotes;
        }


    }


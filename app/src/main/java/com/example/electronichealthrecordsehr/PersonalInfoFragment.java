package com.example.electronichealthrecordsehr;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.electronichealthrecordsehr.Model.Patient;
import com.example.electronichealthrecordsehr.ViewHolder.PatientViewModel;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class PersonalInfoFragment extends Fragment {

    private PatientViewModel viewModel;
    private TextInputEditText etFirstName, etDateOfBirth; // etc. for all fields

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_personal_info, container, false);

        // Initialize ViewModel
        viewModel = new ViewModelProvider(requireActivity()).get(PatientViewModel.class);

        // Find views
        etFirstName = view.findViewById(R.id.etFirstName);
        etDateOfBirth = view.findViewById(R.id.etDateOfBirth);
        // ... find other views

        // Set up listeners
        etDateOfBirth.setOnClickListener(v -> showDatePicker());

        // Update ViewModel as user types
        etFirstName.addTextChangedListener(new TextWatcher() {
            // ... afterTextChanged ...
            @Override
            public void afterTextChanged(Editable s) {
                Patient patient = viewModel.getPatientData().getValue();
                if (patient != null) {
                    patient.setFirstName(s.toString());
                    viewModel.getPatientData().setValue(patient);
                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }
            // ... before and onTextChanged (can be empty)
        });

        // ... add TextWatchers for all other EditTexts ...

        return view;
    }

    private void showDatePicker() {
        MaterialDatePicker<Long> datePicker = MaterialDatePicker.Builder.datePicker()
                .setTitleText("Select Date of Birth")
                .build();

        datePicker.addOnPositiveButtonClickListener(selection -> {
            // Update the EditText and ViewModel
            Date date = new Date(selection);
            SimpleDateFormat format = new SimpleDateFormat("MMM d, yyyy", Locale.getDefault());
            etDateOfBirth.setText(format.format(date));

            Patient patient = viewModel.getPatientData().getValue();
            if (patient != null) {
                patient.setDateOfBirth(date);
                viewModel.getPatientData().setValue(patient);
            }
        });

        datePicker.show(getParentFragmentManager(), "DATE_PICKER");
    }
}
package com.rotem.myfoodbridge;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class Business extends Fragment {

    private EditText etFoodType, etWeight, etPickupTime, etNotes;
    private Button btnSubmitDonation;

    public Business() {
        // חובה להשאיר בנאי ריק
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // מחבר את קובץ העיצוב fragment_business.xml ל-Fragment
        View view = inflater.inflate(R.layout.fragment_business, container, false);

        // שימי לב שב-Fragment כותבים view.findViewById במקום רק findViewById
        etFoodType = view.findViewById(R.id.etFoodType);
        etWeight = view.findViewById(R.id.etWeight);
        etPickupTime = view.findViewById(R.id.etPickupTime);
        etNotes = view.findViewById(R.id.etNotes);
        btnSubmitDonation = view.findViewById(R.id.btnSubmitDonation);

        // מה קורה כשלוחצים על כפתור פרסום התרומה
        btnSubmitDonation.setOnClickListener(v -> {
            String foodType = etFoodType.getText().toString().trim();
            String weight = etWeight.getText().toString().trim();
            String pickupTime = etPickupTime.getText().toString().trim();

            if (foodType.isEmpty() || weight.isEmpty() || pickupTime.isEmpty()) {
                Toast.makeText(getContext(), "נא למלא סוג מזון, משקל ושעת איסוף", Toast.LENGTH_SHORT).show();
                return;
            }

            // כאן בהמשך נוסיף את השמירה ל-Firebase
            Toast.makeText(getContext(), "התרומה פורסמה בהצלחה!", Toast.LENGTH_SHORT).show();
        });

        return view;
    }
}
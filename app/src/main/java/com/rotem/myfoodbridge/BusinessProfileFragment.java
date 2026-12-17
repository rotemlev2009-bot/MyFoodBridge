package com.rotem.myfoodbridge;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class BusinessProfileFragment extends Fragment {

    private TextView tvBusinessNameProfile, tvBusinessEmailProfile,
            tvBusinessAddressProfile, tvBusinessPhoneProfile;
    private Button btnEditProfile, btnLogout;

    public BusinessProfileFragment() {
        // חובה להשאיר בנאי ריק
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_business_profile, container, false);

        tvBusinessNameProfile = view.findViewById(R.id.tvBusinessNameProfile);
        tvBusinessEmailProfile = view.findViewById(R.id.tvBusinessEmailProfile);
        tvBusinessAddressProfile = view.findViewById(R.id.tvBusinessAddressProfile);
        tvBusinessPhoneProfile = view.findViewById(R.id.tvBusinessPhoneProfile);
        btnEditProfile = view.findViewById(R.id.btnEditProfile);
        btnLogout = view.findViewById(R.id.btnLogout);


        btnEditProfile.setOnClickListener(v -> {
            Toast.makeText(getContext(), "עריכת פרטים תיפתח כאן בהמשך", Toast.LENGTH_SHORT).show();
        });

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), MainActivity.class);
            startActivity(intent);
            if (getActivity() != null) {
                getActivity().finish();
            }
        });

        return view;
    }
}
package com.rotem.myfoodbridge;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class BusinessHistoryFragment extends Fragment {

    private TextView tvTotalKgHistory, tvTotalDonationsHistory;

    public BusinessHistoryFragment() {
        // חובה להשאיר בנאי ריק
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_business_history, container, false);

        tvTotalKgHistory = view.findViewById(R.id.tvTotalKgHistory);
        tvTotalDonationsHistory = view.findViewById(R.id.tvTotalDonationsHistory);

        return view;
    }
}
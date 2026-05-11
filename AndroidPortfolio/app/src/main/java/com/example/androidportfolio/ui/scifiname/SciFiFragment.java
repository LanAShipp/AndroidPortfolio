package com.example.androidportfolio.ui.scifiname;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.androidportfolio.databinding.FragmentScifiBinding;

public class SciFiFragment extends Fragment {

    private FragmentScifiBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentScifiBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        //////////////////// SciFi Code /////////////////////
        EditText FIName = binding.FirstTXT;
        EditText LAName = binding.LastTXT;
        EditText CIName = binding.CityTXT;
        EditText SCName = binding.SchoolTXT;
        EditText PEName = binding.PetTXT;
        EditText SICHName = binding.SibCharTXT;
        Button GenBTN = binding.GenerateBTN;
        TextView FinTXT = binding.FinalTXT;

        GenBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String first = FIName.getText().toString();
                String last = LAName.getText().toString();
                String city = CIName.getText().toString();
                String school = SCName.getText().toString();

                String PE = PEName.getText().toString();
                String SICH = SICHName.getText().toString();

                String SciFiName = first.substring(0,2)+last.substring(0,3);
                String SciFiLName = city.substring(0,2)+school.substring(0,3);

                FinTXT.setText(String.format("%s %s From the planet %s %s", SciFiName, SciFiLName, PE, SICH));
            }
        });

        /////////////////// End of Code ////////////////////
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
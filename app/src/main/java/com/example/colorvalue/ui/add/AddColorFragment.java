package com.example.colorvalue.ui.add;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.example.colorvalue.R;
import com.example.colorvalue.data.model.ColorEntity;
import com.example.colorvalue.databinding.FragmentAddColorBinding;
import com.example.colorvalue.viewmodel.ColorViewModel;

public class AddColorFragment extends Fragment {

    private FragmentAddColorBinding binding;
    private ColorViewModel viewModel;

    private int r = 50, g = 152, b = 79; // default green like screenshot

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentAddColorBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(ColorViewModel.class);

        setupSeekBars();
        updateColorPreview();

        binding.btnAddColor.setOnClickListener(v -> saveColor());
    }

    private void setupSeekBars() {
        binding.seekBarR.setMax(255);
        binding.seekBarG.setMax(255);
        binding.seekBarB.setMax(255);

        binding.seekBarR.setProgress(r);
        binding.seekBarG.setProgress(g);
        binding.seekBarB.setProgress(b);

        SeekBar.OnSeekBarChangeListener listener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (seekBar.getId() == R.id.seekBarR) r = progress;
                else if (seekBar.getId() == R.id.seekBarG) g = progress;
                else if (seekBar.getId() == R.id.seekBarB) b = progress;
                updateColorPreview();
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        };

        binding.seekBarR.setOnSeekBarChangeListener(listener);
        binding.seekBarG.setOnSeekBarChangeListener(listener);
        binding.seekBarB.setOnSeekBarChangeListener(listener);
    }

    private void updateColorPreview() {
        int color = Color.rgb(r, g, b);
        binding.colorPreview.setBackgroundColor(color);
        String hex = String.format("#%02X%02X%02X", r, g, b);
        binding.tvHexPreview.setText(hex);
    }

    private void saveColor() {
        String hex = String.format("#%02X%02X%02X", r, g, b);
        String name = binding.etColorName.getText().toString().trim();

        ColorEntity color = new ColorEntity(r, g, b, hex, name);
        viewModel.insert(color);

        Toast.makeText(requireContext(), "Color saved!", Toast.LENGTH_SHORT).show();
        Navigation.findNavController(requireView()).navigateUp();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

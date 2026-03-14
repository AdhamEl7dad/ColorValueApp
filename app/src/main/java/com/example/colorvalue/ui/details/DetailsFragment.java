package com.example.colorvalue.ui.details;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.MenuProvider;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.example.colorvalue.R;
import com.example.colorvalue.databinding.FragmentDetailsBinding;
import com.example.colorvalue.viewmodel.ColorViewModel;

public class DetailsFragment extends Fragment {

    private FragmentDetailsBinding binding;
    private ColorViewModel viewModel;
    private int colorId;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentDetailsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(ColorViewModel.class);

        if (getArguments() != null) {
            colorId = getArguments().getInt("colorId", -1);
        }

        observeColor();
        setupDeleteMenu();
    }

    private void observeColor() {
        viewModel.getColorById(colorId).observe(getViewLifecycleOwner(), color -> {
            if (color != null) {
                try {
                    binding.colorDisplay.setBackgroundColor(Color.parseColor(color.getHexCode()));
                } catch (Exception e) {
                    binding.colorDisplay.setBackgroundColor(Color.GRAY);
                }
                binding.tvHexCode.setText(color.getHexCode());
                String name = color.getColorName();
                if (name != null && !name.isEmpty()) {
                    binding.tvColorName.setText(name);
                    binding.tvColorName.setVisibility(View.VISIBLE);
                } else {
                    binding.tvColorName.setVisibility(View.GONE);
                }
            }
        });
    }

    private void setupDeleteMenu() {
        requireActivity().addMenuProvider(new MenuProvider() {
            @Override
            public void onCreateMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
                menuInflater.inflate(R.menu.menu_details, menu);
            }

            @Override
            public boolean onMenuItemSelected(@NonNull MenuItem menuItem) {
                if (menuItem.getItemId() == R.id.action_delete) {
                    deleteAndNavigateBack();
                    return true;
                }
                return false;
            }
        }, getViewLifecycleOwner(), Lifecycle.State.RESUMED);
    }

    private void deleteAndNavigateBack() {
        viewModel.getColorById(colorId).observe(getViewLifecycleOwner(), color -> {
            if (color != null) {
                viewModel.delete(color);
                Navigation.findNavController(requireView()).navigateUp();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

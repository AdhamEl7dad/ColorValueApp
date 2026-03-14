package com.example.colorvalue.ui.main;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.colorvalue.R;
import com.example.colorvalue.databinding.FragmentMainBinding;
import com.example.colorvalue.viewmodel.ColorViewModel;

public class MainFragment extends Fragment {

    private FragmentMainBinding binding;
    private ColorViewModel viewModel;
    private ColorAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentMainBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(ColorViewModel.class);

        setupRecyclerView();
        observeColors();

        binding.fabAddColor.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.action_mainFragment_to_addColorFragment)
        );
    }

    private void setupRecyclerView() {
        adapter = new ColorAdapter();
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerView.setAdapter(adapter);

        adapter.setOnItemClickListener(color -> {
            Bundle args = new Bundle();
            args.putInt("colorId", color.getId());
            Navigation.findNavController(requireView())
                    .navigate(R.id.action_mainFragment_to_detailsFragment, args);
        });

        adapter.setOnDeleteClickListener(color -> viewModel.delete(color));
    }

    private void observeColors() {
        viewModel.getAllColors().observe(getViewLifecycleOwner(), colors -> {
            adapter.submitList(colors);
            binding.tvEmpty.setVisibility(colors.isEmpty() ? View.VISIBLE : View.GONE);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

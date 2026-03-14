package com.example.colorvalue.ui.main;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.colorvalue.R;
import com.example.colorvalue.data.model.ColorEntity;

public class ColorAdapter extends ListAdapter<ColorEntity, ColorAdapter.ColorViewHolder> {

    private OnItemClickListener clickListener;
    private OnDeleteClickListener deleteListener;

    public interface OnItemClickListener {
        void onItemClick(ColorEntity color);
    }

    public interface OnDeleteClickListener {
        void onDeleteClick(ColorEntity color);
    }

    public ColorAdapter() {
        super(DIFF_CALLBACK);
    }

    private static final DiffUtil.ItemCallback<ColorEntity> DIFF_CALLBACK =
            new DiffUtil.ItemCallback<ColorEntity>() {
                @Override
                public boolean areItemsTheSame(@NonNull ColorEntity oldItem, @NonNull ColorEntity newItem) {
                    return oldItem.getId() == newItem.getId();
                }

                @Override
                public boolean areContentsTheSame(@NonNull ColorEntity oldItem, @NonNull ColorEntity newItem) {
                    return oldItem.getHexCode().equals(newItem.getHexCode())
                            && oldItem.getColorName().equals(newItem.getColorName());
                }
            };

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.clickListener = listener;
    }

    public void setOnDeleteClickListener(OnDeleteClickListener listener) {
        this.deleteListener = listener;
    }

    @NonNull
    @Override
    public ColorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_color, parent, false);
        return new ColorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ColorViewHolder holder, int position) {
        ColorEntity color = getItem(position);
        holder.bind(color);
    }

    class ColorViewHolder extends RecyclerView.ViewHolder {
        private final View colorBackground;
        private final TextView tvHexCode;
        private final ImageButton btnDelete;

        ColorViewHolder(@NonNull View itemView) {
            super(itemView);
            colorBackground = itemView.findViewById(R.id.colorBackground);
            tvHexCode = itemView.findViewById(R.id.tvHexCode);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }

        void bind(ColorEntity color) {
            tvHexCode.setText(color.getHexCode());
            try {
                colorBackground.setBackgroundColor(Color.parseColor(color.getHexCode()));
            } catch (Exception e) {
                colorBackground.setBackgroundColor(Color.GRAY);
            }

            itemView.setOnClickListener(v -> {
                if (clickListener != null) clickListener.onItemClick(color);
            });

            btnDelete.setOnClickListener(v -> {
                if (deleteListener != null) deleteListener.onDeleteClick(color);
            });
        }
    }
}

package com.maxkeppeler.sheets.options.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.maxkeppeler.sheets.core.views.SheetsContent;
import com.maxkeppeler.sheets.options.R;

/* loaded from: classes5.dex */
public final class SheetsOptionsGridItemBinding implements ViewBinding {
    public final ImageView icon;
    public final ConstraintLayout optionContainer;
    public final ConstraintLayout root;
    private final ConstraintLayout rootView;
    public final SheetsContent subtitle;
    public final SheetsContent title;

    private SheetsOptionsGridItemBinding(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, SheetsContent sheetsContent, SheetsContent sheetsContent2) {
        this.rootView = constraintLayout;
        this.icon = imageView;
        this.optionContainer = constraintLayout2;
        this.root = constraintLayout3;
        this.subtitle = sheetsContent;
        this.title = sheetsContent2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static SheetsOptionsGridItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SheetsOptionsGridItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.sheets_options_grid_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static SheetsOptionsGridItemBinding bind(View view) {
        int i = R.id.icon;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = R.id.optionContainer;
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
            if (constraintLayout != null) {
                ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                i = R.id.subtitle;
                SheetsContent sheetsContent = (SheetsContent) view.findViewById(i);
                if (sheetsContent != null) {
                    i = R.id.title;
                    SheetsContent sheetsContent2 = (SheetsContent) view.findViewById(i);
                    if (sheetsContent2 != null) {
                        return new SheetsOptionsGridItemBinding(constraintLayout2, imageView, constraintLayout, constraintLayout2, sheetsContent, sheetsContent2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}

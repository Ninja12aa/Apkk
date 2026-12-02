package com.maxkeppeler.sheets.options.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.maxkeppeler.sheets.core.views.SheetsContent;
import com.maxkeppeler.sheets.options.R;

/* loaded from: classes5.dex */
public final class SheetsOptionsStatusBinding implements ViewBinding {
    public final SheetsContent minimumLabel;
    private final ConstraintLayout rootView;
    public final SheetsContent selectionLabel;
    public final ConstraintLayout status;

    private SheetsOptionsStatusBinding(ConstraintLayout constraintLayout, SheetsContent sheetsContent, SheetsContent sheetsContent2, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.minimumLabel = sheetsContent;
        this.selectionLabel = sheetsContent2;
        this.status = constraintLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static SheetsOptionsStatusBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SheetsOptionsStatusBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.sheets_options_status, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static SheetsOptionsStatusBinding bind(View view) {
        int i = R.id.minimumLabel;
        SheetsContent sheetsContent = (SheetsContent) view.findViewById(i);
        if (sheetsContent != null) {
            i = R.id.selectionLabel;
            SheetsContent sheetsContent2 = (SheetsContent) view.findViewById(i);
            if (sheetsContent2 != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                return new SheetsOptionsStatusBinding(constraintLayout, sheetsContent, sheetsContent2, constraintLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}

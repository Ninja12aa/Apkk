package com.maxkeppeler.sheets.options.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.maxkeppeler.sheets.core.views.SheetsRecyclerView;
import com.maxkeppeler.sheets.options.R;

/* loaded from: classes5.dex */
public final class SheetsOptionsBinding implements ViewBinding {
    public final SheetsRecyclerView optionsRecyclerView;
    private final ConstraintLayout rootView;
    public final SheetsOptionsStatusBinding status;

    private SheetsOptionsBinding(ConstraintLayout constraintLayout, SheetsRecyclerView sheetsRecyclerView, SheetsOptionsStatusBinding sheetsOptionsStatusBinding) {
        this.rootView = constraintLayout;
        this.optionsRecyclerView = sheetsRecyclerView;
        this.status = sheetsOptionsStatusBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static SheetsOptionsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SheetsOptionsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.sheets_options, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static SheetsOptionsBinding bind(View view) {
        View findViewById;
        int i = R.id.optionsRecyclerView;
        SheetsRecyclerView sheetsRecyclerView = (SheetsRecyclerView) view.findViewById(i);
        if (sheetsRecyclerView != null && (findViewById = view.findViewById((i = R.id.status))) != null) {
            return new SheetsOptionsBinding((ConstraintLayout) view, sheetsRecyclerView, SheetsOptionsStatusBinding.bind(findViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}

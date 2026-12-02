package com.maxkeppeler.sheets.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.maxkeppeler.sheets.R;
import com.maxkeppeler.sheets.core.views.SheetsHandle;

/* loaded from: classes5.dex */
public final class SheetsBaseBinding implements ViewBinding {
    public final SheetsViewButtonsBinding buttons;
    public final SheetsHandle handle;
    public final LinearLayout layout;
    private final ConstraintLayout rootView;
    public final SheetsViewTopBinding top;

    private SheetsBaseBinding(ConstraintLayout constraintLayout, SheetsViewButtonsBinding sheetsViewButtonsBinding, SheetsHandle sheetsHandle, LinearLayout linearLayout, SheetsViewTopBinding sheetsViewTopBinding) {
        this.rootView = constraintLayout;
        this.buttons = sheetsViewButtonsBinding;
        this.handle = sheetsHandle;
        this.layout = linearLayout;
        this.top = sheetsViewTopBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static SheetsBaseBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SheetsBaseBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.sheets_base, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static SheetsBaseBinding bind(View view) {
        View findViewById;
        int i = R.id.buttons;
        View findViewById2 = view.findViewById(i);
        if (findViewById2 != null) {
            SheetsViewButtonsBinding bind = SheetsViewButtonsBinding.bind(findViewById2);
            i = R.id.handle;
            SheetsHandle sheetsHandle = (SheetsHandle) view.findViewById(i);
            if (sheetsHandle != null) {
                i = R.id.layout;
                LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
                if (linearLayout != null && (findViewById = view.findViewById((i = R.id.top))) != null) {
                    return new SheetsBaseBinding((ConstraintLayout) view, bind, sheetsHandle, linearLayout, SheetsViewTopBinding.bind(findViewById));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}

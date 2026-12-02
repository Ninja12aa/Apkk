package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class FragmentBottomSheetCustomizeBinding extends ViewDataBinding {
    public final RecyclerView rvBottomSheet;
    public final TextView tvCancelBottomSheet;
    public final TextView tvTitleBottomSheet;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentBottomSheetCustomizeBinding(Object obj, View view, int i, RecyclerView recyclerView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.rvBottomSheet = recyclerView;
        this.tvCancelBottomSheet = textView;
        this.tvTitleBottomSheet = textView2;
    }

    public static FragmentBottomSheetCustomizeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentBottomSheetCustomizeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentBottomSheetCustomizeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_bottom_sheet_customize, viewGroup, z, obj);
    }

    public static FragmentBottomSheetCustomizeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentBottomSheetCustomizeBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentBottomSheetCustomizeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_bottom_sheet_customize, null, false, obj);
    }

    public static FragmentBottomSheetCustomizeBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentBottomSheetCustomizeBinding bind(View view, Object obj) {
        return (FragmentBottomSheetCustomizeBinding) bind(obj, view, R.layout.fragment_bottom_sheet_customize);
    }
}

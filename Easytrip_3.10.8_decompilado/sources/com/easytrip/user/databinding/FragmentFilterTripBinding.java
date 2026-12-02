package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentFilterTripBinding extends ViewDataBinding {
    public final Button btnFilterTrip;
    public final Button btnLastMonth;
    public final MaterialCardView cardDateInputFirstRange;
    public final MaterialCardView cardDateInputSecondRange;
    public final TextView dateInputFirstRange;
    public final TextView dateInputSecondRange;
    public final AutoCompleteTextView operationsStatusAutocompleteTextview;
    public final TextInputLayout operationsStatusInputLayout;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentFilterTripBinding(Object obj, View view, int i, Button button, Button button2, MaterialCardView materialCardView, MaterialCardView materialCardView2, TextView textView, TextView textView2, AutoCompleteTextView autoCompleteTextView, TextInputLayout textInputLayout) {
        super(obj, view, i);
        this.btnFilterTrip = button;
        this.btnLastMonth = button2;
        this.cardDateInputFirstRange = materialCardView;
        this.cardDateInputSecondRange = materialCardView2;
        this.dateInputFirstRange = textView;
        this.dateInputSecondRange = textView2;
        this.operationsStatusAutocompleteTextview = autoCompleteTextView;
        this.operationsStatusInputLayout = textInputLayout;
    }

    public static FragmentFilterTripBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentFilterTripBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentFilterTripBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_filter_trip, viewGroup, z, obj);
    }

    public static FragmentFilterTripBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentFilterTripBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentFilterTripBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_filter_trip, null, false, obj);
    }

    public static FragmentFilterTripBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentFilterTripBinding bind(View view, Object obj) {
        return (FragmentFilterTripBinding) bind(obj, view, R.layout.fragment_filter_trip);
    }
}

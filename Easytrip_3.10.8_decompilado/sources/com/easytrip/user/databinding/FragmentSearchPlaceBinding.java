package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.easytrip.user.R;
import com.easytrip.user.cases.myroute.searchplace.SearchPlaceViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentSearchPlaceBinding extends ViewDataBinding {
    public final ConstraintLayout clContainerListResultSearchPlace;
    public final ProgressBar loader;

    @Bindable
    protected SearchPlaceViewModel mViewModel;
    public final RecyclerView rvSearchPlacesResult;
    public final TextInputEditText tietSelectDirection;
    public final TextInputLayout tilSelectDirection;

    public abstract void setViewModel(SearchPlaceViewModel searchPlaceViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentSearchPlaceBinding(Object obj, View view, int i, ConstraintLayout constraintLayout, ProgressBar progressBar, RecyclerView recyclerView, TextInputEditText textInputEditText, TextInputLayout textInputLayout) {
        super(obj, view, i);
        this.clContainerListResultSearchPlace = constraintLayout;
        this.loader = progressBar;
        this.rvSearchPlacesResult = recyclerView;
        this.tietSelectDirection = textInputEditText;
        this.tilSelectDirection = textInputLayout;
    }

    public SearchPlaceViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentSearchPlaceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSearchPlaceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentSearchPlaceBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_search_place, viewGroup, z, obj);
    }

    public static FragmentSearchPlaceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSearchPlaceBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentSearchPlaceBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_search_place, null, false, obj);
    }

    public static FragmentSearchPlaceBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSearchPlaceBinding bind(View view, Object obj) {
        return (FragmentSearchPlaceBinding) bind(obj, view, R.layout.fragment_search_place);
    }
}

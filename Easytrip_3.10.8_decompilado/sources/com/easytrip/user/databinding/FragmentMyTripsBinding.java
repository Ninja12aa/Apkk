package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class FragmentMyTripsBinding extends ViewDataBinding {
    public final Button btnFilterTrip;
    public final ProgressBar loader;
    public final NestedScrollView nsvMyTrips;
    public final LinearLayout relativeRecycler;
    public final RecyclerView rvMyTrips;
    public final SwipeRefreshLayout swipeRefreshLayout;
    public final TextView tvNotTrips;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentMyTripsBinding(Object obj, View view, int i, Button button, ProgressBar progressBar, NestedScrollView nestedScrollView, LinearLayout linearLayout, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, TextView textView) {
        super(obj, view, i);
        this.btnFilterTrip = button;
        this.loader = progressBar;
        this.nsvMyTrips = nestedScrollView;
        this.relativeRecycler = linearLayout;
        this.rvMyTrips = recyclerView;
        this.swipeRefreshLayout = swipeRefreshLayout;
        this.tvNotTrips = textView;
    }

    public static FragmentMyTripsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyTripsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentMyTripsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_my_trips, viewGroup, z, obj);
    }

    public static FragmentMyTripsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyTripsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentMyTripsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_my_trips, null, false, obj);
    }

    public static FragmentMyTripsBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyTripsBinding bind(View view, Object obj) {
        return (FragmentMyTripsBinding) bind(obj, view, R.layout.fragment_my_trips);
    }
}

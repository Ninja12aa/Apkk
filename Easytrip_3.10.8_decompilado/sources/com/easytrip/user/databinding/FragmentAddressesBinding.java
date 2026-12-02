package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public abstract class FragmentAddressesBinding extends ViewDataBinding {
    public final MaterialCardView btnAddNewAddresses;
    public final ImageView imgAddNewAddresses;
    public final NestedScrollView nestedScroll;
    public final RelativeLayout relativeRecycler;
    public final RecyclerView rvAddresses;
    public final SwipeRefreshLayout swipeRefreshLayout;
    public final TextView txtAddNewAddresses;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentAddressesBinding(Object obj, View view, int i, MaterialCardView materialCardView, ImageView imageView, NestedScrollView nestedScrollView, RelativeLayout relativeLayout, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, TextView textView) {
        super(obj, view, i);
        this.btnAddNewAddresses = materialCardView;
        this.imgAddNewAddresses = imageView;
        this.nestedScroll = nestedScrollView;
        this.relativeRecycler = relativeLayout;
        this.rvAddresses = recyclerView;
        this.swipeRefreshLayout = swipeRefreshLayout;
        this.txtAddNewAddresses = textView;
    }

    public static FragmentAddressesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAddressesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentAddressesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_addresses, viewGroup, z, obj);
    }

    public static FragmentAddressesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAddressesBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentAddressesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_addresses, null, false, obj);
    }

    public static FragmentAddressesBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAddressesBinding bind(View view, Object obj) {
        return (FragmentAddressesBinding) bind(obj, view, R.layout.fragment_addresses);
    }
}

package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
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
public abstract class FragmentAddressesInvoicesBinding extends ViewDataBinding {
    public final MaterialCardView btnAddConfigAutomaticRecharge;
    public final MaterialCardView btnAddNewAddressInvoice;
    public final ImageView imgActiveNewTag;
    public final ProgressBar loaderAddress;
    public final NestedScrollView nestedScroll;
    public final RelativeLayout relativeRecycler;
    public final RecyclerView rvAddressesInvoices;
    public final SwipeRefreshLayout swipeRefreshLayout;
    public final TextView txtActiveNewTag;
    public final TextView txtConfigAutomaticRecharge;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentAddressesInvoicesBinding(Object obj, View view, int i, MaterialCardView materialCardView, MaterialCardView materialCardView2, ImageView imageView, ProgressBar progressBar, NestedScrollView nestedScrollView, RelativeLayout relativeLayout, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.btnAddConfigAutomaticRecharge = materialCardView;
        this.btnAddNewAddressInvoice = materialCardView2;
        this.imgActiveNewTag = imageView;
        this.loaderAddress = progressBar;
        this.nestedScroll = nestedScrollView;
        this.relativeRecycler = relativeLayout;
        this.rvAddressesInvoices = recyclerView;
        this.swipeRefreshLayout = swipeRefreshLayout;
        this.txtActiveNewTag = textView;
        this.txtConfigAutomaticRecharge = textView2;
    }

    public static FragmentAddressesInvoicesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAddressesInvoicesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentAddressesInvoicesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_addresses_invoices, viewGroup, z, obj);
    }

    public static FragmentAddressesInvoicesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAddressesInvoicesBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentAddressesInvoicesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_addresses_invoices, null, false, obj);
    }

    public static FragmentAddressesInvoicesBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAddressesInvoicesBinding bind(View view, Object obj) {
        return (FragmentAddressesInvoicesBinding) bind(obj, view, R.layout.fragment_addresses_invoices);
    }
}

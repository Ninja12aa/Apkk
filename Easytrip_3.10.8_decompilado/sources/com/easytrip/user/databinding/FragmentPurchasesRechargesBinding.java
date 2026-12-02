package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public abstract class FragmentPurchasesRechargesBinding extends ViewDataBinding {
    public final Button btnFilterPurchasesRecharges;
    public final MaterialCardView cardCurrentBalance;
    public final ConstraintLayout clContainerNotice;
    public final TextView currentlyCreditLabel;
    public final TextView currentlyCreditValue;
    public final NestedScrollView nestedScroll;
    public final RelativeLayout relativeRecycler;
    public final RecyclerView rvPurchasesRecharges;
    public final SwipeRefreshLayout swipeRefreshLayout;
    public final TextView tvNotRecharges;
    public final TextView tvNotice;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentPurchasesRechargesBinding(Object obj, View view, int i, Button button, MaterialCardView materialCardView, ConstraintLayout constraintLayout, TextView textView, TextView textView2, NestedScrollView nestedScrollView, RelativeLayout relativeLayout, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.btnFilterPurchasesRecharges = button;
        this.cardCurrentBalance = materialCardView;
        this.clContainerNotice = constraintLayout;
        this.currentlyCreditLabel = textView;
        this.currentlyCreditValue = textView2;
        this.nestedScroll = nestedScrollView;
        this.relativeRecycler = relativeLayout;
        this.rvPurchasesRecharges = recyclerView;
        this.swipeRefreshLayout = swipeRefreshLayout;
        this.tvNotRecharges = textView3;
        this.tvNotice = textView4;
    }

    public static FragmentPurchasesRechargesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentPurchasesRechargesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentPurchasesRechargesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_purchases_recharges, viewGroup, z, obj);
    }

    public static FragmentPurchasesRechargesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentPurchasesRechargesBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentPurchasesRechargesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_purchases_recharges, null, false, obj);
    }

    public static FragmentPurchasesRechargesBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentPurchasesRechargesBinding bind(View view, Object obj) {
        return (FragmentPurchasesRechargesBinding) bind(obj, view, R.layout.fragment_purchases_recharges);
    }
}

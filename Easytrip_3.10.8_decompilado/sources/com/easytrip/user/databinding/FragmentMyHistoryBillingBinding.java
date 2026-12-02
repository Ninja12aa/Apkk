package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.easytrip.user.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public abstract class FragmentMyHistoryBillingBinding extends ViewDataBinding {
    public final MaterialButton btnFilterBilling;
    public final MaterialButton btnGoBillingData;
    public final MaterialCardView cardBillingConfig;
    public final ConstraintLayout clContainerNotice;
    public final ImageView currentlyCreditLabel;
    public final TextView currentlyCreditValue;
    public final NestedScrollView nestedScroll;
    public final RelativeLayout relativeRecycler;
    public final RecyclerView rvBillingInvoices;
    public final SwipeRefreshLayout swipeRefreshLayout;
    public final TextView tvNotice;
    public final TextView txtMessageBilling;
    public final TextView txtNoBillingInvoices;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentMyHistoryBillingBinding(Object obj, View view, int i, MaterialButton materialButton, MaterialButton materialButton2, MaterialCardView materialCardView, ConstraintLayout constraintLayout, ImageView imageView, TextView textView, NestedScrollView nestedScrollView, RelativeLayout relativeLayout, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.btnFilterBilling = materialButton;
        this.btnGoBillingData = materialButton2;
        this.cardBillingConfig = materialCardView;
        this.clContainerNotice = constraintLayout;
        this.currentlyCreditLabel = imageView;
        this.currentlyCreditValue = textView;
        this.nestedScroll = nestedScrollView;
        this.relativeRecycler = relativeLayout;
        this.rvBillingInvoices = recyclerView;
        this.swipeRefreshLayout = swipeRefreshLayout;
        this.tvNotice = textView2;
        this.txtMessageBilling = textView3;
        this.txtNoBillingInvoices = textView4;
    }

    public static FragmentMyHistoryBillingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyHistoryBillingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentMyHistoryBillingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_my_history_billing, viewGroup, z, obj);
    }

    public static FragmentMyHistoryBillingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyHistoryBillingBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentMyHistoryBillingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_my_history_billing, null, false, obj);
    }

    public static FragmentMyHistoryBillingBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyHistoryBillingBinding bind(View view, Object obj) {
        return (FragmentMyHistoryBillingBinding) bind(obj, view, R.layout.fragment_my_history_billing);
    }
}

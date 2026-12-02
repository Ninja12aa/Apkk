package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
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
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentMyBillingBinding extends ViewDataBinding {
    public final MaterialButton btnGoBillingData;
    public final MaterialCardView cardBillingConfig;
    public final MaterialCardView cardCurrentBalance;
    public final ConstraintLayout clContainerNotice;
    public final TextView currentlyCreditLabel;
    public final TextView currentlyCreditValue;
    public final ImageView imgConfigAutomaticBilling;
    public final NestedScrollView nestedScroll;
    public final AutoCompleteTextView operationsStatusAutocompleteTextview;
    public final TextInputLayout operationsStatusInputLayout;
    public final RelativeLayout relativeRecycler;
    public final RecyclerView rvPurchasesRecharges;
    public final SwipeRefreshLayout swipeRefreshLayout;
    public final TextView tvConfigAutomaticBilling;
    public final TextView tvNotRecharges;
    public final TextView tvNotice;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentMyBillingBinding(Object obj, View view, int i, MaterialButton materialButton, MaterialCardView materialCardView, MaterialCardView materialCardView2, ConstraintLayout constraintLayout, TextView textView, TextView textView2, ImageView imageView, NestedScrollView nestedScrollView, AutoCompleteTextView autoCompleteTextView, TextInputLayout textInputLayout, RelativeLayout relativeLayout, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i);
        this.btnGoBillingData = materialButton;
        this.cardBillingConfig = materialCardView;
        this.cardCurrentBalance = materialCardView2;
        this.clContainerNotice = constraintLayout;
        this.currentlyCreditLabel = textView;
        this.currentlyCreditValue = textView2;
        this.imgConfigAutomaticBilling = imageView;
        this.nestedScroll = nestedScrollView;
        this.operationsStatusAutocompleteTextview = autoCompleteTextView;
        this.operationsStatusInputLayout = textInputLayout;
        this.relativeRecycler = relativeLayout;
        this.rvPurchasesRecharges = recyclerView;
        this.swipeRefreshLayout = swipeRefreshLayout;
        this.tvConfigAutomaticBilling = textView3;
        this.tvNotRecharges = textView4;
        this.tvNotice = textView5;
    }

    public static FragmentMyBillingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyBillingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentMyBillingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_my_billing, viewGroup, z, obj);
    }

    public static FragmentMyBillingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyBillingBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentMyBillingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_my_billing, null, false, obj);
    }

    public static FragmentMyBillingBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyBillingBinding bind(View view, Object obj) {
        return (FragmentMyBillingBinding) bind(obj, view, R.layout.fragment_my_billing);
    }
}

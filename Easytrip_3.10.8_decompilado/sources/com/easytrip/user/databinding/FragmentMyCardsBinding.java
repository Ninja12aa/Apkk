package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class FragmentMyCardsBinding extends ViewDataBinding {
    public final ProgressBar loader;
    public final ProgressBar loaderPaypal;
    public final RecyclerView rvCards;
    public final TextView txtAddNewCard;
    public final TextView txtAddPaypalPayment;
    public final TextView txtLabelTitle;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentMyCardsBinding(Object obj, View view, int i, ProgressBar progressBar, ProgressBar progressBar2, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.loader = progressBar;
        this.loaderPaypal = progressBar2;
        this.rvCards = recyclerView;
        this.txtAddNewCard = textView;
        this.txtAddPaypalPayment = textView2;
        this.txtLabelTitle = textView3;
    }

    public static FragmentMyCardsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyCardsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentMyCardsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_my_cards, viewGroup, z, obj);
    }

    public static FragmentMyCardsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyCardsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentMyCardsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_my_cards, null, false, obj);
    }

    public static FragmentMyCardsBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyCardsBinding bind(View view, Object obj) {
        return (FragmentMyCardsBinding) bind(obj, view, R.layout.fragment_my_cards);
    }
}

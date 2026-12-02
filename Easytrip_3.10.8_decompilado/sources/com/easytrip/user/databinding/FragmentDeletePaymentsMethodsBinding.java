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
public abstract class FragmentDeletePaymentsMethodsBinding extends ViewDataBinding {
    public final ProgressBar loader;
    public final RecyclerView rvCards;
    public final TextView txtAddNewCard;
    public final TextView txtLabelTitle;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentDeletePaymentsMethodsBinding(Object obj, View view, int i, ProgressBar progressBar, RecyclerView recyclerView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.loader = progressBar;
        this.rvCards = recyclerView;
        this.txtAddNewCard = textView;
        this.txtLabelTitle = textView2;
    }

    public static FragmentDeletePaymentsMethodsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentDeletePaymentsMethodsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentDeletePaymentsMethodsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_delete_payments_methods, viewGroup, z, obj);
    }

    public static FragmentDeletePaymentsMethodsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentDeletePaymentsMethodsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentDeletePaymentsMethodsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_delete_payments_methods, null, false, obj);
    }

    public static FragmentDeletePaymentsMethodsBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentDeletePaymentsMethodsBinding bind(View view, Object obj) {
        return (FragmentDeletePaymentsMethodsBinding) bind(obj, view, R.layout.fragment_delete_payments_methods);
    }
}

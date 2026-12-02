package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public abstract class FragmentMyAccountBinding extends ViewDataBinding {
    public final MaterialCardView btnActiveNotifications;
    public final MaterialCardView btnAdresses;
    public final MaterialCardView btnAdressesInvoices;
    public final TextView btnChangePassword;
    public final MaterialCardView btnContract;
    public final TextView btnEditInformation;
    public final MaterialCardView btnPaymentMethods;
    public final ImageView imgActiveNotifications;
    public final ImageView imgAdresses;
    public final ImageView imgAdressesInvoices;
    public final ImageView imgChangePassword;
    public final ImageView imgContract;
    public final ImageView imgEditInformation;
    public final ImageView imgPaymentMethods;
    public final ProgressBar loader;
    public final TextView txtActiveNotifications;
    public final TextView txtAdresses;
    public final TextView txtAdressesInvoices;
    public final TextView txtContract;
    public final TextView txtEmailValue;
    public final TextView txtForenameSurnameValue;
    public final TextView txtPaymentMethods;
    public final TextView txtPhoneValue;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentMyAccountBinding(Object obj, View view, int i, MaterialCardView materialCardView, MaterialCardView materialCardView2, MaterialCardView materialCardView3, TextView textView, MaterialCardView materialCardView4, TextView textView2, MaterialCardView materialCardView5, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, ProgressBar progressBar, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10) {
        super(obj, view, i);
        this.btnActiveNotifications = materialCardView;
        this.btnAdresses = materialCardView2;
        this.btnAdressesInvoices = materialCardView3;
        this.btnChangePassword = textView;
        this.btnContract = materialCardView4;
        this.btnEditInformation = textView2;
        this.btnPaymentMethods = materialCardView5;
        this.imgActiveNotifications = imageView;
        this.imgAdresses = imageView2;
        this.imgAdressesInvoices = imageView3;
        this.imgChangePassword = imageView4;
        this.imgContract = imageView5;
        this.imgEditInformation = imageView6;
        this.imgPaymentMethods = imageView7;
        this.loader = progressBar;
        this.txtActiveNotifications = textView3;
        this.txtAdresses = textView4;
        this.txtAdressesInvoices = textView5;
        this.txtContract = textView6;
        this.txtEmailValue = textView7;
        this.txtForenameSurnameValue = textView8;
        this.txtPaymentMethods = textView9;
        this.txtPhoneValue = textView10;
    }

    public static FragmentMyAccountBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyAccountBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentMyAccountBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_my_account, viewGroup, z, obj);
    }

    public static FragmentMyAccountBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyAccountBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentMyAccountBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_my_account, null, false, obj);
    }

    public static FragmentMyAccountBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyAccountBinding bind(View view, Object obj) {
        return (FragmentMyAccountBinding) bind(obj, view, R.layout.fragment_my_account);
    }
}

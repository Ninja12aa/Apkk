package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public abstract class FragmentCustomerServiceBinding extends ViewDataBinding {
    public final MaterialCardView cardPersonalAccount;
    public final ImageView imgEmail;
    public final ImageView imgFacebook;
    public final ImageView imgFreqQuestions;
    public final ImageView imgInformation;
    public final ImageView imgInstagram;
    public final ImageView imgPhone;
    public final ImageView imgWhatsApp;
    public final TextView txtLabelEmail;
    public final TextView txtLabelFacebook;
    public final TextView txtLabelHelp;
    public final TextView txtLabelInformation;
    public final TextView txtLabelInsta;
    public final TextView txtLabelTel;
    public final TextView txtLabelWhatsApp;
    public final TextView txtValueEmail;
    public final TextView txtValueFacebook;
    public final TextView txtValueHelp;
    public final TextView txtValueInformation;
    public final TextView txtValueInsta;
    public final TextView txtValueTel;
    public final TextView txtValueTelThree;
    public final TextView txtValueTelTwo;
    public final TextView txtValueWhatsApp;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentCustomerServiceBinding(Object obj, View view, int i, MaterialCardView materialCardView, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16) {
        super(obj, view, i);
        this.cardPersonalAccount = materialCardView;
        this.imgEmail = imageView;
        this.imgFacebook = imageView2;
        this.imgFreqQuestions = imageView3;
        this.imgInformation = imageView4;
        this.imgInstagram = imageView5;
        this.imgPhone = imageView6;
        this.imgWhatsApp = imageView7;
        this.txtLabelEmail = textView;
        this.txtLabelFacebook = textView2;
        this.txtLabelHelp = textView3;
        this.txtLabelInformation = textView4;
        this.txtLabelInsta = textView5;
        this.txtLabelTel = textView6;
        this.txtLabelWhatsApp = textView7;
        this.txtValueEmail = textView8;
        this.txtValueFacebook = textView9;
        this.txtValueHelp = textView10;
        this.txtValueInformation = textView11;
        this.txtValueInsta = textView12;
        this.txtValueTel = textView13;
        this.txtValueTelThree = textView14;
        this.txtValueTelTwo = textView15;
        this.txtValueWhatsApp = textView16;
    }

    public static FragmentCustomerServiceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentCustomerServiceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentCustomerServiceBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_customer_service, viewGroup, z, obj);
    }

    public static FragmentCustomerServiceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentCustomerServiceBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentCustomerServiceBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_customer_service, null, false, obj);
    }

    public static FragmentCustomerServiceBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentCustomerServiceBinding bind(View view, Object obj) {
        return (FragmentCustomerServiceBinding) bind(obj, view, R.layout.fragment_customer_service);
    }
}

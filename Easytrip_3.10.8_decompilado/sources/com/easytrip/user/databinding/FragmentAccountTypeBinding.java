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
public abstract class FragmentAccountTypeBinding extends ViewDataBinding {
    public final MaterialCardView cardCorporateAccount;
    public final MaterialCardView cardPersonalAccount;
    public final ImageView imgHeader;
    public final ImageView imgTitleCorporateAccount;
    public final ImageView imgTitlePersonalAccount;
    public final TextView txtTitleCorporateAccount;
    public final TextView txtTitleCorporateAccountDescription;
    public final TextView txtTitlePersonalAccount;
    public final TextView txtTitlePersonalAccountDescription;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentAccountTypeBinding(Object obj, View view, int i, MaterialCardView materialCardView, MaterialCardView materialCardView2, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.cardCorporateAccount = materialCardView;
        this.cardPersonalAccount = materialCardView2;
        this.imgHeader = imageView;
        this.imgTitleCorporateAccount = imageView2;
        this.imgTitlePersonalAccount = imageView3;
        this.txtTitleCorporateAccount = textView;
        this.txtTitleCorporateAccountDescription = textView2;
        this.txtTitlePersonalAccount = textView3;
        this.txtTitlePersonalAccountDescription = textView4;
    }

    public static FragmentAccountTypeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAccountTypeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentAccountTypeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_account_type, viewGroup, z, obj);
    }

    public static FragmentAccountTypeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAccountTypeBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentAccountTypeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_account_type, null, false, obj);
    }

    public static FragmentAccountTypeBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAccountTypeBinding bind(View view, Object obj) {
        return (FragmentAccountTypeBinding) bind(obj, view, R.layout.fragment_account_type);
    }
}

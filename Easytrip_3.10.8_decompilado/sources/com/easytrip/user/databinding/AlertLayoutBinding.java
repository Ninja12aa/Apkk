package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class AlertLayoutBinding extends ViewDataBinding {
    public final Button btnCancel;
    public final Button btnContinue;
    public final ConstraintLayout clContenedorAceptarAlert;
    public final ConstraintLayout clContenedorCancelarAlert;
    public final Guideline glUno;
    public final TextView tvMessageAlert;
    public final TextView tvTitleAlert;

    /* JADX INFO: Access modifiers changed from: protected */
    public AlertLayoutBinding(Object obj, View view, int i, Button button, Button button2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Guideline guideline, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.btnCancel = button;
        this.btnContinue = button2;
        this.clContenedorAceptarAlert = constraintLayout;
        this.clContenedorCancelarAlert = constraintLayout2;
        this.glUno = guideline;
        this.tvMessageAlert = textView;
        this.tvTitleAlert = textView2;
    }

    public static AlertLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static AlertLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (AlertLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.alert_layout, viewGroup, z, obj);
    }

    public static AlertLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static AlertLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (AlertLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.alert_layout, null, false, obj);
    }

    public static AlertLayoutBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static AlertLayoutBinding bind(View view, Object obj) {
        return (AlertLayoutBinding) bind(obj, view, R.layout.alert_layout);
    }
}

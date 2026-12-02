package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class ActivityTermsAndConditionsUpdatedBinding extends ViewDataBinding {
    /* JADX INFO: Access modifiers changed from: protected */
    public ActivityTermsAndConditionsUpdatedBinding(Object obj, View view, int i) {
        super(obj, view, i);
    }

    public static ActivityTermsAndConditionsUpdatedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityTermsAndConditionsUpdatedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityTermsAndConditionsUpdatedBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_terms_and_conditions_updated, viewGroup, z, obj);
    }

    public static ActivityTermsAndConditionsUpdatedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityTermsAndConditionsUpdatedBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityTermsAndConditionsUpdatedBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_terms_and_conditions_updated, null, false, obj);
    }

    public static ActivityTermsAndConditionsUpdatedBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityTermsAndConditionsUpdatedBinding bind(View view, Object obj) {
        return (ActivityTermsAndConditionsUpdatedBinding) bind(obj, view, R.layout.activity_terms_and_conditions_updated);
    }
}

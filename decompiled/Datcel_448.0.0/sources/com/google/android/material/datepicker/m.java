package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class m<S> extends t {

    /* renamed from: l0, reason: collision with root package name */
    public int f10424l0;

    /* renamed from: m0, reason: collision with root package name */
    public b f10425m0;

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void D(Bundle bundle) {
        super.D(bundle);
        if (bundle == null) {
            bundle = this.f13999f;
        }
        this.f10424l0 = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f10425m0 = (b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final View E(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.cloneInContext(new ContextThemeWrapper(q(), this.f10424l0));
        throw null;
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void M(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f10424l0);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f10425m0);
    }
}

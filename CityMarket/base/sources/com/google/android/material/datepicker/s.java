package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.Iterator;

/* JADX INFO: compiled from: MaterialTextInputPicker.java */
/* JADX INFO: loaded from: classes.dex */
public final class s<S> extends y<S> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC2362d<S> f19978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C2359a f19979d;

    /* JADX INFO: compiled from: MaterialTextInputPicker.java */
    public class a extends x<S> {
        public a() {
        }

        @Override // com.google.android.material.datepicker.x
        public final void a(S s10) {
            Iterator<x<S>> it = s.this.f20005a.iterator();
            while (it.hasNext()) {
                it.next().a(s10);
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f19977b = bundle.getInt("THEME_RES_ID_KEY");
        this.f19978c = (InterfaceC2362d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f19979d = (C2359a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    @NonNull
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f19977b));
        InterfaceC2362d<S> interfaceC2362d = this.f19978c;
        new a();
        return interfaceC2362d.V0();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f19977b);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f19978c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f19979d);
    }
}

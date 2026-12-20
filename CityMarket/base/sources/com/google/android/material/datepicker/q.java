package com.google.android.material.datepicker;

import E0.InterfaceC0600v;
import E0.a0;
import android.view.View;

/* JADX INFO: compiled from: MaterialDatePicker.java */
/* JADX INFO: loaded from: classes.dex */
public class q implements InterfaceC0600v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f19975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f19976c;

    public q(p pVar, int i10, View view, int i11) {
        this.f19974a = i10;
        this.f19975b = view;
        this.f19976c = i11;
    }

    @Override // E0.InterfaceC0600v
    public final a0 onApplyWindowInsets(View view, a0 a0Var) {
        int i10 = a0Var.f1528a.g(7).f36477b;
        int i11 = this.f19974a;
        View view2 = this.f19975b;
        if (i11 >= 0) {
            view2.getLayoutParams().height = i11 + i10;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.f19976c + i10, view2.getPaddingRight(), view2.getPaddingBottom());
        return a0Var;
    }
}

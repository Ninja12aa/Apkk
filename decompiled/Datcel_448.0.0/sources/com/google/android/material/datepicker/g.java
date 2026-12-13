package com.google.android.material.datepicker;

import N1.U;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class g extends LinearLayoutManager {

    /* renamed from: E, reason: collision with root package name */
    public final /* synthetic */ int f10381E;

    /* renamed from: F, reason: collision with root package name */
    public final /* synthetic */ k f10382F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, int i9, int i10) {
        super(i9);
        this.f10382F = kVar;
        this.f10381E = i10;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, N1.I
    public final void v0(RecyclerView recyclerView, int i9) {
        u uVar = new u(recyclerView.getContext());
        uVar.f4674a = i9;
        w0(uVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void y0(U u6, int[] iArr) {
        int i9 = this.f10381E;
        k kVar = this.f10382F;
        if (i9 == 0) {
            iArr[0] = kVar.f10395r0.getWidth();
            iArr[1] = kVar.f10395r0.getWidth();
        } else {
            iArr[0] = kVar.f10395r0.getHeight();
            iArr[1] = kVar.f10395r0.getHeight();
        }
    }
}

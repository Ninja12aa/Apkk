package com.genexus.android.controls.grids.magazineviewer;

import android.view.View;

/* loaded from: classes.dex */
public class i implements g {

    /* renamed from: a, reason: collision with root package name */
    private com.genexus.android.core.controls.grids.c f6449a;

    public i(com.genexus.android.core.controls.grids.c cVar) {
        this.f6449a = cVar;
    }

    @Override // com.genexus.android.controls.grids.magazineviewer.g
    public View a(int i10, int i11, int i12) {
        this.f6449a.s(i11, i12);
        return this.f6449a.getView(i10, null, null);
    }

    @Override // com.genexus.android.controls.grids.magazineviewer.g
    public int size() {
        return this.f6449a.getCount();
    }
}

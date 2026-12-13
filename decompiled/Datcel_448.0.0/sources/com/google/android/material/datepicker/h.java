package com.google.android.material.datepicker;

import N1.G;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class h extends G {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f10383a;

    public h(k kVar) {
        this.f10383a = kVar;
        w.c(null);
        w.c(null);
    }

    @Override // N1.G
    public final void a(RecyclerView recyclerView) {
        if ((recyclerView.getAdapter() instanceof y) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            this.f10383a.getClass();
            throw null;
        }
    }
}

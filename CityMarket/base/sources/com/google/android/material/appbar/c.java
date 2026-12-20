package com.google.android.material.appbar;

import F0.j;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AppBarLayout.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f19562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19563b;

    public c(AppBarLayout.BaseBehavior baseBehavior, AppBarLayout appBarLayout, boolean z10) {
        this.f19562a = appBarLayout;
        this.f19563b = z10;
    }

    @Override // F0.j
    public final boolean a(@NonNull View view) {
        this.f19562a.setExpanded(this.f19563b);
        return true;
    }
}

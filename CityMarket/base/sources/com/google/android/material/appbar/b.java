package com.google.android.material.appbar;

import F0.j;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: AppBarLayout.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CoordinatorLayout f19557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f19558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f19559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f19560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout.BaseBehavior f19561e;

    public b(AppBarLayout.BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10) {
        this.f19561e = baseBehavior;
        this.f19557a = coordinatorLayout;
        this.f19558b = appBarLayout;
        this.f19559c = view;
        this.f19560d = i10;
    }

    @Override // F0.j
    public final boolean a(@NonNull View view) {
        View view2 = this.f19559c;
        int i10 = this.f19560d;
        this.f19561e.H(this.f19557a, this.f19558b, view2, i10, new int[]{0, 0});
        return true;
    }
}

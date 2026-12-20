package com.genexus.android.controls.grids.magazineviewer;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import k3.d0;

/* loaded from: classes.dex */
public class b extends androidx.viewpager.widget.a {

    /* renamed from: c, reason: collision with root package name */
    private final f f6399c;

    /* renamed from: d, reason: collision with root package name */
    private d0 f6400d;

    public b(f fVar, d0 d0Var) {
        this.f6399c = fVar;
        this.f6400d = d0Var;
    }

    @Override // androidx.viewpager.widget.a
    public void b(View view, int i10, Object obj) {
        View view2 = (View) obj;
        ((androidx.viewpager.widget.b) view).removeView(view2);
        this.f6399c.b(i10, view2);
    }

    @Override // androidx.viewpager.widget.a
    public void e(ViewGroup viewGroup) {
    }

    @Override // androidx.viewpager.widget.a
    public int f() {
        return this.f6399c.c();
    }

    @Override // androidx.viewpager.widget.a
    public int g(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public Object j(View view, int i10) {
        View d10 = this.f6399c.d(i10, this.f6400d);
        ((androidx.viewpager.widget.b) view).addView(d10, 0);
        return d10;
    }

    @Override // androidx.viewpager.widget.a
    public boolean l(View view, Object obj) {
        return view == obj;
    }

    @Override // androidx.viewpager.widget.a
    public void m() {
        this.f6399c.a();
        super.m();
    }

    @Override // androidx.viewpager.widget.a
    public void o(Parcelable parcelable, ClassLoader classLoader) {
    }

    @Override // androidx.viewpager.widget.a
    public Parcelable p() {
        return null;
    }

    @Override // androidx.viewpager.widget.a
    public void t(View view) {
    }

    public void w(d0 d0Var) {
        this.f6400d = d0Var;
    }
}

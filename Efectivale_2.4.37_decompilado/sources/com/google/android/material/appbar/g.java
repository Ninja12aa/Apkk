package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class g extends CoordinatorLayout.b {

    /* renamed from: a, reason: collision with root package name */
    private h f9085a;

    /* renamed from: b, reason: collision with root package name */
    private int f9086b;

    /* renamed from: c, reason: collision with root package name */
    private int f9087c;

    public g() {
        this.f9086b = 0;
        this.f9087c = 0;
    }

    public int E() {
        h hVar = this.f9085a;
        if (hVar != null) {
            return hVar.b();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void F(CoordinatorLayout coordinatorLayout, View view, int i6) {
        coordinatorLayout.J(view, i6);
    }

    public boolean G(int i6) {
        h hVar = this.f9085a;
        if (hVar != null) {
            return hVar.e(i6);
        }
        this.f9086b = i6;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i6) {
        F(coordinatorLayout, view, i6);
        if (this.f9085a == null) {
            this.f9085a = new h(view);
        }
        this.f9085a.c();
        this.f9085a.a();
        int i7 = this.f9086b;
        if (i7 != 0) {
            this.f9085a.e(i7);
            this.f9086b = 0;
        }
        int i8 = this.f9087c;
        if (i8 != 0) {
            this.f9085a.d(i8);
            this.f9087c = 0;
            return true;
        }
        return true;
    }

    public g(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9086b = 0;
        this.f9087c = 0;
    }
}

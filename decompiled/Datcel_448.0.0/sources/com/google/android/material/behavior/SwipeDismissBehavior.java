package com.google.android.material.behavior;

import D0.n;
import G.a;
import R3.b;
import U.L;
import V.e;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b0.C0420d;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends a {

    /* renamed from: a, reason: collision with root package name */
    public C0420d f10252a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10253b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f10254c;

    /* renamed from: d, reason: collision with root package name */
    public int f10255d = 2;

    /* renamed from: e, reason: collision with root package name */
    public float f10256e = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    public float f10257f = 0.5f;

    /* renamed from: g, reason: collision with root package name */
    public final b f10258g = new b(this);

    @Override // G.a
    public boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z8 = this.f10253b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z8 = coordinatorLayout.o(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f10253b = z8;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f10253b = false;
        }
        if (z8) {
            if (this.f10252a == null) {
                this.f10252a = new C0420d(coordinatorLayout.getContext(), coordinatorLayout, this.f10258g);
            }
            if (!this.f10254c && this.f10252a.p(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // G.a
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i9) {
        WeakHashMap weakHashMap = L.f6624a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            L.j(view, 1048576);
            L.h(view, 0);
            if (r(view)) {
                L.k(view, e.f6894j, new n(this, 16));
            }
        }
        return false;
    }

    @Override // G.a
    public final boolean q(View view, MotionEvent motionEvent) {
        if (this.f10252a == null) {
            return false;
        }
        if (this.f10254c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f10252a.j(motionEvent);
        return true;
    }

    public boolean r(View view) {
        return true;
    }
}

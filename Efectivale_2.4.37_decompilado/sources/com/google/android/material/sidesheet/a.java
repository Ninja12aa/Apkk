package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class a extends b {

    /* renamed from: a, reason: collision with root package name */
    final SideSheetBehavior f9940a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(SideSheetBehavior sideSheetBehavior) {
        this.f9940a = sideSheetBehavior;
    }

    private boolean i(View view) {
        if (view.getLeft() > (d() - c()) / 2) {
            return true;
        }
        return false;
    }

    private boolean j(float f6, float f7) {
        if (c.a(f6, f7) && f7 > this.f9940a.e0()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.sidesheet.b
    public float a(int i6) {
        float d6 = d();
        return (d6 - i6) / (d6 - c());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.sidesheet.b
    public int b(View view, float f6, float f7) {
        if (f6 < 0.0f) {
            return 3;
        }
        if (k(view, f6)) {
            if (!j(f6, f7) && !i(view)) {
                return 3;
            }
            return 5;
        }
        if (f6 != 0.0f && c.a(f6, f7)) {
            return 5;
        }
        int left = view.getLeft();
        if (Math.abs(left - c()) < Math.abs(left - d())) {
            return 3;
        }
        return 5;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.sidesheet.b
    public int c() {
        return Math.max(0, d() - this.f9940a.W());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.sidesheet.b
    public int d() {
        return this.f9940a.d0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.sidesheet.b
    public int e(View view) {
        return view.getLeft();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.sidesheet.b
    public int f() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.sidesheet.b
    public boolean g(View view, int i6, boolean z6) {
        int c02 = this.f9940a.c0(i6);
        r.a f02 = this.f9940a.f0();
        if (f02 != null) {
            if (z6) {
                if (f02.O(c02, view.getTop())) {
                    return true;
                }
                return false;
            }
            if (f02.Q(view, c02, view.getTop())) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.sidesheet.b
    public void h(ViewGroup.MarginLayoutParams marginLayoutParams, int i6, int i7) {
        int d02 = this.f9940a.d0();
        if (i6 <= d02) {
            marginLayoutParams.rightMargin = d02 - i6;
        }
    }

    boolean k(View view, float f6) {
        if (Math.abs(view.getRight() + (f6 * this.f9940a.a0())) > this.f9940a.b0()) {
            return true;
        }
        return false;
    }
}

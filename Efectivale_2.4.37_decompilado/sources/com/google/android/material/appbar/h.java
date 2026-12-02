package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.ViewCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class h {

    /* renamed from: a, reason: collision with root package name */
    private final View f9088a;

    /* renamed from: b, reason: collision with root package name */
    private int f9089b;

    /* renamed from: c, reason: collision with root package name */
    private int f9090c;

    /* renamed from: d, reason: collision with root package name */
    private int f9091d;

    /* renamed from: e, reason: collision with root package name */
    private int f9092e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f9093f = true;

    /* renamed from: g, reason: collision with root package name */
    private boolean f9094g = true;

    public h(View view) {
        this.f9088a = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        View view = this.f9088a;
        ViewCompat.a0(view, this.f9091d - (view.getTop() - this.f9089b));
        View view2 = this.f9088a;
        ViewCompat.Z(view2, this.f9092e - (view2.getLeft() - this.f9090c));
    }

    public int b() {
        return this.f9091d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        this.f9089b = this.f9088a.getTop();
        this.f9090c = this.f9088a.getLeft();
    }

    public boolean d(int i6) {
        if (this.f9094g && this.f9092e != i6) {
            this.f9092e = i6;
            a();
            return true;
        }
        return false;
    }

    public boolean e(int i6) {
        if (this.f9093f && this.f9091d != i6) {
            this.f9091d = i6;
            a();
            return true;
        }
        return false;
    }
}

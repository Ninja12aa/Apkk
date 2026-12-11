package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.measurement.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC0772a implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7231a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7232b;

    public /* synthetic */ CallableC0772a(int i5, Object obj) {
        this.f7231a = i5;
        this.f7232b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        switch (this.f7231a) {
            case 0:
                return new C0808d5(((Q2) this.f7232b).f7091c);
            case 1:
                return new C0808d5(((Q2) this.f7232b).f7092d);
            default:
                G2 g2 = (G2) this.f7232b;
                synchronized (((C0937q7) g2.f6845U).f7523g) {
                    g2.f6844T = null;
                }
                return null;
        }
    }
}

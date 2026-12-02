package com.google.android.gms.internal.auth;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0817y implements InterfaceC0814v {

    /* renamed from: H, reason: collision with root package name */
    public volatile InterfaceC0814v f6681H;

    /* renamed from: L, reason: collision with root package name */
    public Object f6682L;

    @Override // com.google.android.gms.internal.auth.InterfaceC0814v
    public final Object a() {
        InterfaceC0814v interfaceC0814v = this.f6681H;
        C0816x c0816x = C0816x.f6679H;
        if (interfaceC0814v != c0816x) {
            synchronized (this) {
                try {
                    if (this.f6681H != c0816x) {
                        Object a6 = this.f6681H.a();
                        this.f6682L = a6;
                        this.f6681H = c0816x;
                        return a6;
                    }
                } finally {
                }
            }
        }
        return this.f6682L;
    }

    public final String toString() {
        Object obj = this.f6681H;
        if (obj == C0816x.f6679H) {
            obj = AbstractC0025m0.D("<supplier that returned ", String.valueOf(this.f6682L), ">");
        }
        return AbstractC0025m0.D("Suppliers.memoize(", String.valueOf(obj), ")");
    }
}

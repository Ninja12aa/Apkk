package com.google.android.gms.internal.auth;

import B.AbstractC0025m0;
import java.io.Serializable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0815w implements Serializable, InterfaceC0814v {

    /* renamed from: H, reason: collision with root package name */
    public final InterfaceC0814v f6670H;

    /* renamed from: L, reason: collision with root package name */
    public volatile transient boolean f6671L;

    /* renamed from: M, reason: collision with root package name */
    public transient Object f6672M;

    public C0815w(InterfaceC0814v interfaceC0814v) {
        this.f6670H = interfaceC0814v;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC0814v
    public final Object a() {
        if (!this.f6671L) {
            synchronized (this) {
                try {
                    if (!this.f6671L) {
                        Object a6 = this.f6670H.a();
                        this.f6672M = a6;
                        this.f6671L = true;
                        return a6;
                    }
                } finally {
                }
            }
        }
        return this.f6672M;
    }

    public final String toString() {
        Object obj;
        if (this.f6671L) {
            obj = AbstractC0025m0.D("<supplier that returned ", String.valueOf(this.f6672M), ">");
        } else {
            obj = this.f6670H;
        }
        return AbstractC0025m0.D("Suppliers.memoize(", obj.toString(), ")");
    }
}

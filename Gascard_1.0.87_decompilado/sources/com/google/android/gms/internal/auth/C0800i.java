package com.google.android.gms.internal.auth;

import android.content.Context;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0800i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f6622a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0814v f6623b;

    public C0800i(Context context, InterfaceC0814v interfaceC0814v) {
        this.f6622a = context;
        this.f6623b = interfaceC0814v;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0800i) {
            C0800i c0800i = (C0800i) obj;
            if (this.f6622a.equals(c0800i.f6622a) && this.f6623b.equals(c0800i.f6623b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f6622a.hashCode() ^ 1000003) * 1000003) ^ this.f6623b.hashCode();
    }

    public final String toString() {
        return "FlagsContext{context=" + this.f6622a.toString() + ", hermeticFileOverrides=" + this.f6623b.toString() + "}";
    }
}

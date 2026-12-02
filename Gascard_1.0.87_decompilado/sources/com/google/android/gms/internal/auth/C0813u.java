package com.google.android.gms.internal.auth;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0813u extends AbstractC0812t {

    /* renamed from: H, reason: collision with root package name */
    public final Object f6668H;

    public C0813u(Object obj) {
        this.f6668H = obj;
    }

    @Override // com.google.android.gms.internal.auth.AbstractC0812t
    public final Object a() {
        return this.f6668H;
    }

    @Override // com.google.android.gms.internal.auth.AbstractC0812t
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0813u) {
            return this.f6668H.equals(((C0813u) obj).f6668H);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6668H.hashCode() + 1502476572;
    }

    public final String toString() {
        return AbstractC0025m0.D("Optional.of(", this.f6668H.toString(), ")");
    }
}

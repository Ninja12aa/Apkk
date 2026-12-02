package com.google.android.gms.internal.auth;

import B.AbstractC0025m0;
import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0818z implements Serializable, InterfaceC0814v {

    /* renamed from: H, reason: collision with root package name */
    public final Object f6685H;

    public C0818z(Object obj) {
        this.f6685H = obj;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC0814v
    public final Object a() {
        return this.f6685H;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0818z)) {
            return false;
        }
        Object obj2 = ((C0818z) obj).f6685H;
        Object obj3 = this.f6685H;
        if (obj3 != obj2 && !obj3.equals(obj2)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6685H});
    }

    public final String toString() {
        return AbstractC0025m0.D("Suppliers.ofInstance(", this.f6685H.toString(), ")");
    }
}

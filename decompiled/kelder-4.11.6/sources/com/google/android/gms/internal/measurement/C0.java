package com.google.android.gms.internal.measurement;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class C0 implements A2 {

    /* renamed from: S, reason: collision with root package name */
    public final boolean f6764S;

    public C0(Boolean bool) {
        this.f6764S = bool == null ? false : bool.booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Boolean a() {
        return Boolean.valueOf(this.f6764S);
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Iterator b() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Double c() {
        return Double.valueOf(true != this.f6764S ? 0.0d : 1.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0) && this.f6764S == ((C0) obj).f6764S;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f6764S).hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final A2 j(String str, G3 g32, ArrayList arrayList) {
        boolean equals = InAppPurchaseConstants.METHOD_TO_STRING.equals(str);
        boolean z2 = this.f6764S;
        if (equals) {
            return new D2(Boolean.toString(z2));
        }
        throw new IllegalArgumentException(Boolean.toString(z2) + "." + str + " is not a function.");
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final A2 p() {
        return new C0(Boolean.valueOf(this.f6764S));
    }

    public final String toString() {
        return String.valueOf(this.f6764S);
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final String zzc() {
        return Boolean.toString(this.f6764S);
    }
}

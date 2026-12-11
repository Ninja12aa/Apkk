package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class S0 implements A2 {

    /* renamed from: S, reason: collision with root package name */
    public final A2 f7111S;

    /* renamed from: T, reason: collision with root package name */
    public final String f7112T;

    public S0(String str) {
        this.f7111S = A2.f6728I;
        this.f7112T = str;
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Boolean a() {
        throw new IllegalStateException("Control is not a boolean");
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Iterator b() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Double c() {
        throw new IllegalStateException("Control is not a double");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof S0)) {
            return false;
        }
        S0 s02 = (S0) obj;
        return this.f7112T.equals(s02.f7112T) && this.f7111S.equals(s02.f7111S);
    }

    public final int hashCode() {
        return this.f7111S.hashCode() + (this.f7112T.hashCode() * 31);
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final A2 j(String str, G3 g32, ArrayList arrayList) {
        throw new IllegalStateException("Control does not have functions");
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final A2 p() {
        return new S0(this.f7112T, this.f7111S.p());
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final String zzc() {
        throw new IllegalStateException("Control is not a String");
    }

    public S0(String str, A2 a22) {
        this.f7111S = a22;
        this.f7112T = str;
    }
}

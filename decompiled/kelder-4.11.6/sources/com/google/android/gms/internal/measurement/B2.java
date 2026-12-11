package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class B2 implements A2 {

    /* renamed from: S, reason: collision with root package name */
    public final String f6749S;

    /* renamed from: T, reason: collision with root package name */
    public final ArrayList f6750T;

    public B2(String str, ArrayList arrayList) {
        this.f6749S = str;
        ArrayList arrayList2 = new ArrayList();
        this.f6750T = arrayList2;
        arrayList2.addAll(arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Boolean a() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Iterator b() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Double c() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2)) {
            return false;
        }
        B2 b2 = (B2) obj;
        String str = this.f6749S;
        if (str == null ? b2.f6749S == null : str.equals(b2.f6749S)) {
            return this.f6750T.equals(b2.f6750T);
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f6749S;
        return this.f6750T.hashCode() + ((str != null ? str.hashCode() : 0) * 31);
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final A2 j(String str, G3 g32, ArrayList arrayList) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final A2 p() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final String zzc() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }
}

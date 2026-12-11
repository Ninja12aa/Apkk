package com.google.android.gms.internal.measurement;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class O1 implements A2, InterfaceC0985w2 {

    /* renamed from: S, reason: collision with root package name */
    public final String f7056S;

    /* renamed from: T, reason: collision with root package name */
    public final HashMap f7057T = new HashMap();

    public O1(String str) {
        this.f7056S = str;
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Boolean a() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Iterator b() {
        return new C0923p2(this.f7057T.keySet().iterator());
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Double c() {
        return Double.valueOf(Double.NaN);
    }

    public abstract A2 d(G3 g32, List list);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O1)) {
            return false;
        }
        O1 o12 = (O1) obj;
        String str = this.f7056S;
        if (str != null) {
            return str.equals(o12.f7056S);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0985w2
    public final A2 f(String str) {
        HashMap hashMap = this.f7057T;
        return hashMap.containsKey(str) ? (A2) hashMap.get(str) : A2.f6728I;
    }

    public final int hashCode() {
        String str = this.f7056S;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0985w2
    public final boolean i(String str) {
        return this.f7057T.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final A2 j(String str, G3 g32, ArrayList arrayList) {
        return InAppPurchaseConstants.METHOD_TO_STRING.equals(str) ? new D2(this.f7056S) : InterfaceC0985w2.o(this, new D2(str), g32, arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0985w2
    public final void l(String str, A2 a22) {
        HashMap hashMap = this.f7057T;
        if (a22 == null) {
            hashMap.remove(str);
        } else {
            hashMap.put(str, a22);
        }
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public A2 p() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final String zzc() {
        return this.f7056S;
    }
}

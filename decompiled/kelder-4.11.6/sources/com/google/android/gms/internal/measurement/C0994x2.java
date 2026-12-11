package com.google.android.gms.internal.measurement;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.x2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0994x2 implements A2, InterfaceC0985w2 {

    /* renamed from: S, reason: collision with root package name */
    public final HashMap f7660S = new HashMap();

    @Override // com.google.android.gms.internal.measurement.A2
    public final Boolean a() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Iterator b() {
        return new C0923p2(this.f7660S.keySet().iterator());
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Double c() {
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0994x2) {
            return this.f7660S.equals(((C0994x2) obj).f7660S);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0985w2
    public final A2 f(String str) {
        HashMap hashMap = this.f7660S;
        return hashMap.containsKey(str) ? (A2) hashMap.get(str) : A2.f6728I;
    }

    public final int hashCode() {
        return this.f7660S.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0985w2
    public final boolean i(String str) {
        return this.f7660S.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public A2 j(String str, G3 g32, ArrayList arrayList) {
        return InAppPurchaseConstants.METHOD_TO_STRING.equals(str) ? new D2(toString()) : InterfaceC0985w2.o(this, new D2(str), g32, arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0985w2
    public final void l(String str, A2 a22) {
        HashMap hashMap = this.f7660S;
        if (a22 == null) {
            hashMap.remove(str);
        } else {
            hashMap.put(str, a22);
        }
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final A2 p() {
        C0994x2 c0994x2 = new C0994x2();
        for (Map.Entry entry : this.f7660S.entrySet()) {
            boolean z2 = entry.getValue() instanceof InterfaceC0985w2;
            HashMap hashMap = c0994x2.f7660S;
            if (z2) {
                hashMap.put((String) entry.getKey(), (A2) entry.getValue());
            } else {
                hashMap.put((String) entry.getKey(), ((A2) entry.getValue()).p());
            }
        }
        return c0994x2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        HashMap hashMap = this.f7660S;
        if (!hashMap.isEmpty()) {
            for (String str : hashMap.keySet()) {
                sb.append(String.format("%s: %s,", str, hashMap.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final String zzc() {
        return "[object Object]";
    }
}

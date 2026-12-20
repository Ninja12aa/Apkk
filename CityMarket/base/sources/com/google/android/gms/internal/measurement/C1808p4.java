package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class C1808p4 implements InterfaceC1858s4, P3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f18225a = new HashMap();

    @Override // com.google.android.gms.internal.measurement.P3
    public final InterfaceC1858s4 b(String str) {
        HashMap map = this.f18225a;
        return map.containsKey(str) ? (InterfaceC1858s4) map.get(str) : InterfaceC1858s4.f18327X2;
    }

    @Override // com.google.android.gms.internal.measurement.P3
    public final void c(String str, InterfaceC1858s4 interfaceC1858s4) {
        HashMap map = this.f18225a;
        if (interfaceC1858s4 == null) {
            map.remove(str);
        } else {
            map.put(str, interfaceC1858s4);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public InterfaceC1858s4 d(String str, P6 p10, ArrayList arrayList) {
        return "toString".equals(str) ? new C1926w4(toString()) : P3.e(this, new C1926w4(str), p10, arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1808p4) {
            return this.f18225a.equals(((C1808p4) obj).f18225a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.P3
    public final boolean f(String str) {
        return this.f18225a.containsKey(str);
    }

    public final int hashCode() {
        return this.f18225a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final InterfaceC1858s4 t() {
        C1808p4 c1808p4 = new C1808p4();
        for (Map.Entry entry : this.f18225a.entrySet()) {
            boolean z10 = entry.getValue() instanceof P3;
            HashMap map = c1808p4.f18225a;
            if (z10) {
                map.put((String) entry.getKey(), (InterfaceC1858s4) entry.getValue());
            } else {
                map.put((String) entry.getKey(), ((InterfaceC1858s4) entry.getValue()).t());
            }
        }
        return c1808p4;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        HashMap map = this.f18225a;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                sb2.append(String.format("%s: %s,", str, map.get(str)));
            }
            sb2.deleteCharAt(sb2.lastIndexOf(","));
        }
        sb2.append('}');
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final String zzc() {
        return "[object Object]";
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Double zzd() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Boolean zze() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Iterator zzf() {
        return new C1790o3(this.f18225a.keySet().iterator());
    }
}

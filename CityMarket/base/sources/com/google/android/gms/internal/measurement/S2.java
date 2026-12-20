package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class S2 implements InterfaceC1858s4, P3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f17681b = new HashMap();

    public S2(String str) {
        this.f17680a = str;
    }

    public abstract InterfaceC1858s4 a(P6 p10, List list);

    @Override // com.google.android.gms.internal.measurement.P3
    public final InterfaceC1858s4 b(String str) {
        HashMap map = this.f17681b;
        return map.containsKey(str) ? (InterfaceC1858s4) map.get(str) : InterfaceC1858s4.f18327X2;
    }

    @Override // com.google.android.gms.internal.measurement.P3
    public final void c(String str, InterfaceC1858s4 interfaceC1858s4) {
        HashMap map = this.f17681b;
        if (interfaceC1858s4 == null) {
            map.remove(str);
        } else {
            map.put(str, interfaceC1858s4);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final InterfaceC1858s4 d(String str, P6 p10, ArrayList arrayList) {
        return "toString".equals(str) ? new C1926w4(this.f17680a) : P3.e(this, new C1926w4(str), p10, arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S2)) {
            return false;
        }
        S2 s10 = (S2) obj;
        String str = this.f17680a;
        if (str != null) {
            return str.equals(s10.f17680a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.P3
    public final boolean f(String str) {
        return this.f17681b.containsKey(str);
    }

    public final int hashCode() {
        String str = this.f17680a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public InterfaceC1858s4 t() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final String zzc() {
        return this.f17680a;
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
        return new C1790o3(this.f17681b.keySet().iterator());
    }
}

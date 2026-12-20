package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1875t4 implements InterfaceC1858s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f18386b;

    public C1875t4(String str, List list) {
        this.f18385a = str;
        ArrayList arrayList = new ArrayList();
        this.f18386b = arrayList;
        arrayList.addAll(list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final InterfaceC1858s4 d(String str, P6 p10, ArrayList arrayList) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1875t4)) {
            return false;
        }
        C1875t4 c1875t4 = (C1875t4) obj;
        String str = this.f18385a;
        if (str == null ? c1875t4.f18385a == null : str.equals(c1875t4.f18385a)) {
            return this.f18386b.equals(c1875t4.f18386b);
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f18385a;
        return this.f18386b.hashCode() + ((str != null ? str.hashCode() : 0) * 31);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final InterfaceC1858s4 t() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final String zzc() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Double zzd() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Boolean zze() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Iterator zzf() {
        return null;
    }
}

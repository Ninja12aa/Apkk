package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1889u1 implements InterfaceC1858s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f18403a;

    public C1889u1(Boolean bool) {
        this.f18403a = bool == null ? false : bool.booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final InterfaceC1858s4 d(String str, P6 p10, ArrayList arrayList) {
        boolean zEquals = "toString".equals(str);
        boolean z10 = this.f18403a;
        if (zEquals) {
            return new C1926w4(Boolean.toString(z10));
        }
        throw new IllegalArgumentException(Boolean.toString(z10) + "." + str + " is not a function.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1889u1) && this.f18403a == ((C1889u1) obj).f18403a;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f18403a).hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final InterfaceC1858s4 t() {
        return new C1889u1(Boolean.valueOf(this.f18403a));
    }

    public final String toString() {
        return String.valueOf(this.f18403a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final String zzc() {
        return Boolean.toString(this.f18403a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Double zzd() {
        return Double.valueOf(true != this.f18403a ? 0.0d : 1.0d);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Boolean zze() {
        return Boolean.valueOf(this.f18403a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Iterator zzf() {
        return null;
    }
}

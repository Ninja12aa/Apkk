package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class R1 implements InterfaceC1858s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1858s4 f17661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17662b;

    public R1() {
        this.f17661a = InterfaceC1858s4.f18327X2;
        this.f17662b = "return";
    }

    public R1(String str) {
        this.f17661a = InterfaceC1858s4.f18327X2;
        this.f17662b = str;
    }

    public R1(String str, InterfaceC1858s4 interfaceC1858s4) {
        this.f17661a = interfaceC1858s4;
        this.f17662b = str;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final InterfaceC1858s4 d(String str, P6 p10, ArrayList arrayList) {
        throw new IllegalStateException("Control does not have functions");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof R1)) {
            return false;
        }
        R1 r10 = (R1) obj;
        return this.f17662b.equals(r10.f17662b) && this.f17661a.equals(r10.f17661a);
    }

    public final int hashCode() {
        return this.f17661a.hashCode() + (this.f17662b.hashCode() * 31);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final InterfaceC1858s4 t() {
        return new R1(this.f17662b, this.f17661a.t());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final String zzc() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Double zzd() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Boolean zze() {
        throw new IllegalStateException("Control is not a boolean");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Iterator zzf() {
        return null;
    }
}

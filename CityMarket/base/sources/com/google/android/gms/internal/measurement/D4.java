package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D4 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S2 f17344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P6 f17345b;

    public D4(S2 s10, P6 p10) {
        this.f17344a = s10;
        this.f17345b = p10;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        InterfaceC1858s4 interfaceC1858s4 = (InterfaceC1858s4) obj;
        InterfaceC1858s4 interfaceC1858s5 = (InterfaceC1858s4) obj2;
        if (interfaceC1858s4 instanceof C1943x4) {
            return !(interfaceC1858s5 instanceof C1943x4) ? 1 : 0;
        }
        if (interfaceC1858s5 instanceof C1943x4) {
            return -1;
        }
        S2 s10 = this.f17344a;
        return s10 == null ? interfaceC1858s4.zzc().compareTo(interfaceC1858s5.zzc()) : (int) C1828q7.h(s10.a(this.f17345b, Arrays.asList(interfaceC1858s4, interfaceC1858s5)).zzd().doubleValue());
    }
}

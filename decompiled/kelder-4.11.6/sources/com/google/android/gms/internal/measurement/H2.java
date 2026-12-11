package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class H2 implements Comparator {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ O1 f6872S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ G3 f6873T;

    public H2(O1 o12, G3 g32) {
        this.f6872S = o12;
        this.f6873T = g32;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        A2 a22 = (A2) obj;
        A2 a23 = (A2) obj2;
        if (a22 instanceof E2) {
            return !(a23 instanceof E2) ? 1 : 0;
        }
        if (a23 instanceof E2) {
            return -1;
        }
        O1 o12 = this.f6872S;
        return o12 == null ? a22.zzc().compareTo(a23.zzc()) : (int) AbstractC0801c8.l(o12.d(this.f6873T, Arrays.asList(a22, a23)).c().doubleValue());
    }
}

package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class K7 extends O1 {

    /* renamed from: U, reason: collision with root package name */
    public final P2 f7008U;

    /* renamed from: V, reason: collision with root package name */
    public final HashMap f7009V;

    public K7(P2 p22) {
        super("require");
        this.f7009V = new HashMap();
        this.f7008U = p22;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final A2 d(G3 g32, List list) {
        A2 a22;
        AbstractC0801c8.c("require", 1, list);
        String zzc = ((G2) g32.f6848U).e(g32, (A2) list.get(0)).zzc();
        HashMap hashMap = this.f7009V;
        if (hashMap.containsKey(zzc)) {
            return (A2) hashMap.get(zzc);
        }
        HashMap hashMap2 = (HashMap) this.f7008U.f7075T;
        if (hashMap2.containsKey(zzc)) {
            try {
                a22 = (A2) ((Callable) hashMap2.get(zzc)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(zzc)));
            }
        } else {
            a22 = A2.f6728I;
        }
        if (a22 instanceof O1) {
            hashMap.put(zzc, (O1) a22);
        }
        return a22;
    }
}

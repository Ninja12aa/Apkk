package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class J0 extends I0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f17492d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zzaba f17493c;

    static {
        EnumMap enumMap = new EnumMap(zzaba.class);
        for (zzaba zzabaVar : zzaba.values()) {
            J0[] j0Arr = new J0[10];
            for (int i10 = 0; i10 < 10; i10++) {
                j0Arr[i10] = new J0(i10, zzabaVar, C.f17316e);
            }
            enumMap.put(zzabaVar, j0Arr);
        }
        f17492d = Collections.unmodifiableMap(enumMap);
    }

    private J0(int i10, zzaba zzabaVar, C c10) {
        super(c10, i10);
        R0.a(zzabaVar, "format char");
        this.f17493c = zzabaVar;
        if (c10.c()) {
            zzabaVar.zze();
            return;
        }
        int iZzb = zzabaVar.zzb();
        iZzb = c10.e() ? iZzb & 65503 : iZzb;
        StringBuilder sb2 = new StringBuilder("%");
        c10.f(sb2);
        sb2.append((char) iZzb);
    }

    public static J0 b(int i10, zzaba zzabaVar, C c10) {
        if (i10 >= 10 || !c10.c()) {
            return new J0(i10, zzabaVar, c10);
        }
        J0[] j0Arr = (J0[]) f17492d.get(zzabaVar);
        R0.a(j0Arr, "default parameter");
        return j0Arr[i10];
    }

    @Override // com.google.android.gms.internal.measurement.I0
    public final void a(A a10, Object obj) {
        a10.a(obj, this.f17493c, this.f17479b);
    }
}

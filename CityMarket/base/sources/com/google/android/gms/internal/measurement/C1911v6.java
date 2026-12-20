package com.google.android.gms.internal.measurement;

import java.util.EnumMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1911v6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumMap f18432a;

    public C1911v6() {
        this.f18432a = new EnumMap(zzfg.class);
    }

    private C1911v6(EnumMap enumMap) {
        EnumMap enumMap2 = new EnumMap(zzfg.class);
        this.f18432a = enumMap2;
        enumMap2.putAll(enumMap);
    }

    public static C1911v6 c(String str) {
        EnumMap enumMap = new EnumMap(zzfg.class);
        if (str.length() >= zzfg.values().length) {
            int i10 = 0;
            if (str.charAt(0) == '1') {
                zzfg[] zzfgVarArrValues = zzfg.values();
                int length = zzfgVarArrValues.length;
                int i11 = 1;
                while (i10 < length) {
                    enumMap.put(zzfgVarArrValues[i10], zzfb.zza(str.charAt(i11)));
                    i10++;
                    i11++;
                }
                return new C1911v6(enumMap);
            }
        }
        return new C1911v6();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    public final void a(zzfg zzfgVar, int i10) {
        zzfb zzfbVar = zzfb.UNSET;
        if (i10 == -30) {
            zzfbVar = zzfb.TCF;
        } else if (i10 == -20) {
            zzfbVar = zzfb.API;
        } else if (i10 == -10) {
            zzfbVar = zzfb.MANIFEST;
        } else if (i10 == 0) {
            zzfbVar = zzfb.API;
        } else if (i10 == 30) {
            zzfbVar = zzfb.INITIALIZATION;
        }
        this.f18432a.put(zzfgVar, zzfbVar);
    }

    public final void b(zzfg zzfgVar, zzfb zzfbVar) {
        this.f18432a.put(zzfgVar, zzfbVar);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("1");
        for (zzfg zzfgVar : zzfg.values()) {
            zzfb zzfbVar = (zzfb) this.f18432a.get(zzfgVar);
            if (zzfbVar == null) {
                zzfbVar = zzfb.UNSET;
            }
            sb2.append(zzfbVar.zzb());
        }
        return sb2.toString();
    }
}

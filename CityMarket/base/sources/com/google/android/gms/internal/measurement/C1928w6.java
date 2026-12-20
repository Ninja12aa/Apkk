package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1928w6 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1928w6 f18441f = new C1928w6((Boolean) null, 100, (Boolean) null, (String) null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f18444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f18445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EnumMap f18446e;

    public C1928w6(Boolean bool, int i10, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(zzfg.class);
        this.f18446e = enumMap;
        zzfg zzfgVar = zzfg.AD_USER_DATA;
        C1945x6 c1945x6 = C1945x6.f18467c;
        enumMap.put(zzfgVar, bool == null ? zzfe.UNINITIALIZED : bool.booleanValue() ? zzfe.GRANTED : zzfe.DENIED);
        this.f18442a = i10;
        this.f18443b = f();
        this.f18444c = bool2;
        this.f18445d = str;
    }

    private C1928w6(EnumMap enumMap, int i10, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(zzfg.class);
        this.f18446e = enumMap2;
        enumMap2.putAll(enumMap);
        this.f18442a = i10;
        this.f18443b = f();
        this.f18444c = bool;
        this.f18445d = str;
    }

    public static C1928w6 a(zzfe zzfeVar) {
        EnumMap enumMap = new EnumMap(zzfg.class);
        enumMap.put(zzfg.AD_USER_DATA, zzfeVar);
        return new C1928w6(enumMap, -10, (Boolean) null, (String) null);
    }

    public static C1928w6 c(String str) {
        if (str == null || str.length() <= 0) {
            return f18441f;
        }
        String[] strArrSplit = str.split(":");
        int i10 = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(zzfg.class);
        zzfg[] zzfgVarArrZza = zzff.DMA.zza();
        int length = zzfgVarArrZza.length;
        int i11 = 1;
        int i12 = 0;
        while (i12 < length) {
            enumMap.put(zzfgVarArrZza[i12], C1945x6.f(strArrSplit[i11].charAt(0)));
            i12++;
            i11++;
        }
        return new C1928w6(enumMap, i10, (Boolean) null, (String) null);
    }

    public static C1928w6 d(int i10, Bundle bundle) {
        if (bundle == null) {
            return new C1928w6((Boolean) null, i10, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(zzfg.class);
        for (zzfg zzfgVar : zzff.DMA.zza()) {
            enumMap.put(zzfgVar, C1945x6.e(bundle.getString(zzfgVar.zze)));
        }
        return new C1928w6(enumMap, i10, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    public static Boolean e(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        zzfe zzfeVarE = C1945x6.e(bundle.getString("ad_personalization"));
        zzfe zzfeVar = zzfe.UNINITIALIZED;
        int iOrdinal = zzfeVarE.ordinal();
        if (iOrdinal == 2) {
            return Boolean.FALSE;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return Boolean.TRUE;
    }

    public final zzfe b() {
        zzfe zzfeVar = (zzfe) this.f18446e.get(zzfg.AD_USER_DATA);
        return zzfeVar == null ? zzfe.UNINITIALIZED : zzfeVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1928w6)) {
            return false;
        }
        C1928w6 c1928w6 = (C1928w6) obj;
        if (this.f18443b.equalsIgnoreCase(c1928w6.f18443b) && Objects.equals(this.f18444c, c1928w6.f18444c)) {
            return Objects.equals(this.f18445d, c1928w6.f18445d);
        }
        return false;
    }

    public final String f() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f18442a);
        for (zzfg zzfgVar : zzff.DMA.zza()) {
            sb2.append(':');
            sb2.append(C1945x6.i((zzfe) this.f18446e.get(zzfgVar)));
        }
        return sb2.toString();
    }

    public final int hashCode() {
        int i10;
        Boolean bool = this.f18444c;
        if (bool == null) {
            i10 = 3;
        } else {
            i10 = true != bool.booleanValue() ? 13 : 7;
        }
        String str = this.f18445d;
        return ((str == null ? 17 : str.hashCode()) * 137) + this.f18443b.hashCode() + (i10 * 29);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(C1945x6.b(this.f18442a));
        for (zzfg zzfgVar : zzff.DMA.zza()) {
            sb2.append(',');
            sb2.append(zzfgVar.zze);
            sb2.append('=');
            zzfe zzfeVar = (zzfe) this.f18446e.get(zzfgVar);
            if (zzfeVar == null) {
                sb2.append("uninitialized");
            } else {
                int iOrdinal = zzfeVar.ordinal();
                if (iOrdinal == 0) {
                    sb2.append("uninitialized");
                } else if (iOrdinal == 1) {
                    sb2.append("eu_consent_policy");
                } else if (iOrdinal == 2) {
                    sb2.append("denied");
                } else if (iOrdinal == 3) {
                    sb2.append("granted");
                }
            }
        }
        Boolean bool = this.f18444c;
        if (bool != null) {
            sb2.append(",isDmaRegion=");
            sb2.append(bool);
        }
        String str = this.f18445d;
        if (str != null) {
            sb2.append(",cpsDisplayStr=");
            sb2.append(str);
        }
        return sb2.toString();
    }
}

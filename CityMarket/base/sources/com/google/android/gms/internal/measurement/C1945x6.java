package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import com.google.common.collect.AbstractC2397v;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1945x6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1945x6 f18467c = new C1945x6(null, null, 100);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AbstractC2397v f18468d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumMap f18469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18470b;

    static {
        int i10 = AbstractC2397v.f20891c;
        AbstractC2397v.a aVar = new AbstractC2397v.a();
        for (zzfg zzfgVar : zzfg.values()) {
            aVar.d(zzfgVar.zze);
        }
        f18468d = aVar.e();
    }

    public C1945x6(Boolean bool, Boolean bool2, int i10) {
        EnumMap enumMap = new EnumMap(zzfg.class);
        this.f18469a = enumMap;
        zzfg zzfgVar = zzfg.AD_STORAGE;
        zzfe zzfeVar = zzfe.UNINITIALIZED;
        enumMap.put(zzfgVar, zzfeVar);
        enumMap.put(zzfg.ANALYTICS_STORAGE, zzfeVar);
        this.f18470b = i10;
    }

    private C1945x6(EnumMap enumMap, int i10) {
        EnumMap enumMap2 = new EnumMap(zzfg.class);
        this.f18469a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f18470b = i10;
    }

    public static C1945x6 a(zzfe zzfeVar, zzfe zzfeVar2) {
        EnumMap enumMap = new EnumMap(zzfg.class);
        enumMap.put(zzfg.AD_STORAGE, zzfeVar);
        enumMap.put(zzfg.ANALYTICS_STORAGE, zzfeVar2);
        return new C1945x6(enumMap, -10);
    }

    public static String b(int i10) {
        if (i10 == -30) {
            return "TCF";
        }
        if (i10 == -20) {
            return "API";
        }
        if (i10 == -10) {
            return "MANIFEST";
        }
        if (i10 == 0) {
            return "1P_API";
        }
        if (i10 == 30) {
            return "1P_INIT";
        }
        if (i10 != 90) {
            return i10 != 100 ? "OTHER" : GrsBaseInfo.CountryCodeSource.UNKNOWN;
        }
        return "REMOTE_CONFIG";
    }

    public static C1945x6 c(int i10, Bundle bundle) {
        if (bundle == null) {
            return new C1945x6(null, null, i10);
        }
        EnumMap enumMap = new EnumMap(zzfg.class);
        for (zzfg zzfgVar : zzff.STORAGE.zzb()) {
            enumMap.put(zzfgVar, e(bundle.getString(zzfgVar.zze)));
        }
        return new C1945x6(enumMap, i10);
    }

    public static C1945x6 d(int i10, String str) {
        EnumMap enumMap = new EnumMap(zzfg.class);
        zzfg[] zzfgVarArrZza = zzff.STORAGE.zza();
        for (int i11 = 0; i11 < zzfgVarArrZza.length; i11++) {
            String str2 = str == null ? "" : str;
            zzfg zzfgVar = zzfgVarArrZza[i11];
            int i12 = i11 + 2;
            if (i12 < str2.length()) {
                enumMap.put(zzfgVar, f(str2.charAt(i12)));
            } else {
                enumMap.put(zzfgVar, zzfe.UNINITIALIZED);
            }
        }
        return new C1945x6(enumMap, i10);
    }

    public static zzfe e(String str) {
        if (str == null) {
            return zzfe.UNINITIALIZED;
        }
        if (str.equals("granted")) {
            return zzfe.GRANTED;
        }
        return str.equals("denied") ? zzfe.DENIED : zzfe.UNINITIALIZED;
    }

    public static zzfe f(char c10) {
        if (c10 == '+') {
            return zzfe.POLICY;
        }
        if (c10 != '0') {
            return c10 != '1' ? zzfe.UNINITIALIZED : zzfe.GRANTED;
        }
        return zzfe.DENIED;
    }

    public static char i(zzfe zzfeVar) {
        if (zzfeVar == null) {
            return '-';
        }
        int iOrdinal = zzfeVar.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? '-' : '1';
        }
        return '0';
    }

    public static boolean m(int i10, int i11) {
        int i12 = -30;
        if (i10 == -20) {
            if (i11 == -30) {
                return true;
            }
            i10 = -20;
        }
        if (i10 != -30) {
            i12 = i10;
        } else if (i11 == -20) {
            return true;
        }
        return i12 == i11 || i10 < i11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1945x6)) {
            return false;
        }
        C1945x6 c1945x6 = (C1945x6) obj;
        for (zzfg zzfgVar : zzff.STORAGE.zzb()) {
            if (this.f18469a.get(zzfgVar) != c1945x6.f18469a.get(zzfgVar)) {
                return false;
            }
        }
        return this.f18470b == c1945x6.f18470b;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    public final String g() {
        int iOrdinal;
        StringBuilder sb2 = new StringBuilder("G1");
        for (zzfg zzfgVar : zzff.STORAGE.zza()) {
            zzfe zzfeVar = (zzfe) this.f18469a.get(zzfgVar);
            char c10 = '-';
            if (zzfeVar != null && (iOrdinal = zzfeVar.ordinal()) != 0) {
                if (iOrdinal == 1) {
                    c10 = '1';
                } else if (iOrdinal == 2) {
                    c10 = '0';
                } else if (iOrdinal == 3) {
                    c10 = '1';
                }
            }
            sb2.append(c10);
        }
        return sb2.toString();
    }

    public final String h() {
        StringBuilder sb2 = new StringBuilder("G1");
        for (zzfg zzfgVar : zzff.STORAGE.zza()) {
            sb2.append(i((zzfe) this.f18469a.get(zzfgVar)));
        }
        return sb2.toString();
    }

    public final int hashCode() {
        Iterator it = this.f18469a.values().iterator();
        int iHashCode = this.f18470b * 17;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((zzfe) it.next()).hashCode();
        }
        return iHashCode;
    }

    public final boolean j(zzfg zzfgVar) {
        return ((zzfe) this.f18469a.get(zzfgVar)) != zzfe.DENIED;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    public final C1945x6 k(C1945x6 c1945x6) {
        EnumMap enumMap = new EnumMap(zzfg.class);
        for (zzfg zzfgVar : zzff.STORAGE.zzb()) {
            zzfe zzfeVar = (zzfe) this.f18469a.get(zzfgVar);
            zzfe zzfeVar2 = (zzfe) c1945x6.f18469a.get(zzfgVar);
            if (zzfeVar == null) {
                zzfeVar = zzfeVar2;
            } else if (zzfeVar2 != null) {
                zzfe zzfeVar3 = zzfe.UNINITIALIZED;
                if (zzfeVar == zzfeVar3) {
                    zzfeVar = zzfeVar2;
                } else if (zzfeVar2 != zzfeVar3) {
                    zzfe zzfeVar4 = zzfe.POLICY;
                    if (zzfeVar == zzfeVar4) {
                        zzfeVar = zzfeVar2;
                    } else if (zzfeVar2 != zzfeVar4) {
                        zzfe zzfeVar5 = zzfe.DENIED;
                        zzfeVar = (zzfeVar == zzfeVar5 || zzfeVar2 == zzfeVar5) ? zzfeVar5 : zzfe.GRANTED;
                    }
                }
            }
            if (zzfeVar != null) {
                enumMap.put(zzfgVar, zzfeVar);
            }
        }
        return new C1945x6(enumMap, 100);
    }

    public final C1945x6 l(C1945x6 c1945x6) {
        EnumMap enumMap = new EnumMap(zzfg.class);
        for (zzfg zzfgVar : zzff.STORAGE.zzb()) {
            zzfe zzfeVar = (zzfe) this.f18469a.get(zzfgVar);
            if (zzfeVar == zzfe.UNINITIALIZED) {
                zzfeVar = (zzfe) c1945x6.f18469a.get(zzfgVar);
            }
            if (zzfeVar != null) {
                enumMap.put(zzfgVar, zzfeVar);
            }
        }
        return new C1945x6(enumMap, this.f18470b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(b(this.f18470b));
        for (zzfg zzfgVar : zzff.STORAGE.zzb()) {
            sb2.append(',');
            sb2.append(zzfgVar.zze);
            sb2.append('=');
            zzfe zzfeVar = (zzfe) this.f18469a.get(zzfgVar);
            if (zzfeVar == null) {
                zzfeVar = zzfe.UNINITIALIZED;
            }
            sb2.append(zzfeVar);
        }
        return sb2.toString();
    }
}

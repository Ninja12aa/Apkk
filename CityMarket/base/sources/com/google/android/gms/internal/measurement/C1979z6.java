package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.common.collect.AbstractC2395t;
import com.google.common.collect.AbstractC2396u;
import com.google.common.collect.AbstractC2397v;
import com.google.common.collect.C2385i;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1979z6 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final com.google.common.collect.V f18528p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.common.collect.W f18529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.common.collect.W f18530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.common.collect.c0 f18531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final char[] f18532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f18534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f18535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f18536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f18537i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f18538j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f18539k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f18540l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f18541m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f18542n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f18543o;

    static {
        AbstractC2395t.b bVar = AbstractC2395t.f20876b;
        Object[] objArr = new Object[24];
        objArr[0] = "Version";
        objArr[1] = "GoogleConsent";
        objArr[2] = "VendorConsent";
        objArr[3] = "VendorLegitimateInterest";
        objArr[4] = "gdprApplies";
        objArr[5] = "EnableAdvertiserConsentMode";
        objArr[6] = "PolicyVersion";
        objArr[7] = "PurposeConsents";
        objArr[8] = "PurposeOneTreatment";
        objArr[9] = "Purpose1";
        objArr[10] = "Purpose3";
        objArr[11] = "Purpose4";
        System.arraycopy(new String[]{"Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics"}, 0, objArr, 12, 12);
        com.google.common.collect.S.a(24, objArr);
        f18528p = AbstractC2395t.i(24, objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1979z6(SharedPreferences sharedPreferences) {
        int i10;
        int i11;
        int i12;
        int i13;
        AbstractC2396u.a aVar;
        com.google.common.collect.l0 it;
        zzady zzadyVar;
        zzadx zzadxVar = zzadx.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
        zzfj zzfjVar = zzfj.CONSENT;
        zzadx zzadxVar2 = zzadx.IAB_TCF_PURPOSE_SELECT_BASIC_ADS;
        zzfj zzfjVar2 = zzfj.FLEXIBLE_LEGITIMATE_INTEREST;
        zzadx zzadxVar3 = zzadx.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
        zzadx zzadxVar4 = zzadx.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
        zzadx zzadxVar5 = zzadx.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
        zzadx zzadxVar6 = zzadx.IAB_TCF_PURPOSE_APPLY_MARKET_RESEARCH_TO_GENERATE_AUDIENCE_INSIGHTS;
        zzadx zzadxVar7 = zzadx.IAB_TCF_PURPOSE_DEVELOP_AND_IMPROVE_PRODUCTS;
        C2385i.a(zzadxVar, zzfjVar);
        C2385i.a(zzadxVar2, zzfjVar2);
        C2385i.a(zzadxVar3, zzfjVar);
        C2385i.a(zzadxVar4, zzfjVar);
        C2385i.a(zzadxVar5, zzfjVar2);
        C2385i.a(zzadxVar6, zzfjVar2);
        C2385i.a(zzadxVar7, zzfjVar2);
        com.google.common.collect.W wD = com.google.common.collect.W.d(7, new Object[]{zzadxVar, zzfjVar, zzadxVar2, zzfjVar2, zzadxVar3, zzfjVar, zzadxVar4, zzfjVar, zzadxVar5, zzfjVar2, zzadxVar6, zzfjVar2, zzadxVar7, zzfjVar2}, null);
        int i14 = AbstractC2397v.f20891c;
        com.google.common.collect.c0 c0Var = new com.google.common.collect.c0("CH");
        this.f18532d = new char[5];
        this.f18529a = wD;
        this.f18531c = c0Var;
        this.f18543o = sharedPreferences.contains("IABTCF_TCString");
        int i15 = -1;
        try {
            i10 = sharedPreferences.getInt("IABTCF_CmpSdkID", -1);
        } catch (ClassCastException unused) {
            i10 = -1;
        }
        this.f18533e = i10;
        try {
            i11 = sharedPreferences.getInt("IABTCF_PolicyVersion", -1);
        } catch (ClassCastException unused2) {
            i11 = -1;
        }
        this.f18536h = i11;
        try {
            try {
                try {
                    i12 = sharedPreferences.getInt("IABTCF_gdprApplies", -1);
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        zzadx zzadxVar8 = (zzadx) it.next();
                        int iZza = zzadxVar8.zza();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iZza).length() + 28);
                        sb2.append("IABTCF_PublisherRestrictions");
                        sb2.append(iZza);
                        String strB = b(sharedPreferences, sb2.toString());
                        if (TextUtils.isEmpty(strB) || strB.length() < 755) {
                            zzadyVar = zzady.PURPOSE_RESTRICTION_UNDEFINED;
                        } else {
                            int iDigit = Character.digit(strB.charAt(754), 10);
                            if (iDigit < 0 || iDigit > zzady.values().length || iDigit == 0) {
                                zzadyVar = zzady.PURPOSE_RESTRICTION_NOT_ALLOWED;
                            } else if (iDigit != 1) {
                                zzadyVar = iDigit != 2 ? zzady.PURPOSE_RESTRICTION_UNDEFINED : zzady.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST;
                            } else {
                                zzadyVar = zzady.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                            }
                        }
                        aVar.b(zzadxVar8, zzadyVar);
                    }
                } catch (ClassCastException unused3) {
                    i12 = -1;
                }
                i13 = sharedPreferences.getInt("IABTCF_PurposeOneTreatment", -1);
            } catch (ClassCastException unused4) {
                i13 = -1;
            }
            i15 = sharedPreferences.getInt("IABTCF_EnableAdvertiserConsentMode", -1);
        } catch (ClassCastException unused5) {
        }
        this.f18535g = i12;
        this.f18537i = i13;
        this.f18534f = i15;
        this.f18538j = b(sharedPreferences, "IABTCF_PublisherCC");
        aVar = new AbstractC2396u.a();
        AbstractC2397v abstractC2397vB = wD.f20883b;
        if (abstractC2397vB == null) {
            abstractC2397vB = wD.b();
            wD.f20883b = abstractC2397vB;
        }
        it = abstractC2397vB.iterator();
        this.f18530b = aVar.a(true);
        this.f18539k = b(sharedPreferences, "IABTCF_PurposeConsents");
        String strB2 = b(sharedPreferences, "IABTCF_VendorConsents");
        if (TextUtils.isEmpty(strB2) || strB2.length() < 755) {
            this.f18541m = false;
        } else {
            this.f18541m = strB2.charAt(754) == '1';
        }
        this.f18540l = b(sharedPreferences, "IABTCF_PurposeLegitimateInterests");
        String strB3 = b(sharedPreferences, "IABTCF_VendorLegitimateInterests");
        if (TextUtils.isEmpty(strB3) || strB3.length() < 755) {
            this.f18542n = false;
        } else {
            this.f18542n = strB3.charAt(754) == '1';
        }
        this.f18532d[0] = '2';
    }

    public static String b(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    public static final int g(zzadx zzadxVar) {
        if (zzadxVar == zzadx.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (zzadxVar == zzadx.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (zzadxVar == zzadx.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return zzadxVar == zzadx.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    public final boolean a(zzadx zzadxVar) {
        zzfj zzfjVar;
        char c10;
        int iG = g(zzadxVar);
        char[] cArr = this.f18532d;
        if (iG > 0 && (this.f18535g != 1 || this.f18534f != 1)) {
            cArr[iG] = '2';
        }
        if (f(zzadxVar) == zzady.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            c10 = '3';
        } else {
            if (zzadxVar == zzadx.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE && this.f18537i == 1 && this.f18531c.f20841d.equals(this.f18538j)) {
                if (iG > 0 && cArr[iG] != '2') {
                    cArr[iG] = '1';
                }
                return true;
            }
            com.google.common.collect.W w10 = this.f18529a;
            if (w10.containsKey(zzadxVar) && (zzfjVar = (zzfj) w10.get(zzadxVar)) != null) {
                int iOrdinal = zzfjVar.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            return f(zzadxVar) == zzady.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST ? e(zzadxVar) : d(zzadxVar);
                        }
                        if (iOrdinal == 3) {
                            return f(zzadxVar) == zzady.PURPOSE_RESTRICTION_REQUIRE_CONSENT ? d(zzadxVar) : e(zzadxVar);
                        }
                        c10 = '0';
                    } else if (f(zzadxVar) != zzady.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                        return e(zzadxVar);
                    }
                } else if (f(zzadxVar) != zzady.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                    return d(zzadxVar);
                }
                c10 = '8';
            } else {
                c10 = '0';
            }
        }
        if (iG <= 0 || cArr[iG] == '2') {
            return false;
        }
        cArr[iG] = c10;
        return false;
    }

    public final String c(zzadx zzadxVar) {
        String str = this.f18539k;
        String strValueOf = "0";
        String strValueOf2 = (TextUtils.isEmpty(str) || str.length() < zzadxVar.zza()) ? "0" : String.valueOf(str.charAt(zzadxVar.zza() - 1));
        String str2 = this.f18540l;
        if (!TextUtils.isEmpty(str2) && str2.length() >= zzadxVar.zza()) {
            strValueOf = String.valueOf(str2.charAt(zzadxVar.zza() - 1));
        }
        return String.valueOf(strValueOf2).concat(String.valueOf(strValueOf));
    }

    public final boolean d(zzadx zzadxVar) {
        char c10;
        int iG = g(zzadxVar);
        char[] cArr = this.f18532d;
        if (this.f18541m) {
            String str = this.f18539k;
            if (str.length() >= zzadxVar.zza()) {
                char cCharAt = str.charAt(zzadxVar.zza() - 1);
                boolean z10 = cCharAt == '1';
                if (iG > 0 && cArr[iG] != '2') {
                    cArr[iG] = cCharAt != '1' ? '6' : '1';
                }
                return z10;
            }
            c10 = '0';
        } else {
            c10 = '4';
        }
        if (iG > 0 && cArr[iG] != '2') {
            cArr[iG] = c10;
        }
        return false;
    }

    public final boolean e(zzadx zzadxVar) {
        char c10;
        int iG = g(zzadxVar);
        char[] cArr = this.f18532d;
        if (this.f18542n) {
            String str = this.f18540l;
            if (str.length() >= zzadxVar.zza()) {
                char cCharAt = str.charAt(zzadxVar.zza() - 1);
                boolean z10 = cCharAt == '1';
                if (iG > 0 && cArr[iG] != '2') {
                    cArr[iG] = cCharAt != '1' ? '7' : '1';
                }
                return z10;
            }
            c10 = '0';
        } else {
            c10 = '5';
        }
        if (iG > 0 && cArr[iG] != '2') {
            cArr[iG] = c10;
        }
        return false;
    }

    public final zzady f(zzadx zzadxVar) {
        Object obj = zzady.PURPOSE_RESTRICTION_UNDEFINED;
        Object obj2 = this.f18530b.get(zzadxVar);
        if (obj2 != null) {
            obj = obj2;
        }
        return (zzady) obj;
    }
}

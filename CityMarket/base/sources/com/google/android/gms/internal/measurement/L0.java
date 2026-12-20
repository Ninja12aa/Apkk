package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class L0 extends P0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final L0 f17542b = new L0();

    private L0() {
    }

    @Override // com.google.android.gms.internal.measurement.P0
    public final int c(A a10, int i10, String str, int i11, int i12, int i13) {
        I0 i0B;
        char cCharAt = str.charAt(i13);
        C cA = C.a(str, i12, i13, (cCharAt & ' ') == 0);
        zzaba zzabaVarZza = zzaba.zza(cCharAt);
        int i14 = i13 + 1;
        if (zzabaVarZza != null) {
            cA.getClass();
            if (!cA.d(zzabaVarZza.zzd(), zzabaVarZza.zzc().zza())) {
                throw O0.a(i11, i14, "invalid format specifier", str);
            }
            i0B = J0.b(i10, zzabaVarZza, cA);
        } else if (cCharAt == 't' || cCharAt == 'T') {
            if (!cA.d(160, false)) {
                throw O0.a(i11, i14, "invalid format specification", str);
            }
            int i15 = i13 + 2;
            if (i15 > str.length()) {
                throw O0.b(i11, "truncated format specifier", str);
            }
            zzadg zzadgVarZza = zzadg.zza(str.charAt(i14));
            if (zzadgVarZza == null) {
                throw O0.b(i14, "illegal date/time conversion", str);
            }
            i0B = H0.b(cA, i10, zzadgVarZza);
            i14 = i15;
        } else {
            if (cCharAt != 'h' && cCharAt != 'H') {
                throw O0.a(i11, i14, "invalid format specification", str);
            }
            if (!cA.d(160, false)) {
                throw O0.a(i11, i14, "invalid format specification", str);
            }
            i0B = new K0(cA, i10, cA);
        }
        int i16 = i0B.f17478a;
        if (i16 < 32) {
            a10.f17558b |= 1 << i16;
        }
        a10.f17559c = Math.max(a10.f17559c, i16);
        C1652g0 c1652g0 = a10.f17557a;
        N0 n10 = c1652g0.f18017a;
        int i17 = a10.f17264f;
        String str2 = c1652g0.f18018b;
        StringBuilder sb2 = a10.f17263e;
        n10.b(i17, i11, str2, sb2);
        Object[] objArr = a10.f17262d;
        int length = objArr.length;
        int i18 = i0B.f17478a;
        if (i18 < length) {
            Object obj = objArr[i18];
            if (obj != null) {
                i0B.a(a10, obj);
            } else {
                sb2.append("null");
            }
        } else {
            sb2.append("[ERROR: MISSING LOG ARGUMENT]");
        }
        a10.f17264f = i14;
        return i14;
    }
}

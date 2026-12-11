package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.measurement.m4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0897m4 extends AbstractC0863j0 {
    private static final C0897m4 zzl;
    private static volatile I0 zzm;
    private int zzb;
    private String zze = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zzf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zzg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zzh = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zzi = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zzj = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zzk = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C0897m4 c0897m4 = new C0897m4();
        zzl = c0897m4;
        AbstractC0863j0.o(C0897m4.class, c0897m4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzl, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i6 == 3) {
            return new C0897m4();
        }
        if (i6 == 4) {
            return new P3(zzl);
        }
        if (i6 == 5) {
            return zzl;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzm;
        if (i03 != null) {
            return i03;
        }
        synchronized (C0897m4.class) {
            try {
                i02 = zzm;
                if (i02 == null) {
                    i02 = new C0853i0(zzl);
                    zzm = i02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i02;
    }
}

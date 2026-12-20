package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzks {
    private static final String[] zza;
    private static final zzkw zzb;

    static {
        zzkw zzkxVar;
        String[] strArr = {"com.google.common.flogger.util.StackWalkerStackGetter", "com.google.common.flogger.util.JavaLangAccessStackGetter"};
        zza = strArr;
        int i10 = 0;
        while (true) {
            if (i10 >= 2) {
                zzkxVar = new zzkx();
                break;
            }
            try {
                zzkxVar = (zzkw) Class.forName(strArr[i10]).asSubclass(zzkw.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused) {
                zzkxVar = null;
            }
            if (zzkxVar != null) {
                break;
            } else {
                i10++;
            }
        }
        zzb = zzkxVar;
    }

    public static StackTraceElement zza(Class cls, int i10) {
        zzkt.zza(cls, "target");
        return zzb.zza(cls, 2);
    }
}

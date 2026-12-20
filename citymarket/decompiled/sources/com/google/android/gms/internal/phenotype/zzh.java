package com.google.android.gms.internal.phenotype;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;

/* loaded from: classes.dex */
public final class zzh<T> {
    private static final Object zzak = new Object();

    @SuppressLint({"StaticFieldLeak"})
    private static Context zzal = null;
    private static boolean zzam = false;
    private static volatile Boolean zzan;
    private static volatile Boolean zzbq;

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x0003, B:6:0x0009, B:9:0x001a, B:11:0x001e, B:12:0x0021, B:13:0x0023, B:18:0x0012), top: B:3:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void init(Context context) {
        boolean isDeviceProtectedStorage;
        synchronized (zzak) {
            try {
                if (Build.VERSION.SDK_INT >= 24) {
                    isDeviceProtectedStorage = context.isDeviceProtectedStorage();
                    if (isDeviceProtectedStorage) {
                        if (zzal != context) {
                            zzan = null;
                        }
                        zzal = context;
                    }
                }
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                if (zzal != context) {
                }
                zzal = context;
            } catch (Throwable th) {
                throw th;
            }
        }
        zzam = false;
    }

    public static void maybeInit(Context context) {
        if (zzal == null) {
            init(context);
        }
    }
}

package com.google.android.gms.internal.firebase_messaging;

import java.io.PrintStream;

/* loaded from: classes.dex */
public final class zzk {
    private static final zzn zza;
    private static final int zzb;

    static final class zza extends zzn {
        zza() {
        }

        @Override // com.google.android.gms.internal.firebase_messaging.zzn
        public final void zza(Throwable th, Throwable th2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0062  */
    static {
        Integer num;
        zzn zzaVar;
        try {
            num = zza();
        } catch (Throwable th) {
            th = th;
            num = null;
        }
        if (num != null) {
            try {
            } catch (Throwable th2) {
                th = th2;
                PrintStream printStream = System.err;
                String name = zza.class.getName();
                StringBuilder sb2 = new StringBuilder(name.length() + 133);
                sb2.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
                sb2.append(name);
                sb2.append("will be used. The error is: ");
                printStream.println(sb2.toString());
                th.printStackTrace(printStream);
                zzaVar = new zza();
                zza = zzaVar;
                zzb = num != null ? num.intValue() : 1;
            }
            if (num.intValue() >= 19) {
                zzaVar = new zzq();
                zza = zzaVar;
                zzb = num != null ? num.intValue() : 1;
            }
        }
        zzaVar = Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ^ true ? new zzo() : new zza();
        zza = zzaVar;
        zzb = num != null ? num.intValue() : 1;
    }

    private static Integer zza() {
        try {
            return (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
        } catch (Exception e10) {
            PrintStream printStream = System.err;
            printStream.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
            e10.printStackTrace(printStream);
            return null;
        }
    }

    public static void zza(Throwable th, Throwable th2) {
        zza.zza(th, th2);
    }
}

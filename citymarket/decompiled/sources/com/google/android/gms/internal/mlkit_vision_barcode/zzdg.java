package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.PrintStream;

/* loaded from: classes.dex */
public final class zzdg {
    static final zzda zza;

    static {
        zzda zzdeVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e10) {
                PrintStream printStream = System.err;
                printStream.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e10.printStackTrace(printStream);
            }
            zzdeVar = (num == null || num.intValue() < 19) ? !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new zzdd() : new zzde() : new zzdf();
        } catch (Throwable th) {
            PrintStream printStream2 = System.err;
            String name = zzde.class.getName();
            StringBuilder sb2 = new StringBuilder(name.length() + 133);
            sb2.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb2.append(name);
            sb2.append("will be used. The error is: ");
            printStream2.println(sb2.toString());
            th.printStackTrace(printStream2);
            zzdeVar = new zzde();
        }
        zza = zzdeVar;
        if (num == null) {
            return;
        }
        num.intValue();
    }

    public static void zza(Throwable th, Throwable th2) {
        zza.zza(th, th2);
    }
}

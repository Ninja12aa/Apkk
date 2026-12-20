package com.medallia.digital.mobilesdk;

import android.os.Environment;
import java.text.DecimalFormat;
import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C2589q0 {
    public static double a(long j10) {
        return j10 / 1048576.0d;
    }

    public static long a(double d10) {
        if (d10 == 0.0d) {
            return 0L;
        }
        return (long) (d10 / 1048576.0d);
    }

    public static boolean a() {
        return Environment.isExternalStorageRemovable() && Environment.getExternalStorageState().equals("mounted");
    }

    public static String b(double d10) {
        DecimalFormat decimalFormat = new DecimalFormat("#0.00");
        if (d10 > 0.0d) {
            Locale locale = Locale.US;
            return androidx.camera.camera2.pipe.internal.j.l(decimalFormat.format(a(d10)), " MB");
        }
        Locale locale2 = Locale.US;
        return "0 MB";
    }
}

package io.sentry.android.replay.util;

import android.os.Build;
import s5.C1677e;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l {
    public static String a(j jVar) {
        String str;
        G5.i.f("key", jVar);
        if (Build.VERSION.SDK_INT >= 31) {
            int i6 = k.f9733a[jVar.ordinal()];
            if (i6 != 1) {
                if (i6 == 2) {
                    str = Build.SOC_MANUFACTURER;
                } else {
                    throw new C1677e();
                }
            } else {
                str = Build.SOC_MODEL;
            }
            G5.i.c(str);
            return str;
        }
        return "";
    }
}

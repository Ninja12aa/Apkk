package com.google.android.gms.internal.identity;

import com.medallia.digital.mobilesdk.C2527f4;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SimpleDateFormat f17227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final StringBuilder f17228b;

    static {
        Locale locale = Locale.ROOT;
        f17227a = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", locale);
        new SimpleDateFormat("MM-dd HH:mm:ss", locale);
        f17228b = new StringBuilder(33);
    }

    public static void a(long j10, StringBuilder sb2) {
        if (j10 == 0) {
            sb2.append("0s");
            return;
        }
        sb2.ensureCapacity(sb2.length() + 27);
        boolean z10 = false;
        if (j10 < 0) {
            sb2.append("-");
            if (j10 != Long.MIN_VALUE) {
                j10 = -j10;
            } else {
                j10 = Long.MAX_VALUE;
                z10 = true;
            }
        }
        if (j10 >= C2527f4.b.f24738d) {
            sb2.append(j10 / C2527f4.b.f24738d);
            sb2.append("d");
            j10 %= C2527f4.b.f24738d;
        }
        if (true == z10) {
            j10 = 25975808;
        }
        if (j10 >= C2527f4.b.f24737c) {
            sb2.append(j10 / C2527f4.b.f24737c);
            sb2.append("h");
            j10 %= C2527f4.b.f24737c;
        }
        if (j10 >= C2527f4.b.f24736b) {
            sb2.append(j10 / C2527f4.b.f24736b);
            sb2.append("m");
            j10 %= C2527f4.b.f24736b;
        }
        if (j10 >= 1000) {
            sb2.append(j10 / 1000);
            sb2.append("s");
            j10 %= 1000;
        }
        if (j10 > 0) {
            sb2.append(j10);
            sb2.append("ms");
        }
    }
}

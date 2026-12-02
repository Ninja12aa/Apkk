package com.google.android.gms.internal.location;

import java.text.SimpleDateFormat;
import java.util.Locale;
import okhttp3.internal.ws.RealWebSocket;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a0 {

    /* renamed from: a, reason: collision with root package name */
    private static final SimpleDateFormat f7635a;

    /* renamed from: b, reason: collision with root package name */
    private static final SimpleDateFormat f7636b;

    /* renamed from: c, reason: collision with root package name */
    private static final StringBuilder f7637c;

    static {
        Locale locale = Locale.ROOT;
        f7635a = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", locale);
        f7636b = new SimpleDateFormat("MM-dd HH:mm:ss", locale);
        f7637c = new StringBuilder(33);
    }

    public static String a(long j6) {
        String sb;
        StringBuilder sb2 = f7637c;
        synchronized (sb2) {
            sb2.setLength(0);
            b(j6, sb2);
            sb = sb2.toString();
        }
        return sb;
    }

    public static void b(long j6, StringBuilder sb) {
        if (j6 == 0) {
            sb.append("0s");
            return;
        }
        sb.ensureCapacity(sb.length() + 27);
        boolean z6 = false;
        if (j6 < 0) {
            sb.append("-");
            if (j6 != Long.MIN_VALUE) {
                j6 = -j6;
            } else {
                j6 = Long.MAX_VALUE;
                z6 = true;
            }
        }
        if (j6 >= 86400000) {
            sb.append(j6 / 86400000);
            sb.append("d");
            j6 %= 86400000;
        }
        if (true == z6) {
            j6 = 25975808;
        }
        if (j6 >= 3600000) {
            sb.append(j6 / 3600000);
            sb.append("h");
            j6 %= 3600000;
        }
        if (j6 >= RealWebSocket.CANCEL_AFTER_CLOSE_MILLIS) {
            sb.append(j6 / RealWebSocket.CANCEL_AFTER_CLOSE_MILLIS);
            sb.append("m");
            j6 %= RealWebSocket.CANCEL_AFTER_CLOSE_MILLIS;
        }
        if (j6 >= 1000) {
            sb.append(j6 / 1000);
            sb.append("s");
            j6 %= 1000;
        }
        if (j6 > 0) {
            sb.append(j6);
            sb.append("ms");
        }
    }
}

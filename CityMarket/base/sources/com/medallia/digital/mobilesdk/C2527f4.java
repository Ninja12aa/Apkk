package com.medallia.digital.mobilesdk;

import android.text.format.DateFormat;
import java.util.Calendar;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.f4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2527f4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24729a = "yyyy-MM-dd";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f24730b = "HH:mm:ss";

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.f4$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected static final int f24731a = 1024;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected static final int f24732b = 1048576;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final double f24733c = 8.0d;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected static final double f24734d = 7.62939453125E-6d;
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.f4$b */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final long f24735a = 1000;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final long f24736b = 60000;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final long f24737c = 3600000;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final long f24738d = 86400000;
    }

    public static String a(long j10) {
        return a(j10, "yyyy-MM-dd HH:mm:ss");
    }

    private static String a(long j10, String str) {
        if (j10 <= 0) {
            return "";
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j10);
        return DateFormat.format(str, calendar).toString();
    }

    public static String b(long j10) {
        return a(j10, f24730b);
    }
}

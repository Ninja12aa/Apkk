package com.medallia.digital.mobilesdk;

import android.text.format.DateFormat;
import java.util.Calendar;

/* loaded from: classes3.dex */
public final class k8 {

    /* renamed from: a, reason: collision with root package name */
    private static final String f23781a = "yyyy-MM-dd";

    /* renamed from: b, reason: collision with root package name */
    private static final String f23782b = "HH:mm:ss";

    protected static class a {

        /* renamed from: a, reason: collision with root package name */
        protected static final int f23783a = 1024;

        /* renamed from: b, reason: collision with root package name */
        protected static final int f23784b = 1048576;

        /* renamed from: c, reason: collision with root package name */
        private static final double f23785c = 8.0d;

        /* renamed from: d, reason: collision with root package name */
        protected static final double f23786d = 7.62939453125E-6d;

        protected a() {
        }
    }

    protected static class b {

        /* renamed from: a, reason: collision with root package name */
        public static final long f23787a = 1000;

        /* renamed from: b, reason: collision with root package name */
        public static final long f23788b = 60000;

        /* renamed from: c, reason: collision with root package name */
        public static final long f23789c = 3600000;

        /* renamed from: d, reason: collision with root package name */
        public static final long f23790d = 86400000;

        protected b() {
        }
    }

    protected static String a(long j10) {
        return a(j10, "yyyy-MM-dd HH:mm:ss");
    }

    public static String b(long j10) {
        return a(j10, f23782b);
    }

    private static String a(long j10, String str) {
        if (j10 <= 0) {
            return "";
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j10);
        return DateFormat.format(str, calendar).toString();
    }
}

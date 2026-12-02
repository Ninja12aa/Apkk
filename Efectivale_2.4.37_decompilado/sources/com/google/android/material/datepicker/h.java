package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Build;
import android.text.format.DateUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class h {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static androidx.core.util.c a(Long l6, Long l7) {
        return b(l6, l7, null);
    }

    static androidx.core.util.c b(Long l6, Long l7, SimpleDateFormat simpleDateFormat) {
        if (l6 == null && l7 == null) {
            return androidx.core.util.c.a(null, null);
        }
        if (l6 == null) {
            return androidx.core.util.c.a(null, d(l7.longValue(), simpleDateFormat));
        }
        if (l7 == null) {
            return androidx.core.util.c.a(d(l6.longValue(), simpleDateFormat), null);
        }
        Calendar o6 = q.o();
        Calendar q6 = q.q();
        q6.setTimeInMillis(l6.longValue());
        Calendar q7 = q.q();
        q7.setTimeInMillis(l7.longValue());
        if (simpleDateFormat != null) {
            return androidx.core.util.c.a(simpleDateFormat.format(new Date(l6.longValue())), simpleDateFormat.format(new Date(l7.longValue())));
        }
        if (q6.get(1) == q7.get(1)) {
            if (q6.get(1) == o6.get(1)) {
                return androidx.core.util.c.a(g(l6.longValue(), Locale.getDefault()), g(l7.longValue(), Locale.getDefault()));
            }
            return androidx.core.util.c.a(g(l6.longValue(), Locale.getDefault()), n(l7.longValue(), Locale.getDefault()));
        }
        return androidx.core.util.c.a(n(l6.longValue(), Locale.getDefault()), n(l7.longValue(), Locale.getDefault()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String c(long j6) {
        return d(j6, null);
    }

    static String d(long j6, SimpleDateFormat simpleDateFormat) {
        if (simpleDateFormat != null) {
            return simpleDateFormat.format(new Date(j6));
        }
        if (q(j6)) {
            return f(j6);
        }
        return m(j6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String e(Context context, long j6, boolean z6, boolean z7, boolean z8) {
        String j7 = j(j6);
        if (z6) {
            j7 = String.format(context.getString(t2.i.H), j7);
        }
        if (z7) {
            return String.format(context.getString(t2.i.D), j7);
        }
        if (z8) {
            return String.format(context.getString(t2.i.f14852r), j7);
        }
        return j7;
    }

    static String f(long j6) {
        return g(j6, Locale.getDefault());
    }

    static String g(long j6, Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return q.c(locale).format(new Date(j6));
        }
        return q.l(locale).format(new Date(j6));
    }

    static String h(long j6) {
        return i(j6, Locale.getDefault());
    }

    static String i(long j6, Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return q.d(locale).format(new Date(j6));
        }
        return q.j(locale).format(new Date(j6));
    }

    static String j(long j6) {
        if (q(j6)) {
            return h(j6);
        }
        return o(j6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String k(Context context, int i6) {
        if (q.o().get(1) == i6) {
            return String.format(context.getString(t2.i.f14857w), Integer.valueOf(i6));
        }
        return String.format(context.getString(t2.i.f14858x), Integer.valueOf(i6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String l(long j6) {
        return DateUtils.formatDateTime(null, j6, 8228);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String m(long j6) {
        return n(j6, Locale.getDefault());
    }

    static String n(long j6, Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return q.s(locale).format(new Date(j6));
        }
        return q.k(locale).format(new Date(j6));
    }

    static String o(long j6) {
        return p(j6, Locale.getDefault());
    }

    static String p(long j6, Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return q.t(locale).format(new Date(j6));
        }
        return q.j(locale).format(new Date(j6));
    }

    private static boolean q(long j6) {
        Calendar o6 = q.o();
        Calendar q6 = q.q();
        q6.setTimeInMillis(j6);
        if (o6.get(1) == q6.get(1)) {
            return true;
        }
        return false;
    }
}

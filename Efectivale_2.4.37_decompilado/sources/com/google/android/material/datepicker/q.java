package com.google.android.material.datepicker;

import android.content.res.Resources;
import android.icu.text.DateFormat;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    static AtomicReference f9504a = new AtomicReference();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long a(long j6) {
        Calendar q6 = q();
        q6.setTimeInMillis(j6);
        return f(q6).getTimeInMillis();
    }

    private static int b(String str, String str2, int i6, int i7) {
        while (i7 >= 0 && i7 < str.length() && str2.indexOf(str.charAt(i7)) == -1) {
            if (str.charAt(i7) != '\'') {
                i7 += i6;
            }
            do {
                i7 += i6;
                if (i7 >= 0 && i7 < str.length()) {
                }
                i7 += i6;
            } while (str.charAt(i7) != '\'');
            i7 += i6;
        }
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static DateFormat c(Locale locale) {
        return e("MMMd", locale);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static DateFormat d(Locale locale) {
        return e("MMMEd", locale);
    }

    private static DateFormat e(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(p());
        return instanceForSkeleton;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Calendar f(Calendar calendar) {
        Calendar r6 = r(calendar);
        Calendar q6 = q();
        q6.set(r6.get(1), r6.get(2), r6.get(5));
        return q6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SimpleDateFormat g() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(((SimpleDateFormat) java.text.DateFormat.getDateInstance(3, Locale.getDefault())).toPattern().replaceAll("\\s+", ""), Locale.getDefault());
        simpleDateFormat.setTimeZone(n());
        simpleDateFormat.setLenient(false);
        return simpleDateFormat;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String h(Resources resources, SimpleDateFormat simpleDateFormat) {
        String pattern = simpleDateFormat.toPattern();
        String string = resources.getString(t2.i.G);
        String string2 = resources.getString(t2.i.F);
        String string3 = resources.getString(t2.i.E);
        if (pattern.replaceAll("[^y]", "").length() == 1) {
            pattern = pattern.replace("y", "yyyy");
        }
        return pattern.replace("d", string3).replace("M", string2).replace("y", string);
    }

    private static java.text.DateFormat i(int i6, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(i6, locale);
        dateInstance.setTimeZone(n());
        return dateInstance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static java.text.DateFormat j(Locale locale) {
        return i(0, locale);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static java.text.DateFormat k(Locale locale) {
        return i(2, locale);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static java.text.DateFormat l(Locale locale) {
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) k(locale);
        simpleDateFormat.applyPattern(u(simpleDateFormat.toPattern()));
        return simpleDateFormat;
    }

    static p m() {
        p pVar = (p) f9504a.get();
        if (pVar == null) {
            return p.c();
        }
        return pVar;
    }

    private static TimeZone n() {
        return DesugarTimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Calendar o() {
        Calendar a7 = m().a();
        a7.set(11, 0);
        a7.set(12, 0);
        a7.set(13, 0);
        a7.set(14, 0);
        a7.setTimeZone(n());
        return a7;
    }

    private static android.icu.util.TimeZone p() {
        return android.icu.util.TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Calendar q() {
        return r(null);
    }

    static Calendar r(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(n());
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static DateFormat s(Locale locale) {
        return e("yMMMd", locale);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static DateFormat t(Locale locale) {
        return e("yMMMEd", locale);
    }

    private static String u(String str) {
        int b7 = b(str, "yY", 1, 0);
        if (b7 >= str.length()) {
            return str;
        }
        String str2 = "EMd";
        int b8 = b(str, "EMd", 1, b7);
        if (b8 < str.length()) {
            str2 = "EMd,";
        }
        return str.replace(str.substring(b(str, str2, -1, b7) + 1, b8), " ").trim();
    }
}

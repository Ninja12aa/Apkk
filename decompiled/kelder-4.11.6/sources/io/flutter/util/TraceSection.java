package io.flutter.util;

import X2.AbstractC0239e4;
import android.os.Build;
import android.os.Trace;
import d1.AbstractC1272a;

/* loaded from: classes.dex */
public final class TraceSection implements AutoCloseable {
    private TraceSection(String str) {
        begin(str);
    }

    public static void begin(String str) {
        Trace.beginSection(AbstractC0239e4.d(cropSectionName(str)));
    }

    public static void beginAsyncSection(String str, int i5) {
        String cropSectionName = cropSectionName(str);
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC1272a.a(AbstractC0239e4.d(cropSectionName), i5);
            return;
        }
        String d4 = AbstractC0239e4.d(cropSectionName);
        try {
            if (AbstractC0239e4.f3804c == null) {
                AbstractC0239e4.f3804c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            AbstractC0239e4.f3804c.invoke(null, Long.valueOf(AbstractC0239e4.f3802a), d4, Integer.valueOf(i5));
        } catch (Exception e6) {
            AbstractC0239e4.a("asyncTraceBegin", e6);
        }
    }

    private static String cropSectionName(String str) {
        if (str.length() < 124) {
            return str;
        }
        return str.substring(0, 124) + "...";
    }

    public static void end() {
        Trace.endSection();
    }

    public static void endAsyncSection(String str, int i5) {
        String cropSectionName = cropSectionName(str);
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC1272a.b(AbstractC0239e4.d(cropSectionName), i5);
            return;
        }
        String d4 = AbstractC0239e4.d(cropSectionName);
        try {
            if (AbstractC0239e4.f3805d == null) {
                AbstractC0239e4.f3805d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            AbstractC0239e4.f3805d.invoke(null, Long.valueOf(AbstractC0239e4.f3802a), d4, Integer.valueOf(i5));
        } catch (Exception e6) {
            AbstractC0239e4.a("asyncTraceEnd", e6);
        }
    }

    public static TraceSection scoped(String str) {
        return new TraceSection(str);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        end();
    }
}

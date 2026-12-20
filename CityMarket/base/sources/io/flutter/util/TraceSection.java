package io.flutter.util;

import android.os.Build;
import android.os.Trace;
import androidx.annotation.NonNull;
import java.lang.reflect.Method;
import p174kotlin.jvm.internal.Intrinsics;
import p366x1.a;
import p366x1.b;

/* JADX INFO: loaded from: classes3.dex */
public final class TraceSection implements AutoCloseable {
    private TraceSection(String str) {
        begin(str);
    }

    public static void begin(@NonNull String str) {
        a.a(cropSectionName(str));
    }

    public static void beginAsyncSection(String str, int i10) {
        String methodName = cropSectionName(str);
        a aVar = a.f37315a;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        int i11 = Build.VERSION.SDK_INT;
        a aVar2 = a.f37315a;
        if (i11 >= 29) {
            b bVar = b.f37321a;
            aVar2.getClass();
            String strD = a.d(methodName);
            bVar.getClass();
            b.a(strD, i10);
            return;
        }
        aVar2.getClass();
        String strD2 = a.d(methodName);
        try {
            if (a.f37318d == null) {
                a.f37318d = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            Method method = a.f37318d;
            if (method == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            method.invoke(null, Long.valueOf(a.f37316b), strD2, Integer.valueOf(i10));
        } catch (Exception e10) {
            a.b("asyncTraceBegin", e10);
        }
    }

    private static String cropSectionName(@NonNull String str) {
        if (str.length() < 124) {
            return str;
        }
        return str.substring(0, 124) + "...";
    }

    public static void end() {
        a aVar = a.f37315a;
        Trace.endSection();
    }

    public static void endAsyncSection(String str, int i10) {
        String methodName = cropSectionName(str);
        a aVar = a.f37315a;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        int i11 = Build.VERSION.SDK_INT;
        a aVar2 = a.f37315a;
        if (i11 >= 29) {
            b bVar = b.f37321a;
            aVar2.getClass();
            String strD = a.d(methodName);
            bVar.getClass();
            b.b(strD, i10);
            return;
        }
        aVar2.getClass();
        String strD2 = a.d(methodName);
        try {
            if (a.f37319e == null) {
                a.f37319e = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            Method method = a.f37319e;
            if (method == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            method.invoke(null, Long.valueOf(a.f37316b), strD2, Integer.valueOf(i10));
        } catch (Exception e10) {
            a.b("asyncTraceEnd", e10);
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

package com.google.android.gms.internal.measurement;

import B.C0028p;
import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.UserManager;
import android.system.Os;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;

/* renamed from: com.google.android.gms.internal.measurement.j5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0868j5 {

    /* renamed from: a, reason: collision with root package name */
    public static UserManager f7396a = null;

    /* renamed from: b, reason: collision with root package name */
    public static volatile boolean f7397b = false;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f7398c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static volatile C0028p f7399d;

    /* renamed from: e, reason: collision with root package name */
    public static volatile C0028p f7400e;

    public static IOException a(Y6 y6, Uri uri, IOException iOException, String str) {
        try {
            C0890l7 c0890l7 = new C0890l7();
            c0890l7.f7435S = true;
            File file = (File) y6.a(uri, c0890l7);
            return file.exists() ? file.isFile() ? file.canRead() ? file.canWrite() ? d(file, iOException, str) : d(file, iOException, str) : file.canWrite() ? d(file, iOException, str) : d(file, iOException, str) : file.canRead() ? file.canWrite() ? d(file, iOException, str) : d(file, iOException, str) : file.canWrite() ? d(file, iOException, str) : d(file, iOException, str) : d(file, iOException, str);
        } catch (IOException unused) {
            return new IOException(iOException);
        }
    }

    public static void b(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str.concat(" must not be null"));
        }
    }

    public static A2 c(C0903n0 c0903n0, G3 g32, ArrayList arrayList, boolean z2) {
        A2 a22;
        AbstractC0801c8.f("reduce", 1, arrayList);
        AbstractC0801c8.g("reduce", 2, arrayList);
        A2 e6 = ((G2) g32.f6848U).e(g32, (A2) arrayList.get(0));
        if (!(e6 instanceof O1)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (arrayList.size() == 2) {
            a22 = ((G2) g32.f6848U).e(g32, (A2) arrayList.get(1));
            if (a22 instanceof S0) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (c0903n0.s() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            a22 = null;
        }
        O1 o12 = (O1) e6;
        int s6 = c0903n0.s();
        int i5 = z2 ? 0 : s6 - 1;
        int i6 = z2 ? s6 - 1 : 0;
        int i7 = true == z2 ? 1 : -1;
        if (a22 == null) {
            a22 = c0903n0.t(i5);
            i5 += i7;
        }
        while ((i6 - i5) * i7 >= 0) {
            if (c0903n0.v(i5)) {
                a22 = o12.d(g32, Arrays.asList(a22, c0903n0.t(i5), new C0904n1(Double.valueOf(i5)), c0903n0));
                if (a22 instanceof S0) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i5 += i7;
            } else {
                i5 += i7;
            }
        }
        return a22;
    }

    public static IOException d(File file, IOException iOException, String str) {
        File parentFile = file.getParentFile();
        return parentFile == null ? f(file, iOException, str) : parentFile.exists() ? parentFile.isDirectory() ? parentFile.canRead() ? parentFile.canWrite() ? f(file, iOException, str) : f(file, iOException, str) : parentFile.canWrite() ? f(file, iOException, str) : f(file, iOException, str) : parentFile.canRead() ? parentFile.canWrite() ? f(file, iOException, str) : f(file, iOException, str) : parentFile.canWrite() ? f(file, iOException, str) : f(file, iOException, str) : f(file, iOException, str);
    }

    public static C0903n0 e(C0903n0 c0903n0, G3 g32, C1012z2 c1012z2, Boolean bool, Boolean bool2) {
        C0903n0 c0903n02 = new C0903n0();
        Iterator r6 = c0903n0.r();
        while (r6.hasNext()) {
            int intValue = ((Integer) r6.next()).intValue();
            if (c0903n0.v(intValue)) {
                A2 d4 = c1012z2.d(g32, Arrays.asList(c0903n0.t(intValue), new C0904n1(Double.valueOf(intValue)), c0903n0));
                if (d4.a().equals(bool)) {
                    break;
                }
                if (bool2 == null || d4.a().equals(bool2)) {
                    c0903n02.u(intValue, d4);
                }
            }
        }
        return c0903n02;
    }

    public static IOException f(File file, IOException iOException, String str) {
        String concat;
        try {
            Locale locale = Locale.US;
            String str2 = " canonical[" + file.getCanonicalPath() + "] freeSpace[" + file.getFreeSpace() + "] protoName[" + str + "]";
            StringBuilder sb = new StringBuilder(str2.length() + 16);
            sb.append("Inoperable file:");
            sb.append(str2);
            concat = sb.toString();
            try {
                String str3 = " mode[" + Os.stat(file.getCanonicalPath()).st_mode + "]";
                StringBuilder sb2 = new StringBuilder(concat.length() + str3.length());
                sb2.append(concat);
                sb2.append(str3);
                concat = sb2.toString();
            } catch (Exception unused) {
            }
        } catch (IOException unused2) {
            concat = "Inoperable file:".concat(" failed");
        }
        return new IOException(concat, iOException);
    }

    public static final void g(Level level, Executor executor, Exception exc, String str, Object... objArr) {
        RunnableC0858i5 runnableC0858i5 = new RunnableC0858i5(level, exc, str, objArr, 1);
        int i5 = X7.f7196a;
        executor.execute(new B2.k(new kotlin.jvm.internal.u(), I7.a(), runnableC0858i5, 3));
    }

    public static r3.r h(Context context, Callable callable, Executor executor) {
        P2 p22 = new P2(9, callable);
        if (i(context)) {
            r3.a0 a0Var = new r3.a0();
            a0Var.f11652a0 = new r3.Z(a0Var, p22);
            executor.execute(a0Var);
            return a0Var;
        }
        r3.Y y6 = new r3.Y();
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        C0848h5 c0848h5 = new C0848h5(atomicBoolean, context, y6, p22, executor);
        context.registerReceiver(c0848h5, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        if (!i(context) || !atomicBoolean.compareAndSet(false, true)) {
            y6.addListener(new RunnableC0858i5(y6, atomicBoolean, context, c0848h5, 0), r3.C.f11609S);
            return y6;
        }
        try {
            context.unregisterReceiver(c0848h5);
        } catch (IllegalArgumentException e6) {
            Log.w("DirectBootUtils", "Failed to unregister receiver", e6);
        }
        r3.a0 a0Var2 = new r3.a0();
        a0Var2.f11652a0 = new r3.Z(a0Var2, p22);
        executor.execute(a0Var2);
        y6.o(a0Var2);
        return y6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0039, code lost:
    
        if (r3.isUserRunning(android.os.Process.myUserHandle()) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003b, code lost:
    
        r5 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean i(android.content.Context r7) {
        /*
            boolean r0 = com.google.android.gms.internal.measurement.AbstractC0868j5.f7397b
            r1 = 1
            if (r0 == 0) goto L6
            return r1
        L6:
            java.lang.Class<com.google.android.gms.internal.measurement.j5> r0 = com.google.android.gms.internal.measurement.AbstractC0868j5.class
            monitor-enter(r0)
            boolean r2 = com.google.android.gms.internal.measurement.AbstractC0868j5.f7397b     // Catch: java.lang.Throwable -> Lf
            if (r2 == 0) goto L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r1
        Lf:
            r7 = move-exception
            goto L54
        L11:
            r2 = r1
        L12:
            r3 = 2
            r4 = 0
            r5 = 0
            if (r2 > r3) goto L4a
            android.os.UserManager r3 = com.google.android.gms.internal.measurement.AbstractC0868j5.f7396a     // Catch: java.lang.Throwable -> Lf
            if (r3 != 0) goto L25
            java.lang.Class<android.os.UserManager> r3 = android.os.UserManager.class
            java.lang.Object r3 = r7.getSystemService(r3)     // Catch: java.lang.Throwable -> Lf
            android.os.UserManager r3 = (android.os.UserManager) r3     // Catch: java.lang.Throwable -> Lf
            com.google.android.gms.internal.measurement.AbstractC0868j5.f7396a = r3     // Catch: java.lang.Throwable -> Lf
        L25:
            android.os.UserManager r3 = com.google.android.gms.internal.measurement.AbstractC0868j5.f7396a     // Catch: java.lang.Throwable -> Lf
            if (r3 != 0) goto L2b
            r5 = r1
            goto L4e
        L2b:
            boolean r6 = r3.isUserUnlocked()     // Catch: java.lang.Throwable -> Lf java.lang.NullPointerException -> L3d
            if (r6 != 0) goto L3b
            android.os.UserHandle r6 = android.os.Process.myUserHandle()     // Catch: java.lang.Throwable -> Lf java.lang.NullPointerException -> L3d
            boolean r7 = r3.isUserRunning(r6)     // Catch: java.lang.Throwable -> Lf java.lang.NullPointerException -> L3d
            if (r7 != 0) goto L4a
        L3b:
            r5 = r1
            goto L4a
        L3d:
            r3 = move-exception
            java.lang.String r5 = "DirectBootUtils"
            java.lang.String r6 = "Failed to check if user is unlocked."
            android.util.Log.w(r5, r6, r3)     // Catch: java.lang.Throwable -> Lf
            com.google.android.gms.internal.measurement.AbstractC0868j5.f7396a = r4     // Catch: java.lang.Throwable -> Lf
            int r2 = r2 + 1
            goto L12
        L4a:
            if (r5 == 0) goto L4e
            com.google.android.gms.internal.measurement.AbstractC0868j5.f7396a = r4     // Catch: java.lang.Throwable -> Lf
        L4e:
            if (r5 == 0) goto L52
            com.google.android.gms.internal.measurement.AbstractC0868j5.f7397b = r1     // Catch: java.lang.Throwable -> Lf
        L52:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r5
        L54:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC0868j5.i(android.content.Context):boolean");
    }
}

package com.onesignal.common.threading;

import android.content.Context;
import android.util.Log;
import com.onesignal.debug.LogLevel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.L0;

/* JADX INFO: compiled from: OneSignalDispatchers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onesignal/common/threading/z;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static volatile InterfaceC2644f f25745c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f25748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public static A f25749g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile boolean f25750h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final z f25743a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ThreadLocal<Boolean> f25744b = new ThreadLocal<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final Object f25746d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final Object f25747e = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Object f25751i = new Object();

    private z() {
    }

    public static InterfaceC2644f a() {
        A a10;
        boolean z10;
        InterfaceC2644f interfaceC2644f = f25745c;
        if (interfaceC2644f != null) {
            return interfaceC2644f;
        }
        Object obj = f25746d;
        synchronized (obj) {
            try {
                InterfaceC2644f interfaceC2644f2 = f25745c;
                if (interfaceC2644f2 != null) {
                    return interfaceC2644f2;
                }
                y context = new y(p041c9.a.f16537a);
                Intrinsics.checkNotNullParameter(context, "context");
                try {
                    C2645g.f25675a.getClass();
                    a10 = B.a(context);
                } catch (Throwable th) {
                    a10 = new A(new r(), "off, choice failed", true, th);
                }
                InterfaceC2644f interfaceC2644f3 = f25745c;
                if (interfaceC2644f3 != null) {
                    a10.f25605a.shutdown();
                } else {
                    C c10 = C.f25610a;
                    String mode = a10.f25605a instanceof r ? "lazy" : "bootstrap";
                    String detail = a10.f25606b;
                    c10.getClass();
                    Intrinsics.checkNotNullParameter(mode, "mode");
                    Intrinsics.checkNotNullParameter(detail, "detail");
                    if (C.f25612c.compareAndSet(-1L, C.d())) {
                        C.f25613d = mode;
                        C.f25614e = detail;
                    }
                    f25745c = a10.f25605a;
                }
                if (!Thread.holdsLock(obj)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(a10.f25606b);
                    sb2.append("; pools=");
                    sb2.append(a10.f25605a instanceof r ? "lazy" : "bootstrap");
                    e(sb2.toString(), a10.f25608d, a10.f25607c);
                    if (a10.f25607c) {
                        synchronized (f25747e) {
                            z10 = f25748f;
                            C2645g.f25675a.getClass();
                            if (!z10) {
                                f25749g = a10;
                            }
                        }
                        if (z10) {
                            g(a10);
                        }
                    }
                }
                if (interfaceC2644f3 == null) {
                    interfaceC2644f3 = a10.f25605a;
                }
                return interfaceC2644f3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @NotNull
    public static L0 b(@NotNull Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return C3279g.e(a().b(), null, null, new u(block, null), 3);
    }

    @NotNull
    public static L0 c(@NotNull Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return C3279g.e(a().e(), null, null, new v(block, null), 3);
    }

    public static void e(@NotNull String message, @Nullable Throwable th, boolean z10) {
        Intrinsics.checkNotNullParameter(message, "message");
        String str = "sdk_dispatcher_bootstrap: " + message;
        try {
            if (S9.a.a(z10 ? LogLevel.WARN : LogLevel.INFO)) {
                if (z10) {
                    Log.w("OneSignal", str, th);
                } else {
                    Log.i("OneSignal", str);
                }
            }
        } catch (RuntimeException unused) {
        }
    }

    public static void g(A a10) {
        try {
            StringBuilder sb2 = new StringBuilder("OneSignalDispatchers: sdk_dispatcher_bootstrap ");
            StringBuilder sb3 = new StringBuilder();
            sb3.append(a10.f25606b);
            sb3.append("; pools=");
            sb3.append(a10.f25605a instanceof r ? "lazy" : "bootstrap");
            sb2.append(sb3.toString());
            S9.a.i(sb2.toString(), a10.f25608d);
        } catch (RuntimeException unused) {
        }
    }

    public final void d(@NotNull String message, @NotNull Throwable error) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(error, "error");
        ThreadLocal<Boolean> threadLocal = f25744b;
        Boolean bool = threadLocal.get();
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.a(bool, bool2)) {
            e(message, error, true);
            return;
        }
        threadLocal.set(bool2);
        try {
            try {
                S9.a.i("OneSignalDispatchers: " + message, error);
            } catch (RuntimeException unused) {
                e(message, error, true);
            }
        } finally {
            threadLocal.remove();
        }
    }

    public final void f(@Nullable Context context) {
        Context applicationContext;
        if (context != null) {
            p041c9.a.f16537a.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            if (p041c9.a.f16538b == null) {
                try {
                    applicationContext = context.getApplicationContext();
                } catch (Throwable unused) {
                    applicationContext = null;
                }
                p041c9.a.f16538b = applicationContext;
            }
        }
        if (f25750h) {
            return;
        }
        synchronized (f25751i) {
            if (f25750h) {
                return;
            }
            f25750h = true;
            Unit unit = Unit.f31176a;
            try {
                a().d();
            } catch (Throwable th) {
                synchronized (f25751i) {
                    f25750h = false;
                    Unit unit2 = Unit.f31176a;
                    d("prewarm failed", th);
                }
            }
        }
    }
}

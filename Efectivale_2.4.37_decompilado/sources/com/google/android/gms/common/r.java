package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.internal.zzag;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: e, reason: collision with root package name */
    private static volatile zzag f7523e;

    /* renamed from: g, reason: collision with root package name */
    private static Context f7525g;

    /* renamed from: a, reason: collision with root package name */
    static final p f7519a = new j(n.E0("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));

    /* renamed from: b, reason: collision with root package name */
    static final p f7520b = new k(n.E0("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));

    /* renamed from: c, reason: collision with root package name */
    static final p f7521c = new l(n.E0("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));

    /* renamed from: d, reason: collision with root package name */
    static final p f7522d = new m(n.E0("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));

    /* renamed from: f, reason: collision with root package name */
    private static final Object f7524f = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static w a(String str, n nVar, boolean z6, boolean z7) {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return f(str, nVar, z6, z7);
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static w b(String str, boolean z6, boolean z7, boolean z8) {
        return g(str, z6, false, false, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ String c(boolean z6, String str, n nVar) {
        String str2;
        if (!z6 && f(str, nVar, true, false).f7581a) {
            str2 = "debug cert rejected";
        } else {
            str2 = "not allowed";
        }
        MessageDigest b7 = a2.a.b("SHA-256");
        t1.e.m(b7);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", str2, str, a2.i.a(b7.digest(nVar.F0())), Boolean.valueOf(z6), "12451000.false");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void d(Context context) {
        synchronized (r.class) {
            if (f7525g == null) {
                if (context != null) {
                    f7525g = context.getApplicationContext();
                    return;
                }
                return;
            }
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean e() {
        boolean z6;
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                h();
                z6 = f7523e.zzi();
            } finally {
                StrictMode.setThreadPolicy(allowThreadDiskReads);
            }
        } catch (RemoteException | DynamiteModule.a e6) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e6);
            z6 = false;
        }
        return z6;
    }

    private static w f(final String str, final n nVar, final boolean z6, boolean z7) {
        try {
            h();
            t1.e.m(f7525g);
            try {
                if (f7523e.l(new zzs(str, nVar, z6, z7), com.google.android.gms.dynamic.b.F0(f7525g.getPackageManager()))) {
                    return w.b();
                }
                return new v(new Callable() { // from class: com.google.android.gms.common.i
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return r.c(z6, str, nVar);
                    }
                }, null);
            } catch (RemoteException e6) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e6);
                return w.d("module call", e6);
            }
        } catch (DynamiteModule.a e7) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e7);
            return w.d("module init: ".concat(String.valueOf(e7.getMessage())), e7);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [com.google.android.gms.dynamic.IObjectWrapper, android.os.IBinder] */
    private static w g(String str, boolean z6, boolean z7, boolean z8, boolean z9) {
        w d6;
        zzq V;
        PackageManager.NameNotFoundException nameNotFoundException;
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            t1.e.m(f7525g);
            try {
                h();
                zzo zzoVar = new zzo(str, z6, false, com.google.android.gms.dynamic.b.F0(f7525g), false, true);
                try {
                    if (z9) {
                        V = f7523e.L(zzoVar);
                    } else {
                        V = f7523e.V(zzoVar);
                    }
                    if (V.u0()) {
                        d6 = w.f(V.v0());
                    } else {
                        String t02 = V.t0();
                        if (V.w0() == 4) {
                            nameNotFoundException = new PackageManager.NameNotFoundException();
                        } else {
                            nameNotFoundException = null;
                        }
                        if (t02 == null) {
                            t02 = "error checking package certificate";
                        }
                        d6 = w.g(V.v0(), V.w0(), t02, nameNotFoundException);
                    }
                } catch (RemoteException e6) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e6);
                    d6 = w.d("module call", e6);
                }
            } catch (DynamiteModule.a e7) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e7);
                d6 = w.d("module init: ".concat(String.valueOf(e7.getMessage())), e7);
            }
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            return d6;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            throw th;
        }
    }

    private static void h() {
        if (f7523e != null) {
            return;
        }
        t1.e.m(f7525g);
        synchronized (f7524f) {
            try {
                if (f7523e == null) {
                    f7523e = t1.w.D0(DynamiteModule.e(f7525g, DynamiteModule.f7614f, "com.google.android.gms.googlecertificates").d("com.google.android.gms.common.GoogleCertificatesImpl"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

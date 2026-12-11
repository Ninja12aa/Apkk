package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class Q6 {
    public static final Object j = new Object();

    /* renamed from: k, reason: collision with root package name */
    public static final Object f7096k = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Context f7097a;

    /* renamed from: b, reason: collision with root package name */
    public final m3.j f7098b;

    /* renamed from: c, reason: collision with root package name */
    public final m3.j f7099c;

    /* renamed from: d, reason: collision with root package name */
    public final m3.j f7100d;

    /* renamed from: e, reason: collision with root package name */
    public final m3.j f7101e;

    /* renamed from: f, reason: collision with root package name */
    public final m3.j f7102f;

    /* renamed from: g, reason: collision with root package name */
    public final Uri f7103g;

    /* renamed from: h, reason: collision with root package name */
    public volatile T5 f7104h;

    /* renamed from: i, reason: collision with root package name */
    public final Uri f7105i;

    public Q6(Context context, m3.j jVar, m3.j jVar2, m3.j jVar3) {
        this.f7097a = context;
        this.f7099c = jVar;
        this.f7098b = jVar3;
        this.f7100d = jVar2;
        Pattern pattern = AbstractC0800c7.f7279a;
        u.o0 o0Var = new u.o0(context);
        o0Var.k("phenotype_storage_info");
        o0Var.l("storage-info.pb");
        this.f7103g = o0Var.m();
        u.o0 o0Var2 = new u.o0(context);
        o0Var2.k("phenotype_storage_info");
        o0Var2.l("device-encrypted-storage-info.pb");
        Set set = AbstractC0800c7.f7282d;
        AbstractC0842h.e(set.contains("directboot-files"), "The only supported locations are %s: %s", set, "directboot-files");
        o0Var2.f12062b = "directboot-files";
        this.f7105i = o0Var2.m();
        this.f7101e = X2.G4.a(new P2(18, this));
        this.f7102f = X2.G4.a(new P2(17, jVar));
    }

    public final void a() {
        if (AbstractC0868j5.i(this.f7097a)) {
            if (TimeUnit.HOURS.toMillis(24L) + c().x() < System.currentTimeMillis()) {
                r3.S s6 = (r3.S) this.f7099c.get();
                s6.getClass();
                ListenableFuture e6 = r3.K.e((ListenableFuture) this.f7102f.get());
                int i5 = r3.G.f11620Z;
                r3.K.g(e6 instanceof r3.G ? (r3.G) e6 : new r3.H(e6), new C0918o6(2, this), s6);
                return;
            }
        }
        r3.N n4 = r3.N.f11627T;
    }

    public final J6 b() {
        T5 c6 = c();
        return new J6(c6.v(), n3.h.q(c6.A()), c6.u(), c6.w(), (c6.B() && c6.C().u() == ((long) Build.VERSION.SDK_INT)) ? c6.C().t() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, n3.h.q(c6.y()), n3.h.q(c6.z()), c6.t(), c6.E(), c6.D(), c6.F());
    }

    public final T5 c() {
        T5 t52;
        T5 t53 = this.f7104h;
        if (t53 != null) {
            return t53;
        }
        synchronized (j) {
            t52 = this.f7104h;
            if (t52 == null) {
                t52 = T5.H();
                if (AbstractC0868j5.i(this.f7097a)) {
                    I0 i02 = (I0) t52.s(7);
                    C0783b0 c0783b0 = C0783b0.f7248a;
                    int i5 = O.f7054a;
                    C0783b0 c0783b02 = C0783b0.f7249b;
                    StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().build());
                    try {
                        InputStream d4 = AbstractC0823f0.d(((Y6) this.f7100d.get()).b(this.f7103g));
                        try {
                            AbstractC0863j0 a3 = ((C0853i0) i02).a(d4, c0783b02);
                            if (d4 != null) {
                                d4.close();
                            }
                            t52 = (T5) a3;
                        } catch (Throwable th) {
                            if (d4 != null) {
                                try {
                                    d4.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (IOException unused) {
                    } finally {
                        StrictMode.setThreadPolicy(threadPolicy);
                    }
                    this.f7104h = t52;
                }
            }
        }
        return t52;
    }
}

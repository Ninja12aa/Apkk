package g5;

import android.os.Build;
import c5.C0535d;

/* renamed from: g5.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0762e {

    /* renamed from: a, reason: collision with root package name */
    public L0.w f12178a;

    /* renamed from: b, reason: collision with root package name */
    public Y6.f f12179b;

    /* renamed from: c, reason: collision with root package name */
    public C0535d f12180c;

    /* renamed from: d, reason: collision with root package name */
    public C0535d f12181d;

    /* renamed from: e, reason: collision with root package name */
    public p2.b f12182e;

    /* renamed from: f, reason: collision with root package name */
    public String f12183f;

    /* renamed from: g, reason: collision with root package name */
    public String f12184g;

    /* renamed from: h, reason: collision with root package name */
    public int f12185h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f12186i;

    /* renamed from: j, reason: collision with root package name */
    public long f12187j;

    /* renamed from: k, reason: collision with root package name */
    public Q4.i f12188k;
    public boolean l;
    public s3.k m;

    public final void a() {
        if (this.l) {
            throw new b5.d("Modifications to DatabaseConfig objects must occur before they are in use");
        }
    }

    public final s3.k b(String str) {
        return new s3.k(this.f12178a, str, (Object) null, 29);
    }

    public final s3.k c() {
        if (this.m == null) {
            synchronized (this) {
                this.m = new s3.k(this.f12188k);
            }
        }
        return this.m;
    }

    public final void d() {
        if (this.f12178a == null) {
            s3.k c3 = c();
            int i9 = this.f12185h;
            c3.getClass();
            this.f12178a = new L0.w(i9, 8);
        }
        c();
        if (this.f12184g == null) {
            c().getClass();
            this.f12184g = U4.e.h("Firebase/5/21.0.0/", B2.v.m(new StringBuilder(), Build.VERSION.SDK_INT, "/Android"));
        }
        if (this.f12179b == null) {
            c().getClass();
            this.f12179b = new Y6.f(8);
        }
        if (this.f12182e == null) {
            s3.k kVar = this.m;
            kVar.getClass();
            this.f12182e = new p2.b(kVar, b("RunLoop"));
        }
        if (this.f12183f == null) {
            this.f12183f = "default";
        }
        com.google.android.gms.common.internal.D.h(this.f12180c, "You must register an authTokenProvider before initializing Context.");
        com.google.android.gms.common.internal.D.h(this.f12181d, "You must register an appCheckTokenProvider before initializing Context.");
    }

    public final synchronized void e(int i9) {
        try {
            a();
            int d4 = B.j.d(i9);
            if (d4 == 0) {
                this.f12185h = 1;
            } else if (d4 == 1) {
                this.f12185h = 2;
            } else if (d4 == 2) {
                this.f12185h = 3;
            } else if (d4 == 3) {
                this.f12185h = 4;
            } else {
                if (d4 != 4) {
                    throw new IllegalArgumentException("Unknown log level: ".concat(i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? i9 != 5 ? "null" : "NONE" : "ERROR" : "WARN" : "INFO" : "DEBUG"));
                }
                this.f12185h = 5;
            }
        } finally {
        }
    }
}

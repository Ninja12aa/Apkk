package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class P0 extends C2355z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f19158b = Logger.getLogger(P0.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f19159c = C2357z2.f19379e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Q0 f19160a;

    private P0() {
        throw null;
    }

    public /* synthetic */ P0(O0 o10) {
    }

    public static int a(int i10) {
        return androidx.camera.camera2.pipe.internal.j.c(i10, 9, 352) >>> 6;
    }

    public static int b(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    @Deprecated
    public static int u(int i10, N1 n10, InterfaceC2263g2 interfaceC2263g2) {
        int iA = a(i10 << 3);
        return ((AbstractC2320s0) n10).b(interfaceC2263g2) + iA + iA;
    }

    public static int v(N1 n10, InterfaceC2263g2 interfaceC2263g2) {
        int iB = ((AbstractC2320s0) n10).b(interfaceC2263g2);
        return a(iB) + iB;
    }

    public static int w(String str) {
        int length;
        try {
            length = E2.c(str);
        } catch (D2 unused) {
            length = str.getBytes(C2312q1.f19299a).length;
        }
        return a(length) + length;
    }

    public abstract void c(byte b10);

    public abstract void d(int i10, boolean z10);

    public abstract void e(int i10, H0 h10);

    public abstract void f(int i10, int i11);

    public abstract void g(int i10);

    public abstract void h(int i10, long j10);

    public abstract void i(long j10);

    public abstract void j(int i10, int i11);

    public abstract void k(int i10);

    public abstract void l(int i10, N1 n10, InterfaceC2263g2 interfaceC2263g2);

    public abstract void m(int i10, N1 n10);

    public abstract void n(int i10, H0 h10);

    public abstract void o(int i10, String str);

    public abstract void p(int i10, int i11);

    public abstract void q(int i10, int i11);

    public abstract void r(int i10);

    public abstract void s(int i10, long j10);

    public abstract void t(long j10);
}

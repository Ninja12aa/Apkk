package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Q0 implements F2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P0 f19162a;

    private Q0(P0 p10) {
        Charset charset = C2312q1.f19299a;
        this.f19162a = p10;
        p10.f19160a = this;
    }

    public static Q0 f(M0 m1) {
        Q0 q10 = m1.f19160a;
        return q10 != null ? q10 : new Q0(m1);
    }

    public final void a(int i10, int i11) {
        this.f19162a.q(i10, (i11 >> 31) ^ (i11 + i11));
    }

    public final void b(int i10, long j10) {
        this.f19162a.s(i10, (j10 >> 63) ^ (j10 + j10));
    }

    public final void c(int i10, List list) {
        boolean z10 = list instanceof InterfaceC2351y1;
        int i11 = 0;
        P0 p10 = this.f19162a;
        if (!z10) {
            while (i11 < list.size()) {
                p10.o(i10, (String) list.get(i11));
                i11++;
            }
            return;
        }
        InterfaceC2351y1 interfaceC2351y1 = (InterfaceC2351y1) list;
        while (i11 < list.size()) {
            Object objZza = interfaceC2351y1.zza();
            if (objZza instanceof String) {
                p10.o(i10, (String) objZza);
            } else {
                p10.e(i10, (H0) objZza);
            }
            i11++;
        }
    }

    public final void d(int i10, int i11) {
        this.f19162a.q(i10, i11);
    }

    public final void e(int i10, long j10) {
        this.f19162a.s(i10, j10);
    }

    public final void g(int i10, boolean z10) {
        this.f19162a.d(i10, z10);
    }

    public final void h(int i10, H0 h10) {
        this.f19162a.e(i10, h10);
    }

    public final void i(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f19162a.e(i10, (H0) list.get(i11));
        }
    }

    public final void j(int i10, double d10) {
        this.f19162a.h(i10, Double.doubleToRawLongBits(d10));
    }

    public final void k(int i10, int i11) {
        this.f19162a.j(i10, i11);
    }

    public final void l(int i10, int i11) {
        this.f19162a.f(i10, i11);
    }

    public final void m(int i10, long j10) {
        this.f19162a.h(i10, j10);
    }

    public final void n(int i10, float f10) {
        this.f19162a.f(i10, Float.floatToRawIntBits(f10));
    }

    public final void o(int i10, Object obj, InterfaceC2263g2 interfaceC2263g2) {
        P0 p10 = this.f19162a;
        p10.p(i10, 3);
        interfaceC2263g2.d((N1) obj, p10.f19160a);
        p10.p(i10, 4);
    }

    public final void p(int i10, int i11) {
        this.f19162a.j(i10, i11);
    }

    public final void q(int i10, long j10) {
        this.f19162a.s(i10, j10);
    }

    public final void r(int i10, Object obj, InterfaceC2263g2 interfaceC2263g2) {
        this.f19162a.l(i10, (N1) obj, interfaceC2263g2);
    }

    public final void s(int i10, Object obj) {
        boolean z10 = obj instanceof H0;
        P0 p10 = this.f19162a;
        if (z10) {
            p10.n(i10, (H0) obj);
        } else {
            p10.m(i10, (N1) obj);
        }
    }

    public final void t(int i10, int i11) {
        this.f19162a.f(i10, i11);
    }

    public final void u(int i10, long j10) {
        this.f19162a.h(i10, j10);
    }
}

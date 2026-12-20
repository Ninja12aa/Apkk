package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class E8 extends J1 implements InterfaceC1823q2 {
    private E8() {
        throw null;
    }

    public /* synthetic */ E8(byte[] bArr) {
        super(F8.zzl);
    }

    public final long A() {
        return ((F8) this.f17495b).G();
    }

    public final void B(long j10) {
        m();
        ((F8) this.f17495b).Y(j10);
    }

    public final boolean C() {
        return ((F8) this.f17495b).L();
    }

    public final void D(long j10) {
        m();
        ((F8) this.f17495b).Z(j10);
    }

    public final boolean E() {
        return ((F8) this.f17495b).N();
    }

    public final List s() {
        return Collections.unmodifiableList(((F8) this.f17495b).B());
    }

    public final int t() {
        return ((F8) this.f17495b).C();
    }

    public final J8 u(int i10) {
        return ((F8) this.f17495b).D(i10);
    }

    public final void v(J8 j10) {
        m();
        ((F8) this.f17495b).R(j10);
    }

    public final void w(I8 i10) {
        m();
        ((F8) this.f17495b).R((J8) i10.p());
    }

    public final void x(int i10) {
        m();
        ((F8) this.f17495b).U(i10);
    }

    public final String y() {
        return ((F8) this.f17495b).E();
    }

    public final void z(String str) {
        m();
        ((F8) this.f17495b).V(str);
    }
}

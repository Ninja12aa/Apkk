package p107gc;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: renamed from: gc.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2778n extends AbstractC2730f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f28352b;

    public C2778n(byte[] bArr) {
        this.f28352b = bArr;
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        byte[] bArr = this.f28352b;
        if (bArr != null) {
            w10.d(48, bArr);
        } else {
            super.q().f(w10);
        }
    }

    @Override // p107gc.o5
    public final int h() {
        byte[] bArr = this.f28352b;
        return bArr != null ? C2849z.a(bArr.length) + 1 + this.f28352b.length : super.q().h();
    }

    @Override // p107gc.AbstractC2730f, p107gc.o5
    public final o5 p() {
        if (this.f28352b != null) {
            x();
        }
        return super.p();
    }

    @Override // p107gc.AbstractC2730f, p107gc.o5
    public final o5 q() {
        if (this.f28352b != null) {
            x();
        }
        return super.q();
    }

    @Override // p107gc.AbstractC2730f
    public final synchronized int size() {
        try {
            if (this.f28352b != null) {
                x();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f28229a.size();
    }

    @Override // p107gc.AbstractC2730f
    public final synchronized InterfaceC2823u3 t(int i10) {
        try {
            if (this.f28352b != null) {
                x();
            }
        } catch (Throwable th) {
            throw th;
        }
        return super.t(i10);
    }

    @Override // p107gc.AbstractC2730f
    public final synchronized Enumeration v() {
        byte[] bArr = this.f28352b;
        if (bArr == null) {
            return this.f28229a.elements();
        }
        return new C2754j(bArr);
    }

    public final void x() {
        C2754j c2754j = new C2754j(this.f28352b);
        while (c2754j.hasMoreElements()) {
            this.f28229a.addElement(c2754j.nextElement());
        }
        this.f28352b = null;
    }
}

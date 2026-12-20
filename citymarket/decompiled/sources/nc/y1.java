package nc;

import java.util.Enumeration;
import java.util.Iterator;

/* loaded from: classes3.dex */
class y1 extends t {

    /* renamed from: b, reason: collision with root package name */
    private byte[] f32049b;

    y1(byte[] bArr) {
        this.f32049b = bArr;
    }

    private void I() {
        if (this.f32049b != null) {
            e eVar = new e();
            x1 x1Var = new x1(this.f32049b);
            while (x1Var.hasMoreElements()) {
                eVar.a((s) x1Var.nextElement());
            }
            this.f32022a = eVar.g();
            this.f32049b = null;
        }
    }

    @Override // nc.t, nc.s
    synchronized s A() {
        I();
        return super.A();
    }

    @Override // nc.t, nc.s
    synchronized s B() {
        I();
        return super.B();
    }

    @Override // nc.t
    public synchronized d D(int i10) {
        I();
        return super.D(i10);
    }

    @Override // nc.t
    public synchronized Enumeration E() {
        byte[] bArr = this.f32049b;
        if (bArr != null) {
            return new x1(bArr);
        }
        return super.E();
    }

    @Override // nc.t
    d[] H() {
        I();
        return super.H();
    }

    @Override // nc.t, nc.s, nc.m
    public synchronized int hashCode() {
        I();
        return super.hashCode();
    }

    @Override // nc.t, java.lang.Iterable
    public synchronized Iterator iterator() {
        I();
        return super.iterator();
    }

    @Override // nc.t
    public synchronized int size() {
        I();
        return super.size();
    }

    @Override // nc.s
    synchronized void v(q qVar, boolean z10) {
        try {
            byte[] bArr = this.f32049b;
            if (bArr != null) {
                qVar.n(z10, 48, bArr);
            } else {
                super.B().v(qVar, z10);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // nc.s
    synchronized int w() {
        byte[] bArr = this.f32049b;
        if (bArr != null) {
            return b2.a(bArr.length) + 1 + this.f32049b.length;
        }
        return super.B().w();
    }
}

package nc;

import java.io.IOException;

/* loaded from: classes3.dex */
public abstract class y extends s implements v1 {

    /* renamed from: a, reason: collision with root package name */
    final int f32046a;

    /* renamed from: b, reason: collision with root package name */
    final boolean f32047b;

    /* renamed from: c, reason: collision with root package name */
    final d f32048c;

    public y(boolean z10, int i10, d dVar) {
        if (dVar == null) {
            throw new NullPointerException("'obj' cannot be null");
        }
        this.f32046a = i10;
        this.f32047b = z10;
        this.f32048c = dVar;
    }

    public static y C(Object obj) {
        if (obj == null || (obj instanceof y)) {
            return (y) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
        }
        try {
            return C(s.y((byte[]) obj));
        } catch (IOException e10) {
            throw new IllegalArgumentException("failed to construct tagged object from byte[]: " + e10.getMessage());
        }
    }

    @Override // nc.s
    s A() {
        return new f1(this.f32047b, this.f32046a, this.f32048c);
    }

    @Override // nc.s
    s B() {
        return new t1(this.f32047b, this.f32046a, this.f32048c);
    }

    public s D() {
        return this.f32048c.m();
    }

    public int E() {
        return this.f32046a;
    }

    public boolean H() {
        return this.f32047b;
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        return (this.f32046a ^ (this.f32047b ? 15 : 240)) ^ this.f32048c.m().hashCode();
    }

    @Override // nc.v1
    public s o() {
        return m();
    }

    public String toString() {
        return "[" + this.f32046a + "]" + this.f32048c;
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (!(sVar instanceof y)) {
            return false;
        }
        y yVar = (y) sVar;
        if (this.f32046a != yVar.f32046a || this.f32047b != yVar.f32047b) {
            return false;
        }
        s m10 = this.f32048c.m();
        s m11 = yVar.f32048c.m();
        return m10 == m11 || m10.u(m11);
    }
}

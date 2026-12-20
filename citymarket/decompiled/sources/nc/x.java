package nc;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    private final InputStream f32040a;

    /* renamed from: b, reason: collision with root package name */
    private final int f32041b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[][] f32042c;

    public x(InputStream inputStream) {
        this(inputStream, b2.c(inputStream));
    }

    private void e(boolean z10) {
        InputStream inputStream = this.f32040a;
        if (inputStream instanceof w1) {
            ((w1) inputStream).d(z10);
        }
    }

    d a(int i10) {
        if (i10 == 4) {
            return new e0(this);
        }
        if (i10 == 8) {
            return new p0(this);
        }
        if (i10 == 16) {
            return new g0(this);
        }
        if (i10 == 17) {
            return new i0(this);
        }
        throw new g("unknown BER object encountered: 0x" + Integer.toHexString(i10));
    }

    public d b() {
        int read = this.f32040a.read();
        if (read == -1) {
            return null;
        }
        e(false);
        int i10 = j.i(this.f32040a, read);
        boolean z10 = (read & 32) != 0;
        int g10 = j.g(this.f32040a, this.f32041b, i10 == 4 || i10 == 16 || i10 == 17 || i10 == 8);
        if (g10 < 0) {
            if (!z10) {
                throw new IOException("indefinite-length primitive encoding encountered");
            }
            x xVar = new x(new w1(this.f32040a, this.f32041b), this.f32041b);
            return (read & 64) != 0 ? new b0(i10, xVar) : (read & 128) != 0 ? new k0(true, i10, xVar) : xVar.a(i10);
        }
        u1 u1Var = new u1(this.f32040a, g10, this.f32041b);
        if ((read & 64) != 0) {
            return new k1(z10, i10, u1Var.e());
        }
        if ((read & 128) != 0) {
            return new k0(z10, i10, new x(u1Var));
        }
        if (!z10) {
            if (i10 == 4) {
                return new x0(u1Var);
            }
            try {
                return j.b(i10, u1Var, this.f32042c);
            } catch (IllegalArgumentException e10) {
                throw new g("corrupted stream detected", e10);
            }
        }
        if (i10 == 4) {
            return new e0(new x(u1Var));
        }
        if (i10 == 8) {
            return new p0(new x(u1Var));
        }
        if (i10 == 16) {
            return new q1(new x(u1Var));
        }
        if (i10 == 17) {
            return new s1(new x(u1Var));
        }
        throw new IOException("unknown tag " + i10 + " encountered");
    }

    s c(boolean z10, int i10) {
        if (!z10) {
            return new t1(false, i10, new w0(((u1) this.f32040a).e()));
        }
        e d10 = d();
        return this.f32040a instanceof w1 ? d10.f() == 1 ? new j0(true, i10, d10.d(0)) : new j0(false, i10, c0.a(d10)) : d10.f() == 1 ? new t1(true, i10, d10.d(0)) : new t1(false, i10, n1.a(d10));
    }

    e d() {
        d b10 = b();
        if (b10 == null) {
            return new e(0);
        }
        e eVar = new e();
        do {
            eVar.a(b10 instanceof v1 ? ((v1) b10).o() : b10.m());
            b10 = b();
        } while (b10 != null);
        return eVar;
    }

    public x(InputStream inputStream, int i10) {
        this.f32040a = inputStream;
        this.f32041b = i10;
        this.f32042c = new byte[11][];
    }
}

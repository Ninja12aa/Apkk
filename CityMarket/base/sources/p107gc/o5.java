package p107gc;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o5 extends B4 {
    public static o5 e(byte[] bArr) throws IOException {
        C2729e4 c2729e4 = new C2729e4(bArr);
        try {
            o5 o5VarL = c2729e4.l();
            if (c2729e4.available() == 0) {
                return o5VarL;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException unused) {
            throw new IOException("cannot recognise object in stream");
        }
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        return this;
    }

    @Override // p107gc.B4
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC2823u3) && g(((InterfaceC2823u3) obj).c());
    }

    public abstract void f(W4 w10);

    public abstract boolean g(o5 o5Var);

    public abstract int h();

    @Override // p107gc.B4
    public abstract int hashCode();

    public abstract boolean i();

    public o5 p() {
        return this;
    }

    public o5 q() {
        return this;
    }
}

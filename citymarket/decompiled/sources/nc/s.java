package nc;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public abstract class s extends m {
    s() {
    }

    public static s y(byte[] bArr) {
        j jVar = new j(bArr);
        try {
            s h10 = jVar.h();
            if (jVar.available() == 0) {
                return h10;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException unused) {
            throw new IOException("cannot recognise object in stream");
        }
    }

    s A() {
        return this;
    }

    s B() {
        return this;
    }

    @Override // nc.m
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && u(((d) obj).m());
    }

    @Override // nc.m
    public abstract int hashCode();

    @Override // nc.m, nc.d
    public final s m() {
        return this;
    }

    @Override // nc.m
    public void q(OutputStream outputStream) {
        q.a(outputStream).t(this);
    }

    @Override // nc.m
    public void s(OutputStream outputStream, String str) {
        q.b(outputStream, str).t(this);
    }

    abstract boolean u(s sVar);

    abstract void v(q qVar, boolean z10);

    abstract int w();

    public final boolean x(s sVar) {
        return this == sVar || u(sVar);
    }

    abstract boolean z();
}

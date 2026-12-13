package a1;

import java.io.EOFException;
import v0.C1372o;
import v0.InterfaceC1365h;
import y0.C1521p;

/* loaded from: classes.dex */
public final class p implements I {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f8382a = new byte[4096];

    @Override // a1.I
    public final int a(InterfaceC1365h interfaceC1365h, int i9, boolean z8) {
        byte[] bArr = this.f8382a;
        int read = interfaceC1365h.read(bArr, 0, Math.min(bArr.length, i9));
        if (read != -1) {
            return read;
        }
        if (z8) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // a1.I
    public final void d(C1521p c1521p, int i9, int i10) {
        c1521p.K(i9);
    }

    @Override // a1.I
    public final void c(C1372o c1372o) {
    }

    @Override // a1.I
    public final void b(long j9, int i9, int i10, int i11, H h9) {
    }
}

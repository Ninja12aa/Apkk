package x1;

import B2.v;
import a1.H;
import a1.I;
import java.io.EOFException;
import v0.AbstractC1341D;
import v0.C1371n;
import v0.C1372o;
import v0.InterfaceC1365h;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class m implements I {

    /* renamed from: a, reason: collision with root package name */
    public final I f17466a;

    /* renamed from: b, reason: collision with root package name */
    public final j f17467b;

    /* renamed from: g, reason: collision with root package name */
    public l f17472g;

    /* renamed from: h, reason: collision with root package name */
    public C1372o f17473h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f17474i;

    /* renamed from: d, reason: collision with root package name */
    public int f17469d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f17470e = 0;

    /* renamed from: f, reason: collision with root package name */
    public byte[] f17471f = AbstractC1527v.f17732b;

    /* renamed from: c, reason: collision with root package name */
    public final C1521p f17468c = new C1521p();

    public m(I i9, j jVar) {
        this.f17466a = i9;
        this.f17467b = jVar;
    }

    @Override // a1.I
    public final int a(InterfaceC1365h interfaceC1365h, int i9, boolean z8) {
        if (this.f17472g == null) {
            return this.f17466a.a(interfaceC1365h, i9, z8);
        }
        e(i9);
        int read = interfaceC1365h.read(this.f17471f, this.f17470e, i9);
        if (read != -1) {
            this.f17470e += read;
            return read;
        }
        if (z8) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // a1.I
    public final void b(long j9, int i9, int i10, int i11, H h9) {
        if (this.f17472g == null) {
            this.f17466a.b(j9, i9, i10, i11, h9);
            return;
        }
        AbstractC1506a.b("DRM on subtitles is not supported", h9 == null);
        int i12 = (this.f17470e - i11) - i10;
        try {
            this.f17472g.C(this.f17471f, i12, i10, k.f17463c, new D0.e(this, j9, i9));
        } catch (RuntimeException e9) {
            if (!this.f17474i) {
                throw e9;
            }
            AbstractC1506a.B("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", e9);
        }
        int i13 = i12 + i10;
        this.f17469d = i13;
        if (i13 == this.f17470e) {
            this.f17469d = 0;
            this.f17470e = 0;
        }
    }

    @Override // a1.I
    public final void c(C1372o c1372o) {
        c1372o.f16970n.getClass();
        String str = c1372o.f16970n;
        AbstractC1506a.c(AbstractC1341D.h(str) == 3);
        boolean equals = c1372o.equals(this.f17473h);
        j jVar = this.f17467b;
        if (!equals) {
            this.f17473h = c1372o;
            this.f17472g = jVar.e(c1372o) ? jVar.h(c1372o) : null;
        }
        l lVar = this.f17472g;
        I i9 = this.f17466a;
        if (lVar == null) {
            i9.c(c1372o);
            return;
        }
        C1371n a2 = c1372o.a();
        a2.m = AbstractC1341D.n("application/x-media3-cues");
        a2.f16929j = str;
        a2.f16935r = Long.MAX_VALUE;
        a2.f16916K = jVar.c(c1372o);
        v.p(a2, i9);
    }

    @Override // a1.I
    public final void d(C1521p c1521p, int i9, int i10) {
        if (this.f17472g == null) {
            this.f17466a.d(c1521p, i9, i10);
            return;
        }
        e(i9);
        c1521p.i(this.f17471f, this.f17470e, i9);
        this.f17470e += i9;
    }

    public final void e(int i9) {
        int length = this.f17471f.length;
        int i10 = this.f17470e;
        if (length - i10 >= i9) {
            return;
        }
        int i11 = i10 - this.f17469d;
        int max = Math.max(i11 * 2, i9 + i11);
        byte[] bArr = this.f17471f;
        byte[] bArr2 = max <= bArr.length ? bArr : new byte[max];
        System.arraycopy(bArr, this.f17469d, bArr2, 0, i11);
        this.f17469d = 0;
        this.f17470e = i11;
        this.f17471f = bArr2;
    }
}

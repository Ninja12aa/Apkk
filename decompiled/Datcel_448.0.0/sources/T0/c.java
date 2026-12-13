package T0;

import a1.H;
import a1.I;
import a1.p;
import v0.C1372o;
import v0.InterfaceC1365h;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class c implements I {

    /* renamed from: a, reason: collision with root package name */
    public final int f6360a;

    /* renamed from: b, reason: collision with root package name */
    public final C1372o f6361b;

    /* renamed from: c, reason: collision with root package name */
    public final p f6362c = new p();

    /* renamed from: d, reason: collision with root package name */
    public C1372o f6363d;

    /* renamed from: e, reason: collision with root package name */
    public I f6364e;

    /* renamed from: f, reason: collision with root package name */
    public long f6365f;

    public c(int i9, int i10, C1372o c1372o) {
        this.f6360a = i10;
        this.f6361b = c1372o;
    }

    @Override // a1.I
    public final int a(InterfaceC1365h interfaceC1365h, int i9, boolean z8) {
        I i10 = this.f6364e;
        String str = AbstractC1527v.f17731a;
        return i10.a(interfaceC1365h, i9, z8);
    }

    @Override // a1.I
    public final void b(long j9, int i9, int i10, int i11, H h9) {
        long j10 = this.f6365f;
        if (j10 != -9223372036854775807L && j9 >= j10) {
            this.f6364e = this.f6362c;
        }
        I i12 = this.f6364e;
        String str = AbstractC1527v.f17731a;
        i12.b(j9, i9, i10, i11, h9);
    }

    @Override // a1.I
    public final void c(C1372o c1372o) {
        C1372o c1372o2 = this.f6361b;
        if (c1372o2 != null) {
            c1372o = c1372o.d(c1372o2);
        }
        this.f6363d = c1372o;
        I i9 = this.f6364e;
        String str = AbstractC1527v.f17731a;
        i9.c(c1372o);
    }

    @Override // a1.I
    public final void d(C1521p c1521p, int i9, int i10) {
        I i11 = this.f6364e;
        String str = AbstractC1527v.f17731a;
        i11.d(c1521p, i9, 0);
    }
}

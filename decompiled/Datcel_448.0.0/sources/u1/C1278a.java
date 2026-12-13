package u1;

import a1.AbstractC0350b;
import y0.C1521p;

/* renamed from: u1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1278a {

    /* renamed from: a, reason: collision with root package name */
    public final int f16328a;

    /* renamed from: b, reason: collision with root package name */
    public int f16329b;

    /* renamed from: c, reason: collision with root package name */
    public int f16330c;

    /* renamed from: d, reason: collision with root package name */
    public long f16331d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f16332e;

    /* renamed from: f, reason: collision with root package name */
    public final C1521p f16333f;

    /* renamed from: g, reason: collision with root package name */
    public final C1521p f16334g;

    /* renamed from: h, reason: collision with root package name */
    public int f16335h;

    /* renamed from: i, reason: collision with root package name */
    public int f16336i;

    public C1278a(C1521p c1521p, C1521p c1521p2, boolean z8) {
        this.f16334g = c1521p;
        this.f16333f = c1521p2;
        this.f16332e = z8;
        c1521p2.J(12);
        this.f16328a = c1521p2.B();
        c1521p.J(12);
        this.f16336i = c1521p.B();
        AbstractC0350b.e("first_chunk must be 1", c1521p.k() == 1);
        this.f16329b = -1;
    }

    public final boolean a() {
        int i9 = this.f16329b + 1;
        this.f16329b = i9;
        if (i9 == this.f16328a) {
            return false;
        }
        boolean z8 = this.f16332e;
        C1521p c1521p = this.f16333f;
        this.f16331d = z8 ? c1521p.C() : c1521p.z();
        if (this.f16329b == this.f16335h) {
            C1521p c1521p2 = this.f16334g;
            this.f16330c = c1521p2.B();
            c1521p2.K(4);
            int i10 = this.f16336i - 1;
            this.f16336i = i10;
            this.f16335h = i10 > 0 ? c1521p2.B() - 1 : -1;
        }
        return true;
    }
}

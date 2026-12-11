package p;

import java.util.Iterator;

/* renamed from: p.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1670b extends e implements Iterator {

    /* renamed from: S, reason: collision with root package name */
    public C1671c f11457S;

    /* renamed from: T, reason: collision with root package name */
    public C1671c f11458T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ int f11459U;

    public C1670b(C1671c c1671c, C1671c c1671c2, int i5) {
        this.f11459U = i5;
        this.f11457S = c1671c2;
        this.f11458T = c1671c;
    }

    @Override // p.e
    public final void a(C1671c c1671c) {
        C1671c c1671c2;
        C1671c c1671c3 = null;
        if (this.f11457S == c1671c && c1671c == this.f11458T) {
            this.f11458T = null;
            this.f11457S = null;
        }
        C1671c c1671c4 = this.f11457S;
        if (c1671c4 == c1671c) {
            switch (this.f11459U) {
                case 0:
                    c1671c2 = c1671c4.f11463V;
                    break;
                default:
                    c1671c2 = c1671c4.f11462U;
                    break;
            }
            this.f11457S = c1671c2;
        }
        C1671c c1671c5 = this.f11458T;
        if (c1671c5 == c1671c) {
            C1671c c1671c6 = this.f11457S;
            if (c1671c5 != c1671c6 && c1671c6 != null) {
                c1671c3 = b(c1671c5);
            }
            this.f11458T = c1671c3;
        }
    }

    public final C1671c b(C1671c c1671c) {
        switch (this.f11459U) {
            case 0:
                return c1671c.f11462U;
            default:
                return c1671c.f11463V;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11458T != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C1671c c1671c = this.f11458T;
        C1671c c1671c2 = this.f11457S;
        this.f11458T = (c1671c == c1671c2 || c1671c2 == null) ? null : b(c1671c);
        return c1671c;
    }
}

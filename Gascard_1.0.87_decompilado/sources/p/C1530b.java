package p;

import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: p.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1530b extends AbstractC1533e implements Iterator {

    /* renamed from: H, reason: collision with root package name */
    public C1531c f12324H;

    /* renamed from: L, reason: collision with root package name */
    public C1531c f12325L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ int f12326M;

    public C1530b(C1531c c1531c, C1531c c1531c2, int i6) {
        this.f12326M = i6;
        this.f12324H = c1531c2;
        this.f12325L = c1531c;
    }

    @Override // p.AbstractC1533e
    public final void a(C1531c c1531c) {
        C1531c c1531c2;
        C1531c c1531c3 = null;
        if (this.f12324H == c1531c && c1531c == this.f12325L) {
            this.f12325L = null;
            this.f12324H = null;
        }
        C1531c c1531c4 = this.f12324H;
        if (c1531c4 == c1531c) {
            switch (this.f12326M) {
                case 0:
                    c1531c2 = c1531c4.f12330Q;
                    break;
                default:
                    c1531c2 = c1531c4.f12329M;
                    break;
            }
            this.f12324H = c1531c2;
        }
        C1531c c1531c5 = this.f12325L;
        if (c1531c5 == c1531c) {
            C1531c c1531c6 = this.f12324H;
            if (c1531c5 != c1531c6 && c1531c6 != null) {
                c1531c3 = b(c1531c5);
            }
            this.f12325L = c1531c3;
        }
    }

    public final C1531c b(C1531c c1531c) {
        switch (this.f12326M) {
            case 0:
                return c1531c.f12329M;
            default:
                return c1531c.f12330Q;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f12325L != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C1531c c1531c;
        C1531c c1531c2 = this.f12325L;
        C1531c c1531c3 = this.f12324H;
        if (c1531c2 != c1531c3 && c1531c3 != null) {
            c1531c = b(c1531c2);
        } else {
            c1531c = null;
        }
        this.f12325L = c1531c;
        return c1531c2;
    }
}

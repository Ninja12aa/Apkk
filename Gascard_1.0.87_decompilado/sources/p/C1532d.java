package p;

import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: p.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1532d extends AbstractC1533e implements Iterator {

    /* renamed from: H, reason: collision with root package name */
    public C1531c f12331H;

    /* renamed from: L, reason: collision with root package name */
    public boolean f12332L = true;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ C1534f f12333M;

    public C1532d(C1534f c1534f) {
        this.f12333M = c1534f;
    }

    @Override // p.AbstractC1533e
    public final void a(C1531c c1531c) {
        boolean z3;
        C1531c c1531c2 = this.f12331H;
        if (c1531c == c1531c2) {
            C1531c c1531c3 = c1531c2.f12330Q;
            this.f12331H = c1531c3;
            if (c1531c3 == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.f12332L = z3;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f12332L) {
            if (this.f12333M.f12334H == null) {
                return false;
            }
            return true;
        }
        C1531c c1531c = this.f12331H;
        if (c1531c == null || c1531c.f12329M == null) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C1531c c1531c;
        if (this.f12332L) {
            this.f12332L = false;
            this.f12331H = this.f12333M.f12334H;
        } else {
            C1531c c1531c2 = this.f12331H;
            if (c1531c2 != null) {
                c1531c = c1531c2.f12329M;
            } else {
                c1531c = null;
            }
            this.f12331H = c1531c;
        }
        return this.f12331H;
    }
}

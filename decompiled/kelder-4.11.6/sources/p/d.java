package p;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class d extends e implements Iterator {

    /* renamed from: S, reason: collision with root package name */
    public C1671c f11464S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f11465T = true;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ f f11466U;

    public d(f fVar) {
        this.f11466U = fVar;
    }

    @Override // p.e
    public final void a(C1671c c1671c) {
        C1671c c1671c2 = this.f11464S;
        if (c1671c == c1671c2) {
            C1671c c1671c3 = c1671c2.f11463V;
            this.f11464S = c1671c3;
            this.f11465T = c1671c3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f11465T) {
            return this.f11466U.f11467S != null;
        }
        C1671c c1671c = this.f11464S;
        return (c1671c == null || c1671c.f11462U == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f11465T) {
            this.f11465T = false;
            this.f11464S = this.f11466U.f11467S;
        } else {
            C1671c c1671c = this.f11464S;
            this.f11464S = c1671c != null ? c1671c.f11462U : null;
        }
        return this.f11464S;
    }
}

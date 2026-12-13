package s;

import java.util.Iterator;

/* renamed from: s.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1221b extends AbstractC1224e implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public C1222c f15829a;

    /* renamed from: b, reason: collision with root package name */
    public C1222c f15830b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15831c;

    public C1221b(C1222c c1222c, C1222c c1222c2, int i9) {
        this.f15831c = i9;
        this.f15829a = c1222c2;
        this.f15830b = c1222c;
    }

    @Override // s.AbstractC1224e
    public final void a(C1222c c1222c) {
        C1222c c1222c2;
        C1222c c1222c3 = null;
        if (this.f15829a == c1222c && c1222c == this.f15830b) {
            this.f15830b = null;
            this.f15829a = null;
        }
        C1222c c1222c4 = this.f15829a;
        if (c1222c4 == c1222c) {
            switch (this.f15831c) {
                case 0:
                    c1222c2 = c1222c4.f15835d;
                    break;
                default:
                    c1222c2 = c1222c4.f15834c;
                    break;
            }
            this.f15829a = c1222c2;
        }
        C1222c c1222c5 = this.f15830b;
        if (c1222c5 == c1222c) {
            C1222c c1222c6 = this.f15829a;
            if (c1222c5 != c1222c6 && c1222c6 != null) {
                c1222c3 = b(c1222c5);
            }
            this.f15830b = c1222c3;
        }
    }

    public final C1222c b(C1222c c1222c) {
        switch (this.f15831c) {
            case 0:
                return c1222c.f15834c;
            default:
                return c1222c.f15835d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15830b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C1222c c1222c = this.f15830b;
        C1222c c1222c2 = this.f15829a;
        this.f15830b = (c1222c == c1222c2 || c1222c2 == null) ? null : b(c1222c);
        return c1222c;
    }
}

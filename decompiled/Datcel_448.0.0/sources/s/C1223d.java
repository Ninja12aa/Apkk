package s;

import java.util.Iterator;

/* renamed from: s.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1223d extends AbstractC1224e implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public C1222c f15836a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f15837b = true;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1225f f15838c;

    public C1223d(C1225f c1225f) {
        this.f15838c = c1225f;
    }

    @Override // s.AbstractC1224e
    public final void a(C1222c c1222c) {
        C1222c c1222c2 = this.f15836a;
        if (c1222c == c1222c2) {
            C1222c c1222c3 = c1222c2.f15835d;
            this.f15836a = c1222c3;
            this.f15837b = c1222c3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f15837b) {
            return this.f15838c.f15839a != null;
        }
        C1222c c1222c = this.f15836a;
        return (c1222c == null || c1222c.f15834c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f15837b) {
            this.f15837b = false;
            this.f15836a = this.f15838c.f15839a;
        } else {
            C1222c c1222c = this.f15836a;
            this.f15836a = c1222c != null ? c1222c.f15834c : null;
        }
        return this.f15836a;
    }
}

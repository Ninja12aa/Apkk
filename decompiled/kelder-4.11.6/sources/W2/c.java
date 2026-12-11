package W2;

import X2.AbstractC0292n3;

/* loaded from: classes.dex */
public final class c extends d {

    /* renamed from: U, reason: collision with root package name */
    public final transient int f3574U;

    /* renamed from: V, reason: collision with root package name */
    public final transient int f3575V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ d f3576W;

    public c(d dVar, int i5, int i6) {
        this.f3576W = dVar;
        this.f3574U = i5;
        this.f3575V = i6;
    }

    @Override // W2.a
    public final int b() {
        return this.f3576W.c() + this.f3574U + this.f3575V;
    }

    @Override // W2.a
    public final int c() {
        return this.f3576W.c() + this.f3574U;
    }

    @Override // W2.a
    public final Object[] f() {
        return this.f3576W.f();
    }

    @Override // java.util.List
    public final Object get(int i5) {
        AbstractC0292n3.a(i5, this.f3575V);
        return this.f3576W.get(i5 + this.f3574U);
    }

    @Override // W2.d, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public final d subList(int i5, int i6) {
        AbstractC0292n3.c(i5, i6, this.f3575V);
        int i7 = this.f3574U;
        return this.f3576W.subList(i5 + i7, i6 + i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3575V;
    }
}

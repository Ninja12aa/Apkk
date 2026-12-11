package T2;

import X2.Y2;
import java.util.Objects;

/* loaded from: classes.dex */
public final class d extends e {

    /* renamed from: U, reason: collision with root package name */
    public final transient int f3083U;

    /* renamed from: V, reason: collision with root package name */
    public final transient int f3084V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ e f3085W;

    public d(e eVar, int i5, int i6) {
        Objects.requireNonNull(eVar);
        this.f3085W = eVar;
        this.f3083U = i5;
        this.f3084V = i6;
    }

    @Override // T2.a
    public final Object[] a() {
        return this.f3085W.a();
    }

    @Override // T2.a
    public final int b() {
        return this.f3085W.b() + this.f3083U;
    }

    @Override // T2.a
    public final int c() {
        return this.f3085W.b() + this.f3083U + this.f3084V;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        Y2.a(i5, this.f3084V);
        return this.f3085W.get(i5 + this.f3083U);
    }

    @Override // T2.e, java.util.List
    /* renamed from: j */
    public final e subList(int i5, int i6) {
        Y2.b(i5, i6, this.f3084V);
        int i7 = this.f3083U;
        return this.f3085W.subList(i5 + i7, i6 + i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3084V;
    }
}

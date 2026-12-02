package K2;

import O2.S0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d extends e {

    /* renamed from: M, reason: collision with root package name */
    public final transient int f1656M;

    /* renamed from: Q, reason: collision with root package name */
    public final transient int f1657Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ e f1658X;

    public d(e eVar, int i6, int i7) {
        this.f1658X = eVar;
        this.f1656M = i6;
        this.f1657Q = i7;
    }

    @Override // K2.a
    public final Object[] d() {
        return this.f1658X.d();
    }

    @Override // K2.a
    public final int e() {
        return this.f1658X.e() + this.f1656M;
    }

    @Override // K2.a
    public final int f() {
        return this.f1658X.e() + this.f1656M + this.f1657Q;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        S0.a(i6, this.f1657Q);
        return this.f1658X.get(i6 + this.f1656M);
    }

    @Override // K2.e, java.util.List
    /* renamed from: i */
    public final e subList(int i6, int i7) {
        S0.b(i6, i7, this.f1657Q);
        int i8 = this.f1656M;
        return this.f1658X.subList(i6 + i8, i7 + i8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1657Q;
    }
}

package androidx.lifecycle;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class C implements E {

    /* renamed from: a, reason: collision with root package name */
    public final B f5989a;

    /* renamed from: b, reason: collision with root package name */
    public final m5.e f5990b;

    /* renamed from: c, reason: collision with root package name */
    public int f5991c = -1;

    public C(B b6, m5.e eVar) {
        this.f5989a = b6;
        this.f5990b = eVar;
    }

    @Override // androidx.lifecycle.E
    public final void a(Object obj) {
        int i6 = this.f5991c;
        int i7 = this.f5989a.f5986g;
        if (i6 != i7) {
            this.f5991c = i7;
            this.f5990b.a(obj);
        }
    }
}

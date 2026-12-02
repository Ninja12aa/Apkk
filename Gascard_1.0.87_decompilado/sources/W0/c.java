package W0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final T0.b f4794a;

    /* renamed from: b, reason: collision with root package name */
    public final b f4795b;

    /* renamed from: c, reason: collision with root package name */
    public final b f4796c;

    public c(T0.b bVar, b bVar2, b bVar3) {
        int i6 = bVar.f4205b;
        this.f4794a = bVar;
        this.f4795b = bVar2;
        this.f4796c = bVar3;
        int i7 = bVar.f4206c;
        int i8 = bVar.f4204a;
        if (i7 - i8 == 0 && bVar.f4207d - i6 == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if (i8 != 0 && i6 != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!c.class.equals(cls)) {
            return false;
        }
        G5.i.d("null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature", obj);
        c cVar = (c) obj;
        if (G5.i.a(this.f4794a, cVar.f4794a) && G5.i.a(this.f4795b, cVar.f4795b) && G5.i.a(this.f4796c, cVar.f4796c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4796c.hashCode() + ((this.f4795b.hashCode() + (this.f4794a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return c.class.getSimpleName() + " { " + this.f4794a + ", type=" + this.f4795b + ", state=" + this.f4796c + " }";
    }
}

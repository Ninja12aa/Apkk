package n1;

/* renamed from: n1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1631c {

    /* renamed from: a, reason: collision with root package name */
    public final k1.b f11287a;

    /* renamed from: b, reason: collision with root package name */
    public final C1630b f11288b;

    /* renamed from: c, reason: collision with root package name */
    public final C1630b f11289c;

    public C1631c(k1.b bVar, C1630b c1630b, C1630b c1630b2) {
        this.f11287a = bVar;
        this.f11288b = c1630b;
        this.f11289c = c1630b2;
        int i5 = bVar.f10459c;
        int i6 = bVar.f10457a;
        int i7 = i5 - i6;
        int i8 = bVar.f10458b;
        if (i7 == 0 && bVar.f10460d - i8 == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if (i6 != 0 && i8 != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C1631c.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        C1631c c1631c = (C1631c) obj;
        return kotlin.jvm.internal.l.a(this.f11287a, c1631c.f11287a) && kotlin.jvm.internal.l.a(this.f11288b, c1631c.f11288b) && kotlin.jvm.internal.l.a(this.f11289c, c1631c.f11289c);
    }

    public final int hashCode() {
        return this.f11289c.hashCode() + ((this.f11288b.hashCode() + (this.f11287a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return C1631c.class.getSimpleName() + " { " + this.f11287a + ", type=" + this.f11288b + ", state=" + this.f11289c + " }";
    }
}

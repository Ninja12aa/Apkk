package b2;

/* renamed from: b2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0424c {

    /* renamed from: a, reason: collision with root package name */
    public final Y1.b f9369a;

    /* renamed from: b, reason: collision with root package name */
    public final C0423b f9370b;

    /* renamed from: c, reason: collision with root package name */
    public final C0423b f9371c;

    public C0424c(Y1.b bVar, C0423b c0423b, C0423b c0423b2) {
        this.f9369a = bVar;
        this.f9370b = c0423b;
        this.f9371c = c0423b2;
        int i9 = bVar.f7818c;
        int i10 = bVar.f7816a;
        int i11 = i9 - i10;
        int i12 = bVar.f7817b;
        if (i11 == 0 && bVar.f7819d - i12 == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if (i10 != 0 && i12 != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0424c.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        C0424c c0424c = (C0424c) obj;
        return kotlin.jvm.internal.k.a(this.f9369a, c0424c.f9369a) && kotlin.jvm.internal.k.a(this.f9370b, c0424c.f9370b) && kotlin.jvm.internal.k.a(this.f9371c, c0424c.f9371c);
    }

    public final int hashCode() {
        return this.f9371c.hashCode() + ((this.f9370b.hashCode() + (this.f9369a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return C0424c.class.getSimpleName() + " { " + this.f9369a + ", type=" + this.f9370b + ", state=" + this.f9371c + " }";
    }
}

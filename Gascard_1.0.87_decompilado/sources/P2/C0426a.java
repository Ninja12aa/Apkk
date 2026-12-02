package P2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0426a implements InterfaceC0444d {

    /* renamed from: a, reason: collision with root package name */
    public final int f3513a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC0438c f3514b;

    public C0426a(int i6, EnumC0438c enumC0438c) {
        this.f3513a = i6;
        this.f3514b = enumC0438c;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return InterfaceC0444d.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InterfaceC0444d) {
                C0426a c0426a = (C0426a) ((InterfaceC0444d) obj);
                if (this.f3513a == c0426a.f3513a && this.f3514b.equals(c0426a.f3514b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f3513a ^ 14552422) + (this.f3514b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f3513a + "intEncoding=" + this.f3514b + ')';
    }
}

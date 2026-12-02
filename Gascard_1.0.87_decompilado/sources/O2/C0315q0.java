package O2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0315q0 implements InterfaceC0344t0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f3036a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC0334s0 f3037b;

    public C0315q0(int i6, EnumC0334s0 enumC0334s0) {
        this.f3036a = i6;
        this.f3037b = enumC0334s0;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return InterfaceC0344t0.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InterfaceC0344t0) {
                C0315q0 c0315q0 = (C0315q0) ((InterfaceC0344t0) obj);
                if (this.f3036a == c0315q0.f3036a && this.f3037b.equals(c0315q0.f3037b)) {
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
        return (this.f3036a ^ 14552422) + (this.f3037b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f3036a + "intEncoding=" + this.f3037b + ')';
    }
}

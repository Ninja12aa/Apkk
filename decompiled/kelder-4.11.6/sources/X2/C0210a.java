package X2;

/* renamed from: X2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0210a implements InterfaceC0234e {

    /* renamed from: b, reason: collision with root package name */
    public final int f3767b;

    public C0210a(int i5) {
        this.f3767b = i5;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return InterfaceC0234e.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC0234e)) {
            return false;
        }
        C0210a c0210a = (C0210a) ((InterfaceC0234e) obj);
        if (this.f3767b != c0210a.f3767b) {
            return false;
        }
        Object obj2 = EnumC0228d.f3794S;
        c0210a.getClass();
        return obj2.equals(obj2);
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f3767b ^ 14552422) + (EnumC0228d.f3794S.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f3767b + "intEncoding=" + EnumC0228d.f3794S + ')';
    }
}

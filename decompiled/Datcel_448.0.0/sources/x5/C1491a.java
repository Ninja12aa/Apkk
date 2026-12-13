package x5;

/* renamed from: x5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1491a implements e {

    /* renamed from: a, reason: collision with root package name */
    public final int f17624a;

    public C1491a(int i9) {
        this.f17624a = i9;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return e.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        C1491a c1491a = (C1491a) ((e) obj);
        if (this.f17624a != c1491a.f17624a) {
            return false;
        }
        Object obj2 = d.f17626a;
        c1491a.getClass();
        return obj2.equals(obj2);
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (14552422 ^ this.f17624a) + (d.f17626a.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f17624a + "intEncoding=" + d.f17626a + ')';
    }
}

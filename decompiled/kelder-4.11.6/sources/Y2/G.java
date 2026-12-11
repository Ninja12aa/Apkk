package Y2;

/* loaded from: classes.dex */
public final class G implements J {

    /* renamed from: b, reason: collision with root package name */
    public final int f4486b;

    public G(int i5) {
        this.f4486b = i5;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return J.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        G g2 = (G) ((J) obj);
        if (this.f4486b != g2.f4486b) {
            return false;
        }
        Object obj2 = I.f4501S;
        g2.getClass();
        return obj2.equals(obj2);
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f4486b ^ 14552422) + (I.f4501S.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f4486b + "intEncoding=" + I.f4501S + ')';
    }
}

package l3;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final Class f11520a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f11521b;

    public o(Class cls, Class cls2) {
        this.f11520a = cls;
        this.f11521b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (!oVar.f11520a.equals(this.f11520a) || !oVar.f11521b.equals(this.f11521b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.f11520a, this.f11521b);
    }

    public final String toString() {
        return this.f11520a.getSimpleName() + " with primitive type: " + this.f11521b.getSimpleName();
    }
}

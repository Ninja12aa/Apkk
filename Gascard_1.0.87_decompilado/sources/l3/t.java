package l3;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final Class f11533a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f11534b;

    public t(Class cls, Class cls2) {
        this.f11533a = cls;
        this.f11534b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (!tVar.f11533a.equals(this.f11533a) || !tVar.f11534b.equals(this.f11534b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.f11533a, this.f11534b);
    }

    public final String toString() {
        return this.f11533a.getSimpleName() + " with serialization type: " + this.f11534b.getSimpleName();
    }
}

package l3;

import java.util.Objects;
import s3.C1668a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final Class f11531a;

    /* renamed from: b, reason: collision with root package name */
    public final C1668a f11532b;

    public s(Class cls, C1668a c1668a) {
        this.f11531a = cls;
        this.f11532b = c1668a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (!sVar.f11531a.equals(this.f11531a) || !sVar.f11532b.equals(this.f11532b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.f11531a, this.f11532b);
    }

    public final String toString() {
        return this.f11531a.getSimpleName() + ", object identifier: " + this.f11532b;
    }
}

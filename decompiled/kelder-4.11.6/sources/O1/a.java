package O1;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f2804a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f2805b;

    public a(String name, boolean z2) {
        l.f(name, "name");
        this.f2804a = name;
        this.f2805b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f2804a, aVar.f2804a) && this.f2805b == aVar.f2805b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int hashCode = this.f2804a.hashCode() * 31;
        boolean z2 = this.f2805b;
        int i5 = z2;
        if (z2 != 0) {
            i5 = 1;
        }
        return hashCode + i5;
    }

    public final String toString() {
        return "GateKeeper(name=" + this.f2804a + ", value=" + this.f2805b + ')';
    }
}

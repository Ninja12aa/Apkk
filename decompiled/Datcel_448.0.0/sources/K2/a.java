package K2;

import kotlin.jvm.internal.k;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f4068a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4069b;

    public a(String name, boolean z8) {
        k.f(name, "name");
        this.f4068a = name;
        this.f4069b = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return k.a(this.f4068a, aVar.f4068a) && this.f4069b == aVar.f4069b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int hashCode = this.f4068a.hashCode() * 31;
        boolean z8 = this.f4069b;
        int i9 = z8;
        if (z8 != 0) {
            i9 = 1;
        }
        return hashCode + i9;
    }

    public final String toString() {
        return "GateKeeper(name=" + this.f4068a + ", value=" + this.f4069b + ')';
    }
}

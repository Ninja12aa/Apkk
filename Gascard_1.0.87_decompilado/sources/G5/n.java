package G5;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class n extends c implements M5.d {

    /* renamed from: Z, reason: collision with root package name */
    public final boolean f1129Z;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n(Object obj, Class cls, String str, String str2, int i6) {
        super(obj, cls, str, str2, r7);
        boolean z3;
        if ((i6 & 1) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1129Z = false;
    }

    public final M5.a e() {
        if (this.f1129Z) {
            return this;
        }
        M5.a aVar = this.f1115H;
        if (aVar == null) {
            M5.a c6 = c();
            this.f1115H = c6;
            return c6;
        }
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof n) {
                n nVar = (n) obj;
                if (d().equals(nVar.d()) && this.f1118Q.equals(nVar.f1118Q) && this.f1119X.equals(nVar.f1119X) && i.a(this.f1116L, nVar.f1116L)) {
                    return true;
                }
                return false;
            }
            if (obj instanceof M5.d) {
                return obj.equals(e());
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f1119X.hashCode() + ((this.f1118Q.hashCode() + (d().hashCode() * 31)) * 31);
    }

    public final String toString() {
        M5.a e5 = e();
        if (e5 != this) {
            return e5.toString();
        }
        return AbstractC0025m0.o(new StringBuilder("property "), this.f1118Q, " (Kotlin reflection is not available)");
    }
}

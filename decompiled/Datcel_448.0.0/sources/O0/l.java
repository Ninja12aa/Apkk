package O0;

import v0.C1372o;
import x4.AbstractC1456Q;
import x4.AbstractC1484t;
import x4.n0;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final int f4883a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4884b;

    /* renamed from: c, reason: collision with root package name */
    public final C1372o f4885c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC1456Q f4886d;

    /* renamed from: e, reason: collision with root package name */
    public final String f4887e;

    public l(C1372o c1372o, int i9, int i10, n0 n0Var, String str) {
        this.f4883a = i9;
        this.f4884b = i10;
        this.f4885c = c1372o;
        this.f4886d = AbstractC1456Q.a(n0Var);
        this.f4887e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            if (this.f4883a == lVar.f4883a && this.f4884b == lVar.f4884b && this.f4885c.equals(lVar.f4885c)) {
                AbstractC1456Q abstractC1456Q = this.f4886d;
                abstractC1456Q.getClass();
                if (AbstractC1484t.f(lVar.f4886d, abstractC1456Q) && this.f4887e.equals(lVar.f4887e)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4887e.hashCode() + ((this.f4886d.hashCode() + ((this.f4885c.hashCode() + ((((217 + this.f4883a) * 31) + this.f4884b) * 31)) * 31)) * 31);
    }
}

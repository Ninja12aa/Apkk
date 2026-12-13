package b5;

import a7.C0363a;
import g5.C0764g;
import g5.I;
import o5.s;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final C0363a f9447a;

    /* renamed from: b, reason: collision with root package name */
    public final C0764g f9448b;

    public l(s sVar) {
        C0363a c0363a = new C0363a(sVar, 11);
        C0764g c0764g = new C0764g(StringUtils.EMPTY);
        this.f9447a = c0363a;
        this.f9448b = c0764g;
        new I(c0764g).g(((s) c0363a.f8461b).m(c0764g).getValue());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f9447a.equals(lVar.f9447a) && this.f9448b.equals(lVar.f9448b);
    }

    public final String toString() {
        o5.c z8 = this.f9448b.z();
        StringBuilder sb = new StringBuilder("MutableData { key = ");
        sb.append(z8 != null ? z8.f14664a : "<none>");
        sb.append(", value = ");
        sb.append(((s) this.f9447a.f8461b).s(true));
        sb.append(" }");
        return sb.toString();
    }
}

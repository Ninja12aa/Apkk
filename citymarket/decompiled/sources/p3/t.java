package p3;

import java.util.Iterator;
import java.util.List;
import o9.w;

/* loaded from: classes.dex */
public final class t extends r3.k {

    /* renamed from: g, reason: collision with root package name */
    private final q f32625g;

    public t(t3.b bVar) {
        aa.k.f(bVar, "jsonTokens");
        q qVar = new q();
        this.f32625g = qVar;
        qVar.g0(bVar.c("Options"));
        g0(bVar.c("Values"));
    }

    @Override // r3.k
    protected Object E0(t3.b bVar) {
        aa.k.f(bVar, "data");
        return new v(null, bVar);
    }

    public final q N0() {
        return this.f32625g;
    }

    public final String O0() {
        List P;
        Iterable P2 = this.f32625g.P();
        aa.k.e(P2, "options.propertyNames");
        P = w.P(P2);
        Iterator it = P.iterator();
        String str = "";
        while (it.hasNext()) {
            str = str + '.' + this.f32625g.A0((String) it.next(), "");
        }
        return str;
    }

    public Object clone() {
        return super.clone();
    }
}

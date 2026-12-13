package g5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public o5.s f12251a = null;

    /* renamed from: b, reason: collision with root package name */
    public HashMap f12252b = null;

    public final void a(C0764g c0764g, M m) {
        o5.s sVar = this.f12251a;
        if (sVar != null) {
            C0771n c0771n = (C0771n) m.f12163c;
            o5.s i9 = c0771n.f12238n.i(c0764g, new ArrayList());
            ((ArrayList) m.f12162b).addAll(c0771n.f12238n.g(c0764g, AbstractC1198l.y(sVar, new L(i9), (HashMap) m.f12161a)));
            c0771n.p(c0771n.a(c0764g, -9));
            return;
        }
        HashMap hashMap = this.f12252b;
        if (hashMap != null) {
            for (Map.Entry entry : hashMap.entrySet()) {
                ((s) entry.getValue()).a(c0764g.v((o5.c) entry.getKey()), m);
            }
        }
    }

    public final boolean b(C0764g c0764g) {
        if (c0764g.isEmpty()) {
            this.f12251a = null;
            this.f12252b = null;
            return true;
        }
        o5.s sVar = this.f12251a;
        if (sVar != null) {
            if (!sVar.o()) {
                o5.f fVar = (o5.f) this.f12251a;
                this.f12251a = null;
                fVar.k(new r(this, c0764g), false);
                return b(c0764g);
            }
        } else {
            if (this.f12252b == null) {
                return true;
            }
            o5.c z8 = c0764g.z();
            C0764g C8 = c0764g.C();
            if (this.f12252b.containsKey(z8) && ((s) this.f12252b.get(z8)).b(C8)) {
                this.f12252b.remove(z8);
            }
            if (this.f12252b.isEmpty()) {
                this.f12252b = null;
                return true;
            }
        }
        return false;
    }

    public final void c(C0764g c0764g, o5.s sVar) {
        if (c0764g.isEmpty()) {
            this.f12251a = sVar;
            this.f12252b = null;
            return;
        }
        o5.s sVar2 = this.f12251a;
        if (sVar2 != null) {
            this.f12251a = sVar2.f(c0764g, sVar);
            return;
        }
        if (this.f12252b == null) {
            this.f12252b = new HashMap();
        }
        o5.c z8 = c0764g.z();
        if (!this.f12252b.containsKey(z8)) {
            this.f12252b.put(z8, new s());
        }
        ((s) this.f12252b.get(z8)).c(c0764g.C(), sVar);
    }
}

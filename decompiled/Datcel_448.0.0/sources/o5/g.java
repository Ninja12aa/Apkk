package o5;

import j5.AbstractC0876n;
import java.util.Stack;

/* loaded from: classes.dex */
public final class g extends e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f14672a;

    public g(h hVar) {
        this.f14672a = hVar;
    }

    @Override // o5.e
    public final void y(c cVar, s sVar) {
        h hVar = this.f14672a;
        hVar.c();
        if (hVar.f14677e) {
            hVar.f14673a.append(",");
        }
        hVar.f14673a.append(AbstractC0876n.f(cVar.f14664a));
        hVar.f14673a.append(":(");
        int i9 = hVar.f14676d;
        Stack stack = hVar.f14674b;
        if (i9 == stack.size()) {
            stack.add(cVar);
        } else {
            stack.set(hVar.f14676d, cVar);
        }
        hVar.f14676d++;
        hVar.f14677e = false;
        l5.g.t(sVar, hVar);
        hVar.f14676d--;
        StringBuilder sb = hVar.f14673a;
        if (sb != null) {
            sb.append(")");
        }
        hVar.f14677e = true;
    }
}

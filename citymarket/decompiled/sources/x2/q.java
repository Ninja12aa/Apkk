package x2;

import android.content.Intent;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class q extends b {

    /* renamed from: h, reason: collision with root package name */
    private boolean f35999h;

    public q(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
        this.f35999h = true;
    }

    private Intent L() {
        return com.genexus.android.core.activities.d0.e(getContext(), N(), O(), M());
    }

    private short M() {
        return (short) 0;
    }

    private e3.h0 N() {
        return (e3.h0) n5.d.a(e3.g.class, u3.g0.f34456a.getDefinition().s(p().S0()));
    }

    private List O() {
        return Collections.emptyList();
    }

    @Override // x2.b
    public boolean d() {
        this.f35999h = true;
        Intent L = L();
        e5.j b10 = e5.h.b(new e5.l(getContext(), new z2.b(N(), M(), O())), L);
        if (b10 != e5.j.NOT_HANDLED) {
            this.f35999h = b10 == e5.j.HANDLED_WAIT_FOR_RESULT;
            return true;
        }
        b().startActivityForResult(L, 20);
        return true;
    }

    @Override // x2.b
    public boolean h() {
        return this.f35999h;
    }

    @Override // x2.b
    public String r() {
        return "";
    }
}

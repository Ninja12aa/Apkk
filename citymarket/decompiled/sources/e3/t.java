package e3;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class t extends s {

    /* renamed from: o, reason: collision with root package name */
    private final v0 f27209o;

    /* renamed from: p, reason: collision with root package name */
    private final List f27210p = new ArrayList();

    public t(v0 v0Var) {
        this.f27209o = v0Var;
    }

    public v0 R0() {
        return this.f27209o;
    }

    public q0 S0(String str) {
        for (q0 q0Var : this.f27210p) {
            if (q0Var.W0().equals(str)) {
                return q0Var;
            }
        }
        return null;
    }

    public List T0() {
        return this.f27210p;
    }

    @Override // e3.c0
    public x0 g() {
        return this.f27209o.c();
    }

    @Override // e3.d0
    public String getName() {
        return String.format("%s.%s.%s", g().getName(), this.f27209o.getName(), "Detail");
    }
}

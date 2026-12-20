package k3;

import e3.h0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class k extends w {
    private String C;
    private List D;
    private String E;
    private List F;

    public k(v vVar, w wVar) {
        super(vVar, wVar);
        this.D = new ArrayList();
    }

    @Override // k3.w
    public void D1(t3.b bVar) {
        super.D1(bVar);
        String g10 = l3.i.g(bVar.l("@object"));
        String l10 = bVar.l("@objectPanel");
        if (x3.v.d(l10)) {
            g10 = g10 + "." + l10;
        }
        this.C = g10;
        l3.m.q(null, this.D, bVar.c("parameters"));
    }

    public h0 M1() {
        e3.c definition;
        String str;
        if (x3.v.d(this.C)) {
            definition = u3.g0.f34456a.getDefinition();
            str = this.C;
        } else {
            if (!x3.v.d(this.E)) {
                return null;
            }
            definition = u3.g0.f34456a.getDefinition();
            str = this.E;
        }
        return definition.x(str);
    }

    public void N1(String str) {
        this.E = str;
    }

    public void O1(List list) {
        this.F = list;
    }

    public List c() {
        List list;
        List list2 = this.D;
        return (list2 != null || (list = this.F) == null) ? list2 : list;
    }
}

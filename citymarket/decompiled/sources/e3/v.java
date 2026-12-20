package e3;

import com.genexus.android.core.externalobjects.PropertyTypeAPI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class v extends q {

    /* renamed from: h, reason: collision with root package name */
    private final List f27223h;

    public v(t3.b bVar) {
        super(bVar);
        this.f27223h = new ArrayList();
        t3.a e10 = bVar.e("EnumValues");
        for (int i10 = 0; i10 < e10.length(); i10++) {
            t3.b M = e10.M(i10);
            String string = M.getString("Name");
            String string2 = M.getString(PropertyTypeAPI.PROPERTY_VALUE);
            String string3 = M.getString("Description");
            x xVar = new x();
            xVar.setName(string);
            xVar.d(string2);
            xVar.c(string3);
            this.f27223h.add(xVar);
        }
        if (e10.length() > 0) {
            b("IsEnumeration", "true");
        }
    }

    static boolean O0(g0 g0Var) {
        r rVar = new r(g0Var.getName());
        return (rVar.b().equalsIgnoreCase("TextBox") && rVar.a().size() == 0 && !g0Var.W()) ? false : true;
    }

    public x N0(String str) {
        for (int i10 = 0; i10 < this.f27223h.size(); i10++) {
            x xVar = (x) this.f27223h.get(i10);
            if (xVar.b().equalsIgnoreCase(str)) {
                return xVar;
            }
        }
        return null;
    }

    @Override // e3.q, e3.g0
    public boolean W() {
        List list = this.f27223h;
        return list != null && list.size() > 0;
    }

    @Override // e3.q, e3.g0
    public List m0() {
        return this.f27223h;
    }
}

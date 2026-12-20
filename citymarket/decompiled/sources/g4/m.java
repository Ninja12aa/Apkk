package g4;

import java.util.Iterator;
import java.util.List;
import u3.g0;

/* loaded from: classes.dex */
public class m extends s {
    public m(e3.h hVar, k3.m mVar) {
        i(hVar, mVar, null);
    }

    private void i(e3.h hVar, k3.m mVar, String str) {
        if (mVar.R("@AddEmptyItem")) {
            Object R0 = hVar != null ? hVar.R0() : null;
            if (R0 == null) {
                R0 = "";
            }
            g(new r(R0.toString(), mVar.O0("@EmptyItemText")));
        }
        String k10 = mVar.k("@ControlValues");
        if (str != null) {
            String k11 = mVar.k(str);
            if (g0.f34473r.i(k11)) {
                k10 = k11;
            }
        }
        if (g0.f34473r.i(k10)) {
            Iterator it = g0.f34473r.s(k10, ',').iterator();
            while (it.hasNext()) {
                List s10 = g0.f34473r.s((String) it.next(), ':');
                if (s10.size() == 2) {
                    a(new r((String) s10.get(1), g0.f34463h.d((String) s10.get(0))));
                }
            }
        }
    }
}

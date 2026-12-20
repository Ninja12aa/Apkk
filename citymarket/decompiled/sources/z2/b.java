package z2;

import e3.h0;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import x3.l;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final c f36698a;

    /* renamed from: b, reason: collision with root package name */
    public h0 f36699b;

    /* renamed from: c, reason: collision with root package name */
    public final short f36700c;

    /* renamed from: d, reason: collision with root package name */
    public final List f36701d;

    /* renamed from: e, reason: collision with root package name */
    public final l f36702e;

    /* renamed from: f, reason: collision with root package name */
    public final String f36703f;

    public b(h0 h0Var) {
        this(h0Var, (short) 0, null);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        h0 h0Var = this.f36699b;
        if (h0Var == null) {
            String str = this.f36703f;
            return str != null ? str : "<UNDEFINED>";
        }
        sb2.append(h0Var);
        if (this.f36701d.size() != 0) {
            sb2.append("?");
            sb2.append((String) this.f36701d.get(0));
            for (int i10 = 1; i10 < this.f36701d.size(); i10++) {
                sb2.append(",");
                sb2.append((String) this.f36701d.get(i10));
            }
        }
        return sb2.toString();
    }

    public b(h0 h0Var, short s10, List list) {
        this(h0Var, s10, list, null);
    }

    public b(h0 h0Var, short s10, List list, Map map) {
        this.f36698a = c.Form;
        this.f36699b = h0Var;
        this.f36700c = s10;
        this.f36701d = list == null ? Collections.emptyList() : list;
        this.f36702e = new l(map);
        this.f36703f = null;
    }

    public b(String str) {
        this.f36698a = c.Web;
        this.f36699b = null;
        this.f36700c = (short) 0;
        this.f36701d = Collections.emptyList();
        this.f36702e = new l();
        this.f36703f = str;
    }
}

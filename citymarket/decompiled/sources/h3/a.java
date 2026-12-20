package h3;

import com.google.common.net.HttpHeaders;
import com.google.firebase.messaging.Constants;
import e3.b0;
import e3.i;
import e3.o;
import java.util.ArrayList;
import java.util.List;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public class a extends o {

    /* renamed from: b, reason: collision with root package name */
    private final String f28621b;

    /* renamed from: c, reason: collision with root package name */
    private final String f28622c;

    /* renamed from: d, reason: collision with root package name */
    private final String f28623d;

    /* renamed from: e, reason: collision with root package name */
    private final String f28624e;

    /* renamed from: f, reason: collision with root package name */
    private final String f28625f;

    /* renamed from: g, reason: collision with root package name */
    private final String f28626g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f28627h;

    /* renamed from: i, reason: collision with root package name */
    private final String f28628i;

    public a(b0 b0Var, t3.b bVar) {
        super(b0Var);
        this.f28621b = i.c(l3.i.a(bVar.getString("@attribute")));
        this.f28622c = bVar.l("@description");
        this.f28623d = bVar.l("@type");
        this.f28624e = h(bVar.l("@default"));
        this.f28625f = h(bVar.l("@defaultBeginRange"));
        this.f28626g = h(bVar.l("@defaultEndRange"));
        this.f28627h = bVar.a("@allValue");
        this.f28628i = bVar.l("@customCondition");
    }

    private static String h(String str) {
        if (!v.d(str)) {
            return str;
        }
        String trim = str.trim();
        return trim.length() >= 2 ? ((trim.startsWith("'") && trim.endsWith("'")) || (trim.startsWith("\"") && trim.endsWith("\""))) ? trim.substring(1, trim.length() - 1) : trim : trim;
    }

    public String b() {
        return this.f28625f;
    }

    public String c() {
        return this.f28626g;
    }

    public String d() {
        return this.f28624e;
    }

    public String e() {
        return g0.f34463h.d(this.f28622c);
    }

    public List f() {
        StringBuilder sb2;
        String i10;
        ArrayList arrayList = new ArrayList();
        if (this.f28623d.equals(HttpHeaders.RANGE)) {
            arrayList.add("C" + v.i(this.f28621b) + Constants.MessagePayloadKeys.FROM);
            sb2 = new StringBuilder();
            sb2.append("C");
            sb2.append(v.i(this.f28621b));
            i10 = "to";
        } else {
            sb2 = new StringBuilder();
            sb2.append("C");
            i10 = v.i(this.f28621b);
        }
        sb2.append(i10);
        arrayList.add(sb2.toString());
        return arrayList;
    }

    public String g() {
        return this.f28623d;
    }

    @Override // e3.o
    public String getName() {
        return this.f28621b;
    }
}

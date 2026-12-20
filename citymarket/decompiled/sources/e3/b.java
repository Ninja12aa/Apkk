package e3;

import g3.q;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class b implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private String f27060a;

    /* renamed from: b, reason: collision with root package name */
    private final String f27061b;

    /* renamed from: c, reason: collision with root package name */
    private final g3.q f27062c;

    /* renamed from: d, reason: collision with root package name */
    private final q.b f27063d;

    /* renamed from: e, reason: collision with root package name */
    private h f27064e;

    public b(g3.q qVar) {
        this(null, null, qVar, null);
    }

    public static List e(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(((b) it.next()).c());
            }
        }
        return arrayList;
    }

    private boolean g(String str) {
        g3.q qVar;
        return (str != null && str.matches("&?[a-zA-Z](\\w|\\.)*")) || ((qVar = this.f27062c) != null && (qVar instanceof g3.b0));
    }

    public g3.q a() {
        return this.f27062c;
    }

    public q.b b() {
        return this.f27063d;
    }

    public String c() {
        return u3.g0.f34463h.b(this.f27061b);
    }

    public h d() {
        return this.f27064e;
    }

    public boolean f() {
        return g(this.f27061b);
    }

    public String getName() {
        return this.f27060a;
    }

    public boolean h() {
        return g(this.f27060a);
    }

    public void i(h hVar) {
        this.f27064e = hVar;
    }

    public void setName(String str) {
        this.f27060a = str;
    }

    public String toString() {
        if (u3.g0.f34473r.i(this.f27060a)) {
            return String.format("%s = %s", this.f27060a, this.f27061b);
        }
        g3.q qVar = this.f27062c;
        return qVar != null ? qVar.toString() : this.f27061b;
    }

    public b(String str) {
        this(null, str, null, null);
    }

    public b(String str, String str2, g3.q qVar) {
        this(str, str2, qVar, null);
    }

    private b(String str, String str2, g3.q qVar, q.b bVar) {
        this.f27060a = str;
        this.f27061b = str2;
        this.f27062c = qVar;
        this.f27063d = bVar;
    }
}

package g3;

import g3.q;

/* loaded from: classes.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    public final q.a f28050a;

    /* renamed from: b, reason: collision with root package name */
    public final n f28051b;

    /* renamed from: c, reason: collision with root package name */
    public final String f28052c;

    public n(q.a aVar) {
        this(aVar, null, null);
    }

    public String toString() {
        if (this.f28051b != null) {
            return this.f28050a + "<" + this.f28051b + ">";
        }
        if (!x3.v.d(this.f28052c)) {
            return this.f28050a.toString();
        }
        return this.f28050a + "(" + this.f28052c + ")";
    }

    public n(q.a aVar, n nVar) {
        this(aVar, nVar, null);
    }

    private n(q.a aVar, n nVar, String str) {
        if (aVar.d() && nVar == null) {
            throw new IllegalStateException("Missing type parameter for parameterized type!");
        }
        if ((aVar == q.a.SDT || aVar == q.a.BC) && !x3.v.d(str)) {
            throw new IllegalStateException("Missing type info for structured type!");
        }
        this.f28050a = aVar;
        this.f28051b = nVar;
        this.f28052c = str;
    }

    public n(q.a aVar, String str) {
        this(aVar, null, str);
    }
}

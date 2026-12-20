package e3;

import java.io.Serializable;

/* loaded from: classes.dex */
public class l0 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final m0 f27151a;

    /* renamed from: b, reason: collision with root package name */
    private String f27152b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f27153c;

    l0(m0 m0Var, t3.b bVar) {
        this.f27151a = m0Var;
        a(bVar);
    }

    private void a(t3.b bVar) {
        this.f27152b = l3.i.a(bVar.getString("@attribute"));
        this.f27153c = bVar.h("@ascending", true);
    }

    public h b() {
        return i.a(this.f27151a.a(), this.f27152b, true);
    }

    public String getName() {
        return this.f27152b;
    }
}

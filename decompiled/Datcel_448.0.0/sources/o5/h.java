package o5;

import g5.C0764g;
import j5.AbstractC0876n;
import java.util.ArrayList;
import java.util.Stack;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: d, reason: collision with root package name */
    public int f14676d;

    /* renamed from: h, reason: collision with root package name */
    public final a1.u f14680h;

    /* renamed from: a, reason: collision with root package name */
    public StringBuilder f14673a = null;

    /* renamed from: b, reason: collision with root package name */
    public final Stack f14674b = new Stack();

    /* renamed from: c, reason: collision with root package name */
    public int f14675c = -1;

    /* renamed from: e, reason: collision with root package name */
    public boolean f14677e = true;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f14678f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f14679g = new ArrayList();

    public h(a1.u uVar) {
        this.f14680h = uVar;
    }

    public final C0764g a(int i9) {
        c[] cVarArr = new c[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            cVarArr[i10] = (c) this.f14674b.get(i10);
        }
        return new C0764g(cVarArr);
    }

    public final void b() {
        AbstractC0876n.b("Can't end range without starting a range!", this.f14673a != null);
        for (int i9 = 0; i9 < this.f14676d; i9++) {
            this.f14673a.append(")");
        }
        this.f14673a.append(")");
        C0764g a2 = a(this.f14675c);
        this.f14679g.add(AbstractC0876n.e(this.f14673a.toString()));
        this.f14678f.add(a2);
        this.f14673a = null;
    }

    public final void c() {
        if (this.f14673a != null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        this.f14673a = sb;
        sb.append("(");
        d5.l lVar = new d5.l(a(this.f14676d));
        while (lVar.hasNext()) {
            this.f14673a.append(AbstractC0876n.f(((c) lVar.next()).f14664a));
            this.f14673a.append(":(");
        }
        this.f14677e = false;
    }
}

package x4;

import e3.b0;
import e3.j0;
import e3.t0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
class k implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final String f36122a;

    /* renamed from: b, reason: collision with root package name */
    private final t0 f36123b;

    /* renamed from: c, reason: collision with root package name */
    private final List f36124c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private final List f36125d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final int f36126e;

    public k(b0 b0Var) {
        this.f36122a = b0Var.getName();
        this.f36123b = b0Var.i();
        for (e3.h hVar : b0Var.r()) {
            a aVar = new a(hVar);
            this.f36124c.add(aVar);
            if (hVar.e1()) {
                this.f36125d.add(aVar);
            }
        }
        for (j0 j0Var : b0Var.i().f27214c.f27143t) {
            if (j0Var.q1()) {
                this.f36124c.add(new a(j0Var));
            }
        }
        if (d().size() == 0) {
            this.f36125d.clear();
        }
        this.f36126e = b0Var.e();
    }

    private List b(boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (a aVar : a()) {
            if (aVar.c() == z10) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public List a() {
        return this.f36124c;
    }

    public List c() {
        return this.f36125d;
    }

    public List d() {
        return b(true);
    }

    public List e() {
        return b(false);
    }

    public String f() {
        return f.r(this.f36122a);
    }

    public t0 g() {
        return this.f36123b;
    }

    public String getName() {
        return this.f36122a;
    }

    int h() {
        return this.f36126e;
    }

    public String toString() {
        return this.f36122a;
    }
}

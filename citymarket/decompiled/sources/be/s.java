package be;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
class s {

    /* renamed from: a, reason: collision with root package name */
    private List f5618a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private h2 f5619b = new h2();

    /* renamed from: c, reason: collision with root package name */
    private e3 f5620c;

    /* renamed from: d, reason: collision with root package name */
    private l3 f5621d;

    public s(d0 d0Var, l3 l3Var) {
        this.f5621d = l3Var;
        d(d0Var);
    }

    private void d(d0 d0Var) {
        Constructor[] j10 = d0Var.j();
        if (!d0Var.l()) {
            throw new r("Can not construct inner %s", d0Var);
        }
        for (Constructor constructor : j10) {
            if (!d0Var.g()) {
                e(constructor);
            }
        }
    }

    private void e(Constructor constructor) {
        h3 h3Var = new h3(constructor, this.f5619b, this.f5621d);
        if (h3Var.d()) {
            for (e3 e3Var : h3Var.c()) {
                if (e3Var.size() == 0) {
                    this.f5620c = e3Var;
                }
                this.f5618a.add(e3Var);
            }
        }
    }

    public h2 a() {
        return this.f5619b;
    }

    public e3 b() {
        return this.f5620c;
    }

    public List c() {
        return new ArrayList(this.f5618a);
    }
}

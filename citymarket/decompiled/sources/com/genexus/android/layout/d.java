package com.genexus.android.layout;

import com.genexus.android.core.controls.b1;
import g3.q;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import x2.h1;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final x3.a f7697a = x3.a.d();

    /* renamed from: b, reason: collision with root package name */
    private final List f7698b = new ArrayList();

    private void b(h1 h1Var) {
        for (Map.Entry entry : c()) {
            b1 c10 = h1Var.c((String) entry.getKey());
            if (c10 != null) {
                c.l(y3.a0.a(h1Var), c10, (Map) entry.getValue());
            }
        }
    }

    private q.b d(String str, String str2) {
        return (q.b) this.f7697a.b(str, str2);
    }

    private void i(h1 h1Var) {
        for (x3.x xVar : this.f7698b) {
            b1 c10 = h1Var.c((String) xVar.f36074a);
            if (c10 != null) {
                c.d(y3.a0.a(h1Var), c10, (String) xVar.f36075b, (List) xVar.f36076c);
            }
        }
    }

    public void a(h1 h1Var) {
        b(h1Var);
        i(h1Var);
    }

    Iterable c() {
        return this.f7697a.a();
    }

    public String e(String str, String str2) {
        q.b d10 = d(str, str2);
        if (d10 != null) {
            return d10.l();
        }
        return null;
    }

    public void f(d dVar) {
        this.f7697a.f(dVar.f7697a);
        this.f7698b.addAll(dVar.f7698b);
    }

    public void g(String str, String str2, List list) {
        this.f7698b.add(new x3.x(str, str2, list));
    }

    public void h(String str, String str2, q.b bVar) {
        this.f7697a.e(str, str2, bVar);
    }
}

package e3;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class n0 extends ArrayList implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final b0 f27175a;

    /* renamed from: b, reason: collision with root package name */
    private final List f27176b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private String f27177c;

    public n0(b0 b0Var) {
        this.f27175a = b0Var;
    }

    void l(h hVar) {
        this.f27176b.add(hVar);
    }

    public List m(m0 m0Var) {
        return (m0Var == null || !m0Var.h()) ? this.f27176b : m0Var.d();
    }

    public List o(m0 m0Var) {
        if (m0Var != null && m0Var.h()) {
            return m0Var.e();
        }
        h l10 = this.f27175a.l(this.f27177c);
        if (l10 == null) {
            return this.f27176b;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(l10);
        return arrayList;
    }

    public boolean q() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (((m0) it.next()).f()) {
                return true;
            }
        }
        return false;
    }

    public boolean s() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (((m0) it.next()).h()) {
                return true;
            }
        }
        return this.f27176b.size() != 0;
    }

    public boolean t(m0 m0Var) {
        return (m0Var != null && m0Var.h()) || this.f27176b.size() != 0;
    }

    void x(String str) {
        this.f27177c = str;
    }
}

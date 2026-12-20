package be;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes3.dex */
class m1 extends LinkedHashMap implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    private final n2 f5568a;

    public m1() {
        this(null);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return values().iterator();
    }

    public i1 l(String str) {
        return (i1) remove(str);
    }

    public m1 m() {
        m1 m1Var = new m1(this.f5568a);
        Iterator it = iterator();
        while (it.hasNext()) {
            i1 i1Var = (i1) it.next();
            if (i1Var != null) {
                m1Var.put(i1Var.getPath(), i1Var);
            }
        }
        return m1Var;
    }

    public boolean o(w wVar) {
        n2 n2Var = this.f5568a;
        boolean b10 = wVar.b();
        return n2Var == null ? b10 : b10 && this.f5568a.b();
    }

    public m1(n2 n2Var) {
        this.f5568a = n2Var;
    }
}

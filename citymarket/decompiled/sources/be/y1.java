package be;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes3.dex */
class y1 extends LinkedHashMap implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    private final d0 f5665a;

    public y1(d0 d0Var) {
        this.f5665a = d0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y1 L0() {
        y1 y1Var = new y1(this.f5665a);
        for (K k10 : keySet()) {
            x1 x1Var = (x1) get(k10);
            if (x1Var != null) {
                x1Var = x1Var.l();
            }
            if (y1Var.containsKey(k10)) {
                throw new i2("Path with name '%s' is a duplicate in %s ", k10, this.f5665a);
            }
            y1Var.put(k10, x1Var);
        }
        return y1Var;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return values().iterator();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void l(String str, v1 v1Var) {
        x1 x1Var = (x1) get(str);
        if (x1Var == null) {
            x1Var = new x1();
            put(str, x1Var);
        }
        x1Var.o(v1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v1 z0(String str, int i10) {
        x1 x1Var = (x1) get(str);
        if (x1Var != null) {
            return x1Var.m(i10);
        }
        return null;
    }
}

package be;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes3.dex */
class m implements z {

    /* renamed from: a, reason: collision with root package name */
    private final b f5566a;

    /* renamed from: b, reason: collision with root package name */
    private final b f5567b;

    private static class b extends LinkedHashMap {
        private b() {
        }

        public Iterator a() {
            return keySet().iterator();
        }
    }

    public m() {
        this.f5566a = new b();
        this.f5567b = new b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // be.z
    public z3 get(Object obj) {
        return (z3) this.f5566a.get(obj);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f5566a.a();
    }

    @Override // be.z
    public void l0(Object obj) {
        for (V v10 : this.f5566a.values()) {
            v10.n().b(obj, v10.b());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // be.z
    public z3 r(String str) {
        return (z3) this.f5567b.get(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // be.z
    public z3 remove(Object obj) {
        return (z3) this.f5566a.remove(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // be.z
    public z3 u0(i1 i1Var) {
        if (i1Var == null) {
            return null;
        }
        return (z3) this.f5566a.get(i1Var.getKey());
    }

    @Override // be.z
    public void v0(i1 i1Var, Object obj) {
        z3 z3Var = new z3(i1Var, obj);
        if (i1Var != null) {
            String[] o10 = i1Var.o();
            Object key = i1Var.getKey();
            for (String str : o10) {
                this.f5567b.put(str, z3Var);
            }
            this.f5566a.put(key, z3Var);
        }
    }
}

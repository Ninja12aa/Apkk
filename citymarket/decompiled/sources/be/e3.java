package be;

import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
class e3 implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    private final h2 f5397a;

    /* renamed from: b, reason: collision with root package name */
    private final Constructor f5398b;

    /* renamed from: c, reason: collision with root package name */
    private final Class f5399c;

    public e3(e3 e3Var) {
        this(e3Var.f5398b, e3Var.f5399c);
    }

    public boolean contains(Object obj) {
        return this.f5397a.containsKey(obj);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f5397a.iterator();
    }

    public void l(f2 f2Var) {
        Object key = f2Var.getKey();
        if (key != null) {
            this.f5397a.put(key, f2Var);
        }
    }

    public e3 m() {
        e3 e3Var = new e3(this);
        Iterator it = iterator();
        while (it.hasNext()) {
            e3Var.l((f2) it.next());
        }
        return e3Var;
    }

    public Object o(Object[] objArr) {
        if (!this.f5398b.isAccessible()) {
            this.f5398b.setAccessible(true);
        }
        return this.f5398b.newInstance(objArr);
    }

    public f2 q(Object obj) {
        return (f2) this.f5397a.get(obj);
    }

    public List s() {
        return this.f5397a.l();
    }

    public int size() {
        return this.f5397a.size();
    }

    public Class t() {
        return this.f5399c;
    }

    public String toString() {
        return this.f5398b.toString();
    }

    public void u(Object obj, f2 f2Var) {
        this.f5397a.put(obj, f2Var);
    }

    public e3(Constructor constructor) {
        this(constructor, constructor.getDeclaringClass());
    }

    public e3(Constructor constructor, Class cls) {
        this.f5397a = new h2();
        this.f5398b = constructor;
        this.f5399c = cls;
    }
}

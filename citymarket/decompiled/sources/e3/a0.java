package e3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class a0 implements d0 {

    /* renamed from: a, reason: collision with root package name */
    private final short f27054a;

    /* renamed from: b, reason: collision with root package name */
    private final String f27055b;

    /* renamed from: c, reason: collision with root package name */
    private final List f27056c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private f3.b f27057d = f3.b.Inherit;

    /* renamed from: e, reason: collision with root package name */
    private List f27058e;

    class a implements x3.b {
        a() {
        }

        @Override // x3.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean a(k0 k0Var) {
            return Boolean.valueOf(k0Var.l1());
        }
    }

    public a0(short s10, String str) {
        this.f27054a = s10;
        this.f27055b = str;
    }

    public List a() {
        if (this.f27058e == null) {
            this.f27058e = x3.f.d(this.f27056c, new a());
        }
        return this.f27058e;
    }

    public k0 b(int i10) {
        return (k0) this.f27056c.get(i10);
    }

    public List c() {
        return this.f27056c;
    }

    public t0 d() {
        t0 t0Var = new t0(this.f27055b);
        t0Var.f27214c.setName(this.f27055b);
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f27056c.iterator();
        while (it.hasNext()) {
            arrayList.add((k0) it.next());
        }
        t0Var.f27214c.f27142s.addAll(arrayList);
        return t0Var;
    }

    public void e(f3.b bVar) {
        this.f27057d = bVar;
    }

    @Override // e3.d0
    public String getName() {
        return this.f27055b;
    }

    @Override // e3.d0
    public f3.b h0() {
        return this.f27057d;
    }
}

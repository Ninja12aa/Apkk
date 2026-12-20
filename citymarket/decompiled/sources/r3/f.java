package r3;

import e3.t0;
import g3.q;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.UUID;

/* loaded from: classes.dex */
public class f extends a implements b2.e {

    /* renamed from: b, reason: collision with root package name */
    private HashMap f33385b;

    /* renamed from: c, reason: collision with root package name */
    private UUID f33386c;

    /* renamed from: d, reason: collision with root package name */
    private t0 f33387d;

    /* renamed from: e, reason: collision with root package name */
    private q.a f33388e;

    public f() {
        this.f33385b = new LinkedHashMap();
        this.f33388e = q.a.UNKNOWN;
        K();
    }

    private void A(f fVar, g gVar) {
        for (int i10 = 0; i10 < fVar.size(); i10++) {
            z((b) fVar.get(i10));
            if (gVar != null) {
                ((b) fVar.get(i10)).F(gVar);
            }
        }
        this.f33386c = fVar.f33386c;
        this.f33387d = fVar.f33387d;
        this.f33388e = fVar.f33388e;
    }

    private void K() {
        this.f33386c = UUID.randomUUID();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // r3.a
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public b o(t3.a aVar, int i10, short s10) {
        b f10 = d.f(this.f33387d);
        f10.q(aVar.M(i10), s10);
        return f10;
    }

    public t0 D() {
        return this.f33387d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // r3.a
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public void x(t3.a aVar, b bVar, short s10) {
        aVar.b0(bVar.u0(s10));
    }

    public void H(q.a aVar) {
        this.f33388e = aVar;
    }

    public void I(g gVar) {
        if (gVar.d() != null && !gVar.d().equals(this)) {
            throw new IllegalArgumentException("Incorrect EntityList parent collection");
        }
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((b) it.next()).F(gVar);
        }
    }

    @Override // b2.e
    public void l(b2.d dVar) {
        z((b) dVar);
    }

    @Override // r3.a
    public q.a s() {
        return this.f33388e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
    
        if (r2.f33385b.containsKey(r0) == false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void z(b bVar) {
        String q02 = bVar.q0();
        if (q02 == null || q02.length() <= 0) {
            q02 = String.valueOf(this.f33385b.size() + 1);
        }
        this.f33385b.put(q02, bVar);
        add(bVar);
        K();
    }

    public f(t0 t0Var) {
        this();
        this.f33387d = t0Var;
    }

    public f(Iterable iterable, t0 t0Var) {
        this();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            z((b) it.next());
        }
        this.f33387d = t0Var;
    }

    public f(b bVar, String str, f fVar) {
        this();
        A(fVar, g.a(bVar, str, this));
    }

    public f(f fVar) {
        this();
        A(fVar, (fVar.size() <= 0 || ((b) fVar.get(0)).D().d() == null) ? null : g.a(((b) fVar.get(0)).D().c(), ((b) fVar.get(0)).D().b(), this));
    }

    public f(f fVar, g gVar) {
        this();
        A(fVar, gVar.d() != null ? g.a(gVar.c(), gVar.b(), this) : gVar);
    }
}

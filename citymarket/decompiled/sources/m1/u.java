package m1;

import java.util.ArrayList;
import java.util.List;
import n1.a;
import r1.s;

/* loaded from: classes.dex */
public class u implements c, a.b {

    /* renamed from: a, reason: collision with root package name */
    private final String f30963a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f30964b;

    /* renamed from: c, reason: collision with root package name */
    private final List f30965c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private final s.a f30966d;

    /* renamed from: e, reason: collision with root package name */
    private final n1.a f30967e;

    /* renamed from: f, reason: collision with root package name */
    private final n1.a f30968f;

    /* renamed from: g, reason: collision with root package name */
    private final n1.a f30969g;

    public u(s1.b bVar, r1.s sVar) {
        this.f30963a = sVar.c();
        this.f30964b = sVar.g();
        this.f30966d = sVar.f();
        n1.a a10 = sVar.e().a();
        this.f30967e = a10;
        n1.a a11 = sVar.b().a();
        this.f30968f = a11;
        n1.a a12 = sVar.d().a();
        this.f30969g = a12;
        bVar.i(a10);
        bVar.i(a11);
        bVar.i(a12);
        a10.a(this);
        a11.a(this);
        a12.a(this);
    }

    @Override // n1.a.b
    public void a() {
        for (int i10 = 0; i10 < this.f30965c.size(); i10++) {
            ((a.b) this.f30965c.get(i10)).a();
        }
    }

    @Override // m1.c
    public void b(List list, List list2) {
    }

    void d(a.b bVar) {
        this.f30965c.add(bVar);
    }

    public n1.a e() {
        return this.f30968f;
    }

    public n1.a g() {
        return this.f30969g;
    }

    public n1.a i() {
        return this.f30967e;
    }

    s.a j() {
        return this.f30966d;
    }

    public boolean k() {
        return this.f30964b;
    }
}

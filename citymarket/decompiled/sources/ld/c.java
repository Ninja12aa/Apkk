package ld;

import com.google.android.gms.common.api.Api;
import java.io.Serializable;
import java.util.Stack;
import ld.g;
import ld.i;
import ld.j;

/* loaded from: classes3.dex */
class c implements Serializable, Cloneable {

    /* renamed from: a, reason: collision with root package name */
    private u f30604a;

    /* renamed from: b, reason: collision with root package name */
    private final int f30605b;

    /* renamed from: c, reason: collision with root package name */
    private int f30606c;

    /* renamed from: d, reason: collision with root package name */
    private int f30607d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f30608e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f30609f = false;

    c(int i10) {
        this.f30605b = i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public c clone() {
        c cVar = new c(this.f30605b);
        cVar.f30604a = this.f30604a;
        cVar.f30606c = this.f30606c;
        cVar.f30607d = this.f30607d;
        cVar.f30608e = this.f30608e;
        cVar.f30609f = this.f30609f;
        return cVar;
    }

    int b() {
        return (!this.f30608e || this.f30609f) ? Api.BaseClientBuilder.API_PRIORITY_OTHER : this.f30606c;
    }

    int c() {
        return this.f30607d;
    }

    public u d() {
        return this.f30604a;
    }

    void e(int i10) {
        this.f30604a = null;
        this.f30606c = this.f30605b;
        this.f30607d = i10;
        this.f30608e = true;
        this.f30609f = false;
    }

    boolean f() {
        return this.f30609f;
    }

    boolean g() {
        return this.f30608e;
    }

    void h(u uVar) {
        this.f30604a = uVar;
        int a10 = uVar.a();
        this.f30606c = a10;
        if (a10 == this.f30605b) {
            this.f30609f = true;
        }
    }

    void i(Stack stack, k kVar, byte[] bArr, byte[] bArr2, j jVar) {
        if (jVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (this.f30609f || !this.f30608e) {
            throw new IllegalStateException("finished or not initialized");
        }
        j jVar2 = (j) ((j.b) ((j.b) ((j.b) new j.b().g(jVar.b())).h(jVar.c())).p(this.f30607d).n(jVar.e()).o(jVar.f()).f(jVar.a())).l();
        i iVar = (i) ((i.b) ((i.b) new i.b().g(jVar2.b())).h(jVar2.c())).n(this.f30607d).l();
        g gVar = (g) ((g.b) ((g.b) new g.b().g(jVar2.b())).h(jVar2.c())).n(this.f30607d).k();
        kVar.h(kVar.g(bArr2, jVar2), bArr);
        u a10 = v.a(kVar, kVar.e(jVar2), iVar);
        while (!stack.isEmpty() && ((u) stack.peek()).a() == a10.a() && ((u) stack.peek()).a() != this.f30605b) {
            g gVar2 = (g) ((g.b) ((g.b) ((g.b) new g.b().g(gVar.b())).h(gVar.c())).m(gVar.e()).n((gVar.f() - 1) / 2).f(gVar.a())).k();
            u b10 = v.b(kVar, (u) stack.pop(), a10, gVar2);
            u uVar = new u(b10.a() + 1, b10.b());
            gVar = (g) ((g.b) ((g.b) ((g.b) new g.b().g(gVar2.b())).h(gVar2.c())).m(gVar2.e() + 1).n(gVar2.f()).f(gVar2.a())).k();
            a10 = uVar;
        }
        u uVar2 = this.f30604a;
        if (uVar2 == null) {
            this.f30604a = a10;
        } else if (uVar2.a() == a10.a()) {
            g gVar3 = (g) ((g.b) ((g.b) ((g.b) new g.b().g(gVar.b())).h(gVar.c())).m(gVar.e()).n((gVar.f() - 1) / 2).f(gVar.a())).k();
            a10 = new u(this.f30604a.a() + 1, v.b(kVar, this.f30604a, a10, gVar3).b());
            this.f30604a = a10;
        } else {
            stack.push(a10);
        }
        if (this.f30604a.a() == this.f30605b) {
            this.f30609f = true;
        } else {
            this.f30606c = a10.a();
            this.f30607d++;
        }
    }
}

package X4;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DaggerTransportRuntimeComponent.java */
/* JADX INFO: loaded from: classes.dex */
public final class g extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z4.d<Executor> f9396a = Z4.a.a(j.a.f9407a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z4.c f9397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z4.d f9398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p069e5.t f9399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Z4.d<p069e5.n> f9400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p037c5.f f9401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p037c5.c f9402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p053d5.e f9403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Z4.d<r> f9404i;

    public g(Context context) {
        Z4.c cVarA = Z4.c.a(context);
        this.f9397b = cVarA;
        p100g5.b bVar = g5.b.a.f27507a;
        p100g5.c cVar = g5.c.a.f27508a;
        this.f9398c = Z4.a.a(Y4.j.a(this.f9397b, Y4.h.a(cVarA, bVar, cVar)));
        this.f9399d = p069e5.t.a(this.f9397b, e5.f.a.f26703a, e5.h.a.f26705a);
        this.f9400e = Z4.a.a(p069e5.o.a(bVar, cVar, e5.i.a.f26706a, this.f9399d, Z4.a.a(p069e5.g.a(this.f9397b))));
        p037c5.f fVarA = p037c5.f.a(this.f9397b, this.f9400e, p037c5.e.a(bVar), cVar);
        this.f9401f = fVarA;
        Z4.d<Executor> dVar = this.f9396a;
        Z4.d dVar2 = this.f9398c;
        Z4.d<p069e5.n> dVar3 = this.f9400e;
        this.f9402g = p037c5.c.a(dVar, dVar2, fVarA, dVar3, dVar3);
        Z4.c cVar2 = this.f9397b;
        Z4.d dVar4 = this.f9398c;
        Z4.d<p069e5.n> dVar5 = this.f9400e;
        this.f9403h = p053d5.e.a(cVar2, dVar4, dVar5, this.f9401f, this.f9396a, dVar5, bVar, cVar, dVar5);
        Z4.d<Executor> dVar6 = this.f9396a;
        Z4.d<p069e5.n> dVar7 = this.f9400e;
        this.f9404i = Z4.a.a(t.a(bVar, cVar, this.f9402g, this.f9403h, p053d5.g.a(dVar6, dVar7, this.f9401f, dVar7)));
    }

    @Override // X4.s
    public final p069e5.d a() {
        return this.f9400e.get();
    }
}

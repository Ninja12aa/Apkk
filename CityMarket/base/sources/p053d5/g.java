package p053d5;

import Z4.b;
import Z4.d;
import java.util.concurrent.Executor;
import p037c5.f;

/* JADX INFO: compiled from: WorkInitializer_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements b<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<Executor> f26482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d<p069e5.d> f26483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d<h> f26484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d<p085f5.b> f26485d;

    private g(d<Executor> dVar, d<p069e5.d> dVar2, d<h> dVar3, d<p085f5.b> dVar4) {
        this.f26482a = dVar;
        this.f26483b = dVar2;
        this.f26484c = dVar3;
        this.f26485d = dVar4;
    }

    public static g a(d dVar, d dVar2, f fVar, d dVar3) {
        return new g(dVar, dVar2, fVar, dVar3);
    }

    @Override // Yc.a
    public final Object get() {
        return new f(this.f26482a.get(), this.f26483b.get(), this.f26484c.get(), this.f26485d.get());
    }
}

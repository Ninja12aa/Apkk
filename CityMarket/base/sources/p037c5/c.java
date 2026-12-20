package p037c5;

import Z4.b;
import Z4.d;
import java.util.concurrent.Executor;
import p053d5.h;

/* JADX INFO: compiled from: DefaultScheduler_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<Executor> f16483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d<Y4.d> f16484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d<h> f16485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d<p069e5.d> f16486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d<p085f5.b> f16487e;

    private c(d<Executor> dVar, d<Y4.d> dVar2, d<h> dVar3, d<p069e5.d> dVar4, d<p085f5.b> dVar5) {
        this.f16483a = dVar;
        this.f16484b = dVar2;
        this.f16485c = dVar3;
        this.f16486d = dVar4;
        this.f16487e = dVar5;
    }

    public static c a(d dVar, d dVar2, f fVar, d dVar3, d dVar4) {
        return new c(dVar, dVar2, fVar, dVar3, dVar4);
    }

    @Override // Yc.a
    public final Object get() {
        return new b(this.f16483a.get(), this.f16484b.get(), this.f16485c.get(), this.f16486d.get(), this.f16487e.get());
    }
}

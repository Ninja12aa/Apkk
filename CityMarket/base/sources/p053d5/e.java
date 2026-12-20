package p053d5;

import Z4.b;
import Z4.d;
import android.content.Context;
import java.util.concurrent.Executor;
import p037c5.f;
import p069e5.c;
import p100g5.a;

/* JADX INFO: compiled from: Uploader_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class e implements b<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<Context> f26469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d<Y4.d> f26470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d<p069e5.d> f26471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d<h> f26472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d<Executor> f26473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d<p085f5.b> f26474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d<a> f26475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d<a> f26476h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d<c> f26477i;

    private e(d<Context> dVar, d<Y4.d> dVar2, d<p069e5.d> dVar3, d<h> dVar4, d<Executor> dVar5, d<p085f5.b> dVar6, d<a> dVar7, d<a> dVar8, d<c> dVar9) {
        this.f26469a = dVar;
        this.f26470b = dVar2;
        this.f26471c = dVar3;
        this.f26472d = dVar4;
        this.f26473e = dVar5;
        this.f26474f = dVar6;
        this.f26475g = dVar7;
        this.f26476h = dVar8;
        this.f26477i = dVar9;
    }

    public static e a(Z4.c cVar, d dVar, d dVar2, f fVar, d dVar3, d dVar4, p100g5.b bVar, p100g5.c cVar2, d dVar5) {
        return new e(cVar, dVar, dVar2, fVar, dVar3, dVar4, bVar, cVar2, dVar5);
    }

    @Override // Yc.a
    public final Object get() {
        return new d(this.f26469a.get(), this.f26470b.get(), this.f26471c.get(), this.f26472d.get(), this.f26473e.get(), this.f26474f.get(), this.f26475g.get(), this.f26476h.get(), this.f26477i.get());
    }
}

package p069e5;

import Z4.b;
import Z4.d;
import p100g5.a;
import p100g5.c;

/* JADX INFO: compiled from: SQLiteEventStore_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class o implements b<n> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<a> f26721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d<a> f26722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d<e> f26723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d<s> f26724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d<String> f26725e;

    private o(d<a> dVar, d<a> dVar2, d<e> dVar3, d<s> dVar4, d<String> dVar5) {
        this.f26721a = dVar;
        this.f26722b = dVar2;
        this.f26723c = dVar3;
        this.f26724d = dVar4;
        this.f26725e = dVar5;
    }

    public static o a(p100g5.b bVar, c cVar, i iVar, t tVar, d dVar) {
        return new o(bVar, cVar, iVar, tVar, dVar);
    }

    @Override // Yc.a
    public final Object get() {
        return new n(this.f26721a.get(), this.f26722b.get(), this.f26723c.get(), this.f26724d.get(), this.f26725e);
    }
}

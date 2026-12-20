package p024b8;

import Y7.C1280b;
import Y7.U;
import p008a8.b;
import p008a8.c;
import p008a8.e;

/* JADX INFO: compiled from: RemoteSettings_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class h implements b<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e<U> f16327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e<O7.e> f16328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e<C1280b> f16329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e<a> f16330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e<n> f16331e;

    private h(e<U> eVar, e<O7.e> eVar2, e<C1280b> eVar3, e<a> eVar4, e<n> eVar5) {
        this.f16327a = eVar;
        this.f16328b = eVar2;
        this.f16329c = eVar3;
        this.f16330d = eVar4;
        this.f16331e = eVar5;
    }

    public static h a(e eVar, c cVar, e eVar2, e eVar3, e eVar4) {
        return new h(eVar, cVar, eVar2, eVar3, eVar4);
    }

    @Override // Yc.a
    public final Object get() {
        return new d(this.f16327a.get(), this.f16328b.get(), this.f16329c.get(), this.f16330d.get(), this.f16331e.get());
    }
}

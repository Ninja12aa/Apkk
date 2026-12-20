package p024b8;

import P0.InterfaceC0992l;
import Y7.U;
import p008a8.b;
import p008a8.c;
import p008a8.e;
import p174kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: SettingsCacheImpl_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class r implements b<o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e<CoroutineContext> f16360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e<U> f16361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e<InterfaceC0992l<i>> f16362c;

    private r(e<CoroutineContext> eVar, e<U> eVar2, e<InterfaceC0992l<i>> eVar3) {
        this.f16360a = eVar;
        this.f16361b = eVar2;
        this.f16362c = eVar3;
    }

    public static r a(c cVar, e eVar, e eVar2) {
        return new r(cVar, eVar, eVar2);
    }

    @Override // Yc.a
    public final Object get() {
        return new o(this.f16360a.get(), this.f16361b.get(), this.f16362c.get());
    }
}

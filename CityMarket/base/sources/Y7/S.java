package Y7;

import P0.InterfaceC0992l;
import com.google.firebase.sessions.SharedSessionRepositoryImpl;
import p174kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: SharedSessionRepositoryImpl_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class S implements p008a8.b<SharedSessionRepositoryImpl> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p008a8.e<p024b8.k> f9966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p008a8.e<L> f9967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p008a8.e<H> f9968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p008a8.e<U> f9969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p008a8.e<InterfaceC0992l<B>> f9970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p008a8.e<InterfaceC1300w> f9971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p008a8.e<CoroutineContext> f9972g;

    private S(p008a8.e<p024b8.k> eVar, p008a8.e<L> eVar2, p008a8.e<H> eVar3, p008a8.e<U> eVar4, p008a8.e<InterfaceC0992l<B>> eVar5, p008a8.e<InterfaceC1300w> eVar6, p008a8.e<CoroutineContext> eVar7) {
        this.f9966a = eVar;
        this.f9967b = eVar2;
        this.f9968c = eVar3;
        this.f9969d = eVar4;
        this.f9970e = eVar5;
        this.f9971f = eVar6;
        this.f9972g = eVar7;
    }

    public static S a(p008a8.e eVar, p008a8.e eVar2, p008a8.e eVar3, p008a8.e eVar4, p008a8.e eVar5, p008a8.e eVar6, p008a8.c cVar) {
        return new S(eVar, eVar2, eVar3, eVar4, eVar5, eVar6, cVar);
    }

    @Override // Yc.a
    public final Object get() {
        return new SharedSessionRepositoryImpl(this.f9966a.get(), this.f9967b.get(), this.f9968c.get(), this.f9969d.get(), this.f9970e.get(), this.f9971f.get(), this.f9972g.get());
    }
}

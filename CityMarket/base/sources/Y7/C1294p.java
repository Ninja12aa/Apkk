package Y7;

import P0.InterfaceC0992l;
import android.content.Context;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y7.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FirebaseSessionsComponent_MainModule_Companion_SessionDataStoreFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1294p implements p008a8.b<InterfaceC0992l<B>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p008a8.e<Context> f10066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p008a8.e<CoroutineContext> f10067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p008a8.e<C> f10068c;

    private C1294p(p008a8.e<Context> eVar, p008a8.e<CoroutineContext> eVar2, p008a8.e<C> eVar3) {
        this.f10066a = eVar;
        this.f10067b = eVar2;
        this.f10068c = eVar3;
    }

    public static C1294p a(p008a8.c cVar, p008a8.c cVar2, p008a8.e eVar) {
        return new C1294p(cVar, cVar2, eVar);
    }

    @Override // Yc.a
    public final Object get() {
        Context appContext = this.f10066a.get();
        CoroutineContext blockingDispatcher = this.f10067b.get();
        C sessionDataSerializer = this.f10068c.get();
        InterfaceC1291m.a.C0139a c0139a = InterfaceC1291m.a.f10061a;
        c0139a.getClass();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        Intrinsics.checkNotNullParameter(sessionDataSerializer, "sessionDataSerializer");
        return InterfaceC1291m.a.C0139a.a(c0139a, sessionDataSerializer, new Q0.b(new A3.g(sessionDataSerializer, 3)), p316te.H.a(blockingDispatcher), new Ie.V(appContext, 1));
    }
}

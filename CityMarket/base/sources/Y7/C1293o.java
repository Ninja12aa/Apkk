package Y7;

import A.C0520e;
import P0.InterfaceC0992l;
import android.content.Context;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y7.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FirebaseSessionsComponent_MainModule_Companion_SessionConfigsDataStoreFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1293o implements p008a8.b<InterfaceC0992l<p024b8.i>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p008a8.e<Context> f10064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p008a8.e<CoroutineContext> f10065b;

    private C1293o(p008a8.e<Context> eVar, p008a8.e<CoroutineContext> eVar2) {
        this.f10064a = eVar;
        this.f10065b = eVar2;
    }

    public static C1293o a(p008a8.c cVar, p008a8.c cVar2) {
        return new C1293o(cVar, cVar2);
    }

    @Override // Yc.a
    public final Object get() {
        Context appContext = this.f10064a.get();
        CoroutineContext blockingDispatcher = this.f10065b.get();
        InterfaceC1291m.a.C0139a c0139a = InterfaceC1291m.a.f10061a;
        c0139a.getClass();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        return InterfaceC1291m.a.C0139a.a(c0139a, p024b8.j.f16338a, new Q0.b(new G.r(3)), p316te.H.a(blockingDispatcher), new C0520e(appContext, 7));
    }
}

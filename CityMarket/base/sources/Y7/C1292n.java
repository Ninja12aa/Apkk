package Y7;

import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y7.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FirebaseSessionsComponent_MainModule_Companion_ApplicationInfoFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1292n implements p008a8.b<C1280b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p008a8.e<p183l7.f> f10063a;

    private C1292n(p008a8.e<p183l7.f> eVar) {
        this.f10063a = eVar;
    }

    public static C1292n a(p008a8.c cVar) {
        return new C1292n(cVar);
    }

    @Override // Yc.a
    public final Object get() {
        p183l7.f firebaseApp = this.f10063a.get();
        InterfaceC1291m.a.f10061a.getClass();
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        G.f9924a.getClass();
        return G.a(firebaseApp);
    }
}
